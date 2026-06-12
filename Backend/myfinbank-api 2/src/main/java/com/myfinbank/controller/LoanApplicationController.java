package com.myfinbank.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.myfinbank.dto.LoanApplicationRequest;
import com.myfinbank.dto.LoanApplicationResponse;
import com.myfinbank.service.LoanApplicationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/loans")
@CrossOrigin(origins = "*")
public class LoanApplicationController {

    private final LoanApplicationService loanService;

    public LoanApplicationController(LoanApplicationService loanService) {
        this.loanService = loanService;
    }

    @PostMapping("/apply")
    public ResponseEntity<LoanApplicationResponse> applyLoan(
            @Valid @RequestBody LoanApplicationRequest request,
            Principal principal) {

        String loggedInEmail = principal.getName();

        return ResponseEntity.ok(
                loanService.applyLoan(request, loggedInEmail)
        );
    }

    @GetMapping
    public ResponseEntity<List<LoanApplicationResponse>> getAllLoans() {
        return ResponseEntity.ok(loanService.getAllLoans());
    }

    @GetMapping("/my-loans")
    public ResponseEntity<List<LoanApplicationResponse>> getMyLoans(Principal principal) {

        String loggedInEmail = principal.getName();

        return ResponseEntity.ok(
                loanService.getLoansByLoggedInCustomer(loggedInEmail)
        );
    }
}