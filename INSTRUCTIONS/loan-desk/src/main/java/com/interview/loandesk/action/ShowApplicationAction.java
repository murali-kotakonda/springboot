package com.interview.loandesk.action;

import com.interview.eventlogging.EventLogger;
import com.interview.loandesk.domain.LoanApplication;
import com.interview.loandesk.service.LoanService;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import org.apache.struts2.ActionSupport;
import org.springframework.context.annotation.Scope;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/** Shows one saved application and its monthly repayments. */
@Component
@Scope("prototype")
public class ShowApplicationAction extends ActionSupport {

    private static final long serialVersionUID = 1L;
    /** Result name mapped to an HTTP 404 in struts.xml. */
    private static final String NOT_FOUND = "notFound";

    private final transient LoanService loanService;
    private final transient EventLogger eventLogger;

    private Long id;
    private boolean created;
    private transient LoanApplication application;
    private transient List<BigDecimal> repayments = Collections.emptyList();

    public ShowApplicationAction(LoanService loanService, EventLogger eventLogger) {
        this.eventLogger = eventLogger;
        this.loanService = loanService;
    }

    @Override
    public String execute() {
        try {
            Optional<LoanApplication> found = loanService.findById(id);
            if (!found.isPresent()) {
                return NOT_FOUND;
            }
            application = found.get();
            repayments = loanService.monthlyRepayments(application);
            return SUCCESS;
        } catch (DataAccessException e) {
            eventLogger.error("Database error while loading application", ActionLogFields.of(id, e));
            addActionError("We could not load this application because of a database problem. Please try again later.");
        } catch (RuntimeException e) {
            eventLogger.error("Unexpected error while loading application", ActionLogFields.of(id, e));
            addActionError("This application could not be displayed. Its stored details may be invalid.");
        }
        return ERROR;
    }

    public String getFormattedAmount() {
        return application.getAmount().toPlainString();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public boolean isCreated() {
        return created;
    }

    public void setCreated(boolean created) {
        this.created = created;
    }

    public LoanApplication getApplication() {
        return application;
    }

    public List<BigDecimal> getRepayments() {
        return repayments;
    }
}
