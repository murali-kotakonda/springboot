package com.interview.loandesk.action;

import com.interview.loandesk.domain.LoanApplication;
import com.interview.loandesk.service.LoanService;
import com.opensymphony.xwork2.ActionSupport;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class HomeAction extends ActionSupport {

    private static final Logger LOG = LoggerFactory.getLogger(HomeAction.class);

    @Autowired
    private LoanService loanService;

    private String search;
    private List<LoanApplication> applications = new ArrayList<>();
    private int newCount;

    @Override
    public String execute() {
        try {
            applications = loanService.find(search);
            newCount = loanService.countNew();
        } catch (RuntimeException e) {
            LOG.error("Could not load loan applications", e);
            applications = new ArrayList<>();
            addActionError("We could not load the applications right now. Please try again in a few minutes.");
        }
        return SUCCESS;
    }

    public String getTotalRepayment(LoanApplication application) {
        try {
            return String.format("%.2f", loanService.totalRepayment(application));
        } catch (RuntimeException e) {
            LOG.warn("Could not calculate total repayment for application {}", application.getId(), e);
            return "N/A";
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

    public int getNewCount() {
        return newCount;
    }
}
