package com.myfinbank.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class LoanApplicationResponse {

    private Long id;
    private String vehicleName;
    private BigDecimal vehiclePrice;
    private BigDecimal loanAmount;
    private Integer tenureMonths;
    private BigDecimal interestRate;
    private BigDecimal emi;
    private String status;
    private String customerName;
    private LocalDateTime appliedAt;

    public LoanApplicationResponse() {
    }

    public LoanApplicationResponse(Long id, String vehicleName, BigDecimal vehiclePrice,
                                   BigDecimal loanAmount, Integer tenureMonths,
                                   BigDecimal interestRate, BigDecimal emi,
                                   String status, String customerName,
                                   LocalDateTime appliedAt) {
        this.id = id;
        this.vehicleName = vehicleName;
        this.vehiclePrice = vehiclePrice;
        this.loanAmount = loanAmount;
        this.tenureMonths = tenureMonths;
        this.interestRate = interestRate;
        this.emi = emi;
        this.status = status;
        this.customerName = customerName;
        this.appliedAt = appliedAt;
    }

    public Long getId() {
        return id;
    }

    public String getVehicleName() {
        return vehicleName;
    }

    public BigDecimal getVehiclePrice() {
        return vehiclePrice;
    }

    public BigDecimal getLoanAmount() {
        return loanAmount;
    }

    public Integer getTenureMonths() {
        return tenureMonths;
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public BigDecimal getEmi() {
        return emi;
    }

    public String getStatus() {
        return status;
    }

    public String getCustomerName() {
        return customerName;
    }

    public LocalDateTime getAppliedAt() {
        return appliedAt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setVehicleName(String vehicleName) {
        this.vehicleName = vehicleName;
    }

    public void setVehiclePrice(BigDecimal vehiclePrice) {
        this.vehiclePrice = vehiclePrice;
    }

    public void setLoanAmount(BigDecimal loanAmount) {
        this.loanAmount = loanAmount;
    }

    public void setTenureMonths(Integer tenureMonths) {
        this.tenureMonths = tenureMonths;
    }

    public void setInterestRate(BigDecimal interestRate) {
        this.interestRate = interestRate;
    }

    public void setEmi(BigDecimal emi) {
        this.emi = emi;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setAppliedAt(LocalDateTime appliedAt) {
        this.appliedAt = appliedAt;
    }
}