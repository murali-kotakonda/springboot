package com.interview.loandesk.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class RepaymentCalculator {

    /**
     * Splits totalCents into monthly repayments that sum exactly to totalCents.
     * Any remainder is distributed one cent at a time to the earliest months,
     * so the larger repayments come first.
     */
    public List<Long> monthlyRepayments(long totalCents, int months) {
        if (months < 1) {
            throw new IllegalArgumentException("Term must be at least 1 month");
        }
        if (totalCents < 0) {
            throw new IllegalArgumentException("Amount must not be negative");
        }
        List<Long> repayments = new ArrayList<>();
        long base = totalCents / months;
        long remainder = totalCents % months;
        for (int i = 0; i < months; i++) {
            repayments.add(i < remainder ? base + 1 : base);
        }
        return repayments;
    }
}
