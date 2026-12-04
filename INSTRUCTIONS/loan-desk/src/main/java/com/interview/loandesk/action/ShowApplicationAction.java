package com.interview.loandesk.action;

import com.interview.loandesk.domain.LoanApplication;
import com.interview.loandesk.service.LoanService;
import com.opensymphony.xwork2.ActionSupport;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class ShowApplicationAction extends ActionSupport {

    private static final Logger LOG = LoggerFactory.getLogger(ShowApplicationAction.class);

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
        try {
            Optional<LoanApplication> found = loanService.findById(id);
            if (!found.isPresent()) {
                return "notFound";
            }
            application = found.get();
            repayments = loanService.monthlyRepayments(application);
            return SUCCESS;
        } catch (DataAccessException e) {
            LOG.error("Database error while loading application {}", id, e);
            addActionError("We could not load this application because of a database problem. Please try again later.");
        } catch (RuntimeException e) {
            LOG.error("Unexpected error while loading application {}", id, e);
            addActionError("This application could not be displayed. Its stored details may be invalid.");
        }
        return ERROR;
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
