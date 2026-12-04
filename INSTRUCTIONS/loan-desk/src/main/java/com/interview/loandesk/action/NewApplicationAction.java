package com.interview.loandesk.action;

import com.interview.loandesk.domain.LoanApplication;
import com.interview.loandesk.service.LoanService;
import com.opensymphony.xwork2.ActionSupport;
import java.math.BigDecimal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class NewApplicationAction extends ActionSupport {

    private static final BigDecimal MAX_AMOUNT = new BigDecimal("9999999999.99");

    @Autowired
    private LoanService loanService;

    private String applicantName;
    private String amount;
    private String termMonths;
    private Long savedId;

    private BigDecimal parsedAmount;
    private int parsedTerm;

    private boolean submitted() {
        return applicantName != null || amount != null || termMonths != null;
    }

    @Override
    public void validate() {
        if (!submitted()) {
            return;
        }
        String name = applicantName == null ? "" : applicantName.trim();
        if (name.isEmpty()) {
            addFieldError("applicantName", "Applicant name is required");
        } else if (name.length() > 100) {
            addFieldError("applicantName", "Applicant name must be at most 100 characters");
        }

        try {
            BigDecimal value = new BigDecimal(amount == null ? "" : amount.trim());
            if (value.signum() <= 0) {
                addFieldError("amount", "Amount must be greater than zero");
            } else if (value.stripTrailingZeros().scale() > 2) {
                addFieldError("amount", "Amount can have at most 2 decimal places");
            } else if (value.compareTo(MAX_AMOUNT) > 0) {
                addFieldError("amount", "Amount is too large");
            } else {
                parsedAmount = value;
            }
        } catch (NumberFormatException e) {
            addFieldError("amount", "Amount must be a number");
        }

        try {
            int value = Integer.parseInt(termMonths == null ? "" : termMonths.trim());
            if (value < 1 || value > 72) {
                addFieldError("termMonths", "Term must be between 1 and 72 months");
            } else {
                parsedTerm = value;
            }
        } catch (NumberFormatException e) {
            addFieldError("termMonths", "Term must be a whole number of months");
        }
    }

    @Override
    public String execute() {
        if (!submitted()) {
            return INPUT;
        }
        LoanApplication saved = loanService.apply(applicantName.trim(), parsedAmount, parsedTerm);
        savedId = saved.getId();
        return SUCCESS;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getTermMonths() {
        return termMonths;
    }

    public void setTermMonths(String termMonths) {
        this.termMonths = termMonths;
    }

    public Long getSavedId() {
        return savedId;
    }
}
