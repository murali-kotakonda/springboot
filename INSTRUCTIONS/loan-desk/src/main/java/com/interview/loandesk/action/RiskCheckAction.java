package com.interview.loandesk.action;

import com.interview.eventlogging.EventLogger;
import com.interview.loandesk.domain.LoanApplication;
import com.interview.loandesk.risk.RiskServiceClient;
import com.interview.loandesk.risk.RiskServiceException;
import com.interview.loandesk.service.LoanService;
import com.opensymphony.xwork2.ActionSupport;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class RiskCheckAction extends ActionSupport {

    @Autowired
    private LoanService loanService;

    @Autowired
    private RiskServiceClient riskServiceClient;

    @Autowired
    private EventLogger eventLogger;

    private Long id;
    private LoanApplication application;
    private String formattedAmount;
    private BigDecimal annualRatePercent;
    private Integer riskScore;
    private String rateError;
    private String riskError;

    @Override
    public String execute() {
        if (id == null) {
            return "notFound";
        }
        Optional<LoanApplication> found = loanService.findById(id);
        if (!found.isPresent()) {
            return "notFound";
        }
        application = found.get();
        BigDecimal amount = BigDecimal.valueOf(application.getAmount()).setScale(2, RoundingMode.HALF_UP);
        formattedAmount = amount.toPlainString();

        // The two calls are independent: show whatever the provider managed to return.
        try {
            annualRatePercent = riskServiceClient.getAnnualRatePercent(application.getTermMonths())
                    .setScale(2, RoundingMode.HALF_UP);
        } catch (RiskServiceException e) {
            rateError = e.getMessage();
        } catch (RuntimeException e) {
            logError("Unexpected error getting rate", e);
            rateError = "The rate could not be retrieved.";
        }
        try {
            riskScore = riskServiceClient.requestRiskScore(application.getId(), amount);
        } catch (RiskServiceException e) {
            riskError = e.getMessage();
        } catch (RuntimeException e) {
            logError("Unexpected error requesting risk check", e);
            riskError = "The risk check could not be completed.";
        }
        return SUCCESS;
    }

    private void logError(String message, RuntimeException e) {
        Map<String, Object> fields = new LinkedHashMap<>();
        fields.put("applicationId", id);
        fields.put("failure", e.toString());
        eventLogger.error(message, fields);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LoanApplication getApplication() {
        return application;
    }

    public String getFormattedAmount() {
        return formattedAmount;
    }

    public BigDecimal getAnnualRatePercent() {
        return annualRatePercent;
    }

    public Integer getRiskScore() {
        return riskScore;
    }

    public String getRateError() {
        return rateError;
    }

    public String getRiskError() {
        return riskError;
    }
}
