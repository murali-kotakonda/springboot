package com.interview.loandesk.action;

import com.interview.eventlogging.EventLogger;
import com.interview.loandesk.domain.LoanApplication;
import com.interview.loandesk.service.LoanService;
import java.util.Collections;
import java.util.List;
import org.apache.struts2.ActionSupport;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/** Lists and searches loan applications. */
@Component
@Scope("prototype")
public class HomeAction extends ActionSupport {

    private static final long serialVersionUID = 1L;
    private static final String NOT_AVAILABLE = "N/A";

    private final transient LoanService loanService;
    private final transient EventLogger eventLogger;

    private String search;
    private List<LoanApplication> applications = Collections.emptyList();
    private long newCount;

    public HomeAction(LoanService loanService, EventLogger eventLogger) {
        this.eventLogger = eventLogger;
        this.loanService = loanService;
    }

    @Override
    public String execute() {
        try {
            applications = loanService.find(search);
            newCount = loanService.countNew();
        } catch (RuntimeException e) {
            eventLogger.error("Could not load loan applications", ActionLogFields.of(null, e));
            applications = Collections.emptyList();
            addActionError("We could not load the applications right now. Please try again in a few minutes.");
        }
        return SUCCESS;
    }

    /** Total repayment for one row. A row with invalid stored data shows N/A instead of failing the page. */
    public String getTotalRepayment(LoanApplication application) {
        try {
            return loanService.totalRepayment(application).toPlainString();
        } catch (RuntimeException e) {
            eventLogger.warn("Could not calculate total repayment", ActionLogFields.of(application.getId(), e));
            return NOT_AVAILABLE;
        }
    }

    public String getSearch() {
        return search;
    }

    public void setSearch(String search) {
        this.search = search;
    }

    public List<LoanApplication> getApplications() {
        return applications;
    }

    public long getNewCount() {
        return newCount;
    }
}
