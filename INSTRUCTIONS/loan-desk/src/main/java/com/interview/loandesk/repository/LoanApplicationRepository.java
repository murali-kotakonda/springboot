package com.interview.loandesk.repository;

import com.interview.loandesk.domain.LoanApplication;
import java.util.List;
import org.springframework.data.repository.CrudRepository;

public interface LoanApplicationRepository extends CrudRepository<LoanApplication, Long> {

    @Override
    List<LoanApplication> findAll();

    List<LoanApplication> findByApplicantNameContainingIgnoreCase(String applicantName);

    long countByStatus(String status);
}
