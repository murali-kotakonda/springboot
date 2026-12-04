package com.interview.loandesk.risk;

import java.math.BigDecimal;

/** Request body for {@code POST /api/risk-checks}. */
final class RiskCheckRequest {

    private final long applicationId;
    private final BigDecimal amount;

    RiskCheckRequest(long applicationId, BigDecimal amount) {
        this.applicationId = applicationId;
        this.amount = amount;
    }

    public long getApplicationId() {
        return applicationId;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}
