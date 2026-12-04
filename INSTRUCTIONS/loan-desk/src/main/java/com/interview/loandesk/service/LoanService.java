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
        if (a.termMonths == null || a.termMonths < 1) {
            throw new IllegalArgumentException("Term must be at least 1 month");
        }
        if (a.amount < 0 || Double.isNaN(a.amount)) {
            throw new IllegalArgumentException("Amount must not be negative");
        }
        long c = Math.round(a.amount * 100);
        long total = 0;
        for (Long i : calculator.monthlyRepayments(c, a.termMonths)) {
            total += i;
        }
        return total / 100.0;
    }
}
