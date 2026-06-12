package com.myfinbank.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "approval_history")
public class ApprovalHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String action;

    private String remarks;

    private LocalDateTime actionDate;

    @ManyToOne
    @JoinColumn(name = "loan_id")
    private LoanApplication loanApplication;

    @ManyToOne
    @JoinColumn(name = "performed_by")
    private User performedBy;

    public ApprovalHistory() {
        this.actionDate = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getAction() {
        return action;
    }

    public String getRemarks() {
        return remarks;
    }

    public LocalDateTime getActionDate() {
        return actionDate;
    }

    public LoanApplication getLoanApplication() {
        return loanApplication;
    }

    public User getPerformedBy() {
        return performedBy;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public void setActionDate(LocalDateTime actionDate) {
        this.actionDate = actionDate;
    }

    public void setLoanApplication(LoanApplication loanApplication) {
        this.loanApplication = loanApplication;
    }

    public void setPerformedBy(User performedBy) {
        this.performedBy = performedBy;
    }
}