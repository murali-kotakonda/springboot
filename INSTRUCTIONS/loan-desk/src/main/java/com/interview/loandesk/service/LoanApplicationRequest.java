package com.interview.loandesk.service;

import java.math.BigDecimal;

/**
 * Immutable input for creating a loan application. Values may be null when the form input could
 * not be parsed; {@link LoanService#validate(LoanApplicationRequest)} reports those as errors.
 */
public final class LoanApplicationRequest {

    public static final String FIELD_APPLICANT_NAME = "applicantName";
    public static final String FIELD_AMOUNT = "amount";
    public static final String FIELD_TERM_MONTHS = "termMonths";

    private final String applicantName;
    private final BigDecimal amount;
    private final Integer termMonths;

    public LoanApplicationRequest(String applicantName, BigDecimal amount, Integer termMonths) {
        this.applicantName = applicantName == null ? null : applicantName.trim();
        this.amount = amount;
        this.termMonths = termMonths;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Integer getTermMonths() {
        return termMonths;
    }
}
