package com.interview.loandesk.action;

import com.interview.loandesk.domain.LoanApplication;
import com.interview.loandesk.service.LoanService;
import com.opensymphony.xwork2.ActionSupport;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class ShowApplicationAction extends ActionSupport {

    @Autowired
    private LoanService loanService;

    private Long id;
    private LoanApplication application;
    private List<String> repayments;
    private boolean created;

    public boolean isCreated() {
        return created;
    }

    public void setCreated(boolean created) {
        this.created = created;
    }

    @Override
    public String execute() {
        if (id == null) {
            return "notFound";
        }
        Optional<LoanApplication> found = loanService.findById(id);
        if (!found.isPresent()) {
            return "notFound";
        }
        application = found.get();
        repayments = loanService.monthlyRepayments(application);
        return SUCCESS;
    }

    public String getFormattedAmount() {
        return BigDecimal.valueOf(application.getAmount()).setScale(2, java.math.RoundingMode.HALF_UP).toPlainString();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LoanApplication getApplication() {
        return application;
    }

    public List<String> getRepayments() {
        return repayments;
    }
}
