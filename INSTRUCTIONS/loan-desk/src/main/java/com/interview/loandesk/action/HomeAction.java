package com.interview.loandesk.action;

import com.interview.loandesk.domain.LoanApplication;
import com.interview.loandesk.service.LoanService;
import com.opensymphony.xwork2.ActionSupport;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class HomeAction extends ActionSupport {

    @Autowired
    private LoanService loanService;

    private String search;
    private List<LoanApplication> applications;
    private int newCount;

    @Override
    public String execute() {
        applications = loanService.find(search);
        newCount = loanService.countNew();
        return SUCCESS;
    }

    public double getTotalRepayment(LoanApplication application) {
        return loanService.totalRepayment(application);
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
