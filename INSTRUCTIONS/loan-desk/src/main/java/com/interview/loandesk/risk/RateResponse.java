package com.interview.loandesk.risk;

import java.math.BigDecimal;

/** Response body of {@code GET /api/rates/{months}}. */
class RateResponse {

    private BigDecimal annualRatePercent;

    public BigDecimal getAnnualRatePercent() {
        return annualRatePercent;
    }

    public void setAnnualRatePercent(BigDecimal annualRatePercent) {
        this.annualRatePercent = annualRatePercent;
    }
}
