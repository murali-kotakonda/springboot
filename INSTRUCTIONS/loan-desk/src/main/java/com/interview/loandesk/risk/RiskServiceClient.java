package com.interview.loandesk.risk;

import com.interview.eventlogging.EventLogger;
import java.math.BigDecimal;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

/**
 * Client for risk-service, which is unreliable: risk checks can fail with 500/503 or never answer.
 * Calls have a connect and read timeout, and server errors and timeouts are retried a few times.
 */
@Component
public class RiskServiceClient {

    private final EventLogger eventLogger;
    private final RestTemplate restTemplate;
    private final String baseUrl;
    private final int maxAttempts;
    private final long retryDelayMs;

    public RiskServiceClient(
            EventLogger eventLogger,
            RestTemplateBuilder builder,
            @Value("${risk-service.base-url:http://localhost:8090}") String baseUrl,
            @Value("${risk-service.connect-timeout-ms:1000}") long connectTimeoutMs,
            @Value("${risk-service.read-timeout-ms:2000}") long readTimeoutMs,
            @Value("${risk-service.max-attempts:3}") int maxAttempts,
            @Value("${risk-service.retry-delay-ms:200}") long retryDelayMs) {
        this.eventLogger = eventLogger;
        this.baseUrl = baseUrl;
        this.maxAttempts = Math.max(1, maxAttempts);
        this.retryDelayMs = retryDelayMs;
        this.restTemplate = builder
                .setConnectTimeout(Duration.ofMillis(connectTimeoutMs))
                .setReadTimeout(Duration.ofMillis(readTimeoutMs))
                .build();
    }

    /** Annual interest rate in percent for the given term. */
    public BigDecimal getAnnualRatePercent(int months) {
        RateResponse response = callWithRetry("rate lookup", () ->
                restTemplate.getForObject(baseUrl + "/api/rates/{months}", RateResponse.class, months));
        if (response == null || response.getAnnualRatePercent() == null) {
            throw new RiskServiceException("The rate service returned an empty answer.");
        }
        return response.getAnnualRatePercent();
    }

    /** Risk score for the application. */
    public int requestRiskScore(long applicationId, BigDecimal amount) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("applicationId", applicationId);
        body.put("amount", amount);
        RiskCheckResponse response = callWithRetry("risk check", () ->
                restTemplate.postForObject(baseUrl + "/api/risk-checks", body, RiskCheckResponse.class));
        if (response == null || response.getScore() == null || response.getApplicationId() != applicationId) {
            throw new RiskServiceException("The risk service returned an unusable answer.");
        }
        return response.getScore();
    }

    /** Runs the request, retrying server errors and timeouts. A 4xx response is never retried. */
    private <T> T callWithRetry(String what, Supplier<T> request) {
        RuntimeException lastError = null;
        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            try {
                return request.get();
            } catch (HttpClientErrorException e) {
                logError("risk-service rejected the request", what, attempt, e);
                throw new RiskServiceException(
                        "The risk service rejected the " + what + " request (" + e.getRawStatusCode() + ").", e);
            } catch (HttpServerErrorException | ResourceAccessException e) {
                lastError = e;
                logError("risk-service call failed", what, attempt, e);
                if (attempt < maxAttempts) {
                    sleep();
                }
            }
        }
        throw new RiskServiceException(
                "The risk service is not responding right now. Please try again shortly.", lastError);
    }

    private void sleep() {
        try {
            Thread.sleep(retryDelayMs);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RiskServiceException("The request was interrupted.", e);
        }
    }

    private void logError(String message, String what, int attempt, Exception e) {
        Map<String, Object> fields = new LinkedHashMap<>();
        fields.put("call", what);
        fields.put("attempt", attempt + " of " + maxAttempts);
        fields.put("failure", e.toString());
        eventLogger.error(message, fields);
    }

    static class RateResponse {
        private BigDecimal annualRatePercent;

        public BigDecimal getAnnualRatePercent() {
            return annualRatePercent;
        }

        public void setAnnualRatePercent(BigDecimal annualRatePercent) {
            this.annualRatePercent = annualRatePercent;
        }
    }

    static class RiskCheckResponse {
        private long applicationId;
        private Integer score;

        public long getApplicationId() {
            return applicationId;
        }

        public void setApplicationId(long applicationId) {
            this.applicationId = applicationId;
        }

        public Integer getScore() {
            return score;
        }

        public void setScore(Integer score) {
            this.score = score;
        }
    }
}
