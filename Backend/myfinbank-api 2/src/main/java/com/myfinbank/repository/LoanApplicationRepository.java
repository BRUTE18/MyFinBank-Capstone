package com.myfinbank.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.myfinbank.entity.LoanApplication;
import com.myfinbank.entity.LoanStatus;

public interface LoanApplicationRepository extends JpaRepository<LoanApplication, Long> {

    List<LoanApplication> findByCustomerId(Long customerId);

    long countByCustomerId(Long customerId);

    long countByStatus(LoanStatus status);
}