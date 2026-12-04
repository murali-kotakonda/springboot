package com.interview.loandesk.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class RepaymentCalculator {

    public List<Long> monthlyRepayments(long totalCents, int months) {
        List<Long> repayments = new ArrayList<>();
        long repayment = totalCents / months;
        for (int i = 0; i < months; i++) {
            repayments.add(repayment);
        }
        return repayments;
    }
}
