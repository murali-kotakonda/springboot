package com.interview.loandesk.risk;

import java.math.BigDecimal;

/**
 * Result of a risk check. The rate and the score are fetched independently, so either one can be
 * present while the other carries a user-facing error message instead.
 */
public final class RiskAssessment {

    private final BigDecimal annualRatePercent;
    private final String rateError;
    private final Integer riskScore;
    private final String riskError;

    RiskAssessment(BigDecimal annualRatePercent, String rateError, Integer riskScore, String riskError) {
        this.annualRatePercent = annualRatePercent;
        this.rateError = rateError;
        this.riskScore = riskScore;
        this.riskError = riskError;
    }

    public BigDecimal getAnnualRatePercent() {
        return annualRatePercent;
    }

    public String getRateError() {
        return rateError;
    }

    public Integer getRiskScore() {
        return riskScore;
    }

    public String getRiskError() {
        return riskError;
    }
}
