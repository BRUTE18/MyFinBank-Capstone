package com.myfinbank.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.myfinbank.dto.ApprovalHistoryResponse;
import com.myfinbank.dto.ApprovalRequest;
import com.myfinbank.dto.LoanApplicationResponse;
import com.myfinbank.service.ApprovalService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/approvals")
@CrossOrigin(origins = "*")
public class ApprovalController {

    private final ApprovalService approvalService;

    public ApprovalController(ApprovalService approvalService) {
        this.approvalService = approvalService;
    }

    @PutMapping("/status")
    public ResponseEntity<LoanApplicationResponse> updateLoanStatus(
            @Valid @RequestBody ApprovalRequest request) {
        return ResponseEntity.ok(approvalService.updateLoanStatus(request));
    }

    @GetMapping("/history/{loanId}")
    public ResponseEntity<List<ApprovalHistoryResponse>> getHistoryByLoanId(
            @PathVariable Long loanId,
            Principal principal) {

        String loggedInEmail = principal.getName();

        return ResponseEntity.ok(
                approvalService.getHistoryByLoanId(loanId, loggedInEmail)
        );
    }
}