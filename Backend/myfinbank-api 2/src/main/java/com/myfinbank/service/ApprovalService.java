package com.myfinbank.service;

import java.util.List;

import com.myfinbank.dto.ApprovalHistoryResponse;
import com.myfinbank.dto.ApprovalRequest;
import com.myfinbank.dto.LoanApplicationResponse;

public interface ApprovalService {

    LoanApplicationResponse updateLoanStatus(ApprovalRequest request);

    List<ApprovalHistoryResponse> getHistoryByLoanId(Long loanId, String loggedInEmail);
}