package com.myfinbank.dto;

import java.time.LocalDateTime;

public class ApprovalHistoryResponse {

    private Long id;
    private Long loanId;
    private String action;
    private String remarks;
    private String performedByName;
    private String performedByRole;
    private LocalDateTime actionDate;

    public ApprovalHistoryResponse() {
    }

    public ApprovalHistoryResponse(Long id, Long loanId, String action, String remarks,
                                   String performedByName, String performedByRole,
                                   LocalDateTime actionDate) {
        this.id = id;
        this.loanId = loanId;
        this.action = action;
        this.remarks = remarks;
        this.performedByName = performedByName;
        this.performedByRole = performedByRole;
        this.actionDate = actionDate;
    }

    public Long getId() { return id; }
    public Long getLoanId() { return loanId; }
    public String getAction() { return action; }
    public String getRemarks() { return remarks; }
    public String getPerformedByName() { return performedByName; }
    public String getPerformedByRole() { return performedByRole; }
    public LocalDateTime getActionDate() { return actionDate; }

    public void setId(Long id) { this.id = id; }
    public void setLoanId(Long loanId) { this.loanId = loanId; }
    public void setAction(String action) { this.action = action; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
    public void setPerformedByName(String performedByName) { this.performedByName = performedByName; }
    public void setPerformedByRole(String performedByRole) { this.performedByRole = performedByRole; }
    public void setActionDate(LocalDateTime actionDate) { this.actionDate = actionDate; }
}