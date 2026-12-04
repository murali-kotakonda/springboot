package com.interview.loandesk.service;

import com.interview.eventlogging.EventLogger;
import com.interview.loandesk.domain.LoanApplication;
import com.interview.loandesk.repository.LoanApplicationRepository;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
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

    public LoanApplication apply(String applicantName, BigDecimal amount, int termMonths) {
        if (termMonths < 1 || termMonths > 72) {
            throw new IllegalArgumentException("Term must be between 1 and 72 months");
        }
        if (amount.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        LoanApplication a = new LoanApplication();
        a.setApplicantName(applicantName);
        a.setAmount(amount.setScale(2, RoundingMode.HALF_UP).doubleValue());
        a.setTermMonths(termMonths);
        a.setStatus("NEW");
        a.setCreatedAt(new Date());
        LoanApplication saved = repo.save(a);
        Map<String, Object> m = new HashMap<>();
        m.put("id", saved.getId());
        m.put("applicantName", applicantName);
        logger.log("apply", m);
        return saved;
    }

    public Optional<LoanApplication> findById(Long id) {
        return repo.findById(id);
    }

    /** Monthly repayments as plain two-decimal strings, largest first. */
    public List<String> monthlyRepayments(LoanApplication a) {
        long cents = Math.round(a.amount * 100);
        List<String> result = new ArrayList<>();
        for (Long c : calculator.monthlyRepayments(cents, a.termMonths)) {
            result.add(BigDecimal.valueOf(c, 2).toPlainString());
        }
        return result;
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
