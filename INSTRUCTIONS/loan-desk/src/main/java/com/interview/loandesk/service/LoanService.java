package com.interview.loandesk.service;

import com.interview.eventlogging.EventLogger;
import com.interview.loandesk.domain.LoanApplication;
import com.interview.loandesk.repository.LoanApplicationRepository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoanService {

    @Autowired
    private LoanApplicationRepository repo;

    @Autowired
    private RepaymentCalculator calculator;

    @Autowired
    private EventLogger logger;

    public List<LoanApplication> find(String s) {
        try {
            Map<String, Object> m = new HashMap<>();
            m.put("applicantName", s);
            logger.log("search", m);
            if (s == null || s == "") {
                return repo.findAll();
            }
            return repo.findByApplicantNameContainingIgnoreCase(s);
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public int countNew() {
        return (int) repo.countByStatus("NEW");
    }

    public double totalRepayment(LoanApplication a) {
        long c = (long) (a.amount * 100);
        double t = 0;
        for (Long i : calculator.monthlyRepayments(c, a.termMonths)) {
            t = t + i / 100.0;
        }
        return t;
    }
}
