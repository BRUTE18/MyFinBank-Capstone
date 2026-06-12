package com.myfinbank.dto;

public class DashboardResponse {

    private long totalLoans;
    private long pendingLoans;
    private long underReviewLoans;
    private long approvedLoans;
    private long rejectedLoans;
    private long abeyanceLoans;

    public DashboardResponse() {
    }

    public DashboardResponse(long totalLoans, long pendingLoans, long underReviewLoans,
                             long approvedLoans, long rejectedLoans, long abeyanceLoans) {
        this.totalLoans = totalLoans;
        this.pendingLoans = pendingLoans;
        this.underReviewLoans = underReviewLoans;
        this.approvedLoans = approvedLoans;
        this.rejectedLoans = rejectedLoans;
        this.abeyanceLoans = abeyanceLoans;
    }

    public long getTotalLoans() {
        return totalLoans;
    }

    public void setTotalLoans(long totalLoans) {
        this.totalLoans = totalLoans;
    }

    public long getPendingLoans() {
        return pendingLoans;
    }

    public void setPendingLoans(long pendingLoans) {
        this.pendingLoans = pendingLoans;
    }

    public long getUnderReviewLoans() {
        return underReviewLoans;
    }

    public void setUnderReviewLoans(long underReviewLoans) {
        this.underReviewLoans = underReviewLoans;
    }

    public long getApprovedLoans() {
        return approvedLoans;
    }

    public void setApprovedLoans(long approvedLoans) {
        this.approvedLoans = approvedLoans;
    }

    public long getRejectedLoans() {
        return rejectedLoans;
    }

    public void setRejectedLoans(long rejectedLoans) {
        this.rejectedLoans = rejectedLoans;
    }

    public long getAbeyanceLoans() {
        return abeyanceLoans;
    }

    public void setAbeyanceLoans(long abeyanceLoans) {
        this.abeyanceLoans = abeyanceLoans;
    }
}