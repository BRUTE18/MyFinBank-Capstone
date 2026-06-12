package com.myfinbank.service;

import java.util.List;

import com.myfinbank.dto.LoanApplicationRequest;
import com.myfinbank.dto.LoanApplicationResponse;

public interface LoanApplicationService {

    LoanApplicationResponse applyLoan(LoanApplicationRequest request, String loggedInEmail);

    List<LoanApplicationResponse> getAllLoans();

    List<LoanApplicationResponse> getLoansByLoggedInCustomer(String loggedInEmail);
}