package com.interview.riskservice;

import java.math.BigDecimal;

public class RiskCheckRequest {

    private long applicationId;
    private BigDecimal amount;

    public long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(long applicationId) {
        this.applicationId = applicationId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
