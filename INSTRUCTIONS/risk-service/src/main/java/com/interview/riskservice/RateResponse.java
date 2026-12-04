package com.interview.riskservice;

import java.math.BigDecimal;

public class RateResponse {

    private final int months;
    private final BigDecimal annualRatePercent;

    public RateResponse(int months, BigDecimal annualRatePercent) {
        this.months = months;
        this.annualRatePercent = annualRatePercent;
    }

    public int getMonths() {
        return months;
    }

    public BigDecimal getAnnualRatePercent() {
        return annualRatePercent;
    }
}
