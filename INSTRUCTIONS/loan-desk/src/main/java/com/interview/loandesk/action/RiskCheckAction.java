package com.interview.loandesk.action;

import com.interview.eventlogging.EventLogger;
import com.interview.loandesk.domain.LoanApplication;
import com.interview.loandesk.risk.RiskAssessment;
import com.interview.loandesk.risk.RiskAssessmentService;
import com.interview.loandesk.service.LoanService;
import java.math.BigDecimal;
import java.util.Optional;
import org.apache.struts2.ActionSupport;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/** Shows the rate and risk score that risk-service returns for one application. */
@Component
@Scope("prototype")
public class RiskCheckAction extends ActionSupport {

    private static final long serialVersionUID = 1L;
    /** Result name mapped to an HTTP 404 in struts.xml. */
    private static final String NOT_FOUND = "notFound";

    private final transient LoanService loanService;
    private final transient EventLogger eventLogger;
    private final transient RiskAssessmentService riskAssessmentService;

    private Long id;
    private transient LoanApplication application;
    private transient RiskAssessment assessment;

    public RiskCheckAction(LoanService loanService, RiskAssessmentService riskAssessmentService,
            EventLogger eventLogger) {
        this.eventLogger = eventLogger;
        this.loanService = loanService;
        this.riskAssessmentService = riskAssessmentService;
    }

    @Override
    public String execute() {
        try {
            Optional<LoanApplication> found = loanService.findById(id);
            if (!found.isPresent()) {
                return NOT_FOUND;
            }
            application = found.get();
            assessment = riskAssessmentService.assess(application);
            return SUCCESS;
        } catch (RuntimeException e) {
            eventLogger.error("Risk check could not be completed", ActionLogFields.of(id, e));
            addActionError("The risk check could not be completed right now. Please try again later.");
            return ERROR;
        }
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

    public String getFormattedAmount() {
        return application.getAmount().toPlainString();
    }

    /** Rate as plain text with two decimals, for example 9.50, or null when it could not be retrieved. */
    public String getAnnualRatePercent() {
        BigDecimal rate = assessment.getAnnualRatePercent();
        return rate == null ? null : rate.toPlainString();
    }

    public String getRateError() {
        return assessment.getRateError();
    }

    public Integer getRiskScore() {
        return assessment.getRiskScore();
    }

    public String getRiskError() {
        return assessment.getRiskError();
    }
}
