package com.interview.loandesk.action;

import com.interview.eventlogging.EventLogger;
import com.interview.loandesk.service.LoanApplicationRequest;
import com.interview.loandesk.service.LoanService;
import com.interview.loandesk.service.LoanValidationException;
import java.math.BigDecimal;
import java.util.Map;
import org.apache.struts2.ActionSupport;
import org.springframework.context.annotation.Scope;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * Shows the new-application form and saves it. The action only parses the form text; the business
 * rules live in {@link LoanService#validate(LoanApplicationRequest)}.
 */
@Component
@Scope("prototype")
public class NewApplicationAction extends ActionSupport {

    private static final long serialVersionUID = 1L;

    private final transient LoanService loanService;
    private final transient EventLogger eventLogger;

    private String applicantName;
    private String amount;
    private String termMonths;
    private Long savedId;

    private transient LoanApplicationRequest applicationRequest;

    public NewApplicationAction(LoanService loanService, EventLogger eventLogger) {
        this.eventLogger = eventLogger;
        this.loanService = loanService;
    }

    @Override
    public void validate() {
        if (!isSubmitted()) {
            return;
        }
        BigDecimal parsedAmount = parseAmount();
        Integer parsedTerm = parseTerm();
        applicationRequest = new LoanApplicationRequest(applicantName, parsedAmount, parsedTerm);
        addFieldErrors(loanService.validate(applicationRequest));
    }

    @Override
    public String execute() {
        if (!isSubmitted()) {
            return INPUT;
        }
        try {
            savedId = loanService.apply(applicationRequest).getId();
            return SUCCESS;
        } catch (LoanValidationException e) {
            addFieldErrors(e.getFieldErrors());
        } catch (DataAccessException e) {
            eventLogger.error("Database error while saving loan application", ActionLogFields.of(null, e));
            addActionError("We could not save the application because of a database problem. "
                    + "Please try again in a few minutes.");
        } catch (RuntimeException e) {
            eventLogger.error("Unexpected error while saving loan application", ActionLogFields.of(null, e));
            addActionError("Something went wrong while saving the application. Please try again.");
        }
        return INPUT;
    }

    /** Opening the form sends no parameters; a submit always sends all three fields. */
    private boolean isSubmitted() {
        return applicantName != null || amount != null || termMonths != null;
    }

    private BigDecimal parseAmount() {
        String text = amount == null ? "" : amount.trim();
        if (text.isEmpty()) {
            return null;
        }
        try {
            return new BigDecimal(text);
        } catch (NumberFormatException e) {
            addFieldError(LoanApplicationRequest.FIELD_AMOUNT, "Amount must be a number");
            return null;
        }
    }

    private Integer parseTerm() {
        String text = termMonths == null ? "" : termMonths.trim();
        if (text.isEmpty()) {
            return null;
        }
        try {
            return Integer.valueOf(text);
        } catch (NumberFormatException e) {
            addFieldError(LoanApplicationRequest.FIELD_TERM_MONTHS, "Term must be a whole number of months");
            return null;
        }
    }

    /** Adds rule errors, keeping any parse error already shown for the same field. */
    private void addFieldErrors(Map<String, String> errors) {
        errors.forEach((field, message) -> {
            if (!getFieldErrors().containsKey(field)) {
                addFieldError(field, message);
            }
        });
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
