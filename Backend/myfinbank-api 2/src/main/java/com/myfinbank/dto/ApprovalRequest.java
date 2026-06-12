package com.myfinbank.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ApprovalRequest {

    @NotNull(message = "Loan id is required")
    private Long loanId;

    @NotBlank(message = "Action is required")
    private String action; 
    // UNDER_REVIEW, APPROVED, REJECTED, ABEYANCE

    private String remarks;

    @NotNull(message = "Performed by user id is required")
    private Long performedBy;

    public Long getLoanId() {
        return loanId;
    }

    public String getAction() {
        return action;
    }

    public String getRemarks() {
        return remarks;
    }

    public Long getPerformedBy() {
        return performedBy;
    }

    public void setLoanId(Long loanId) {
        this.loanId = loanId;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public void setPerformedBy(Long performedBy) {
        this.performedBy = performedBy;
    }
}