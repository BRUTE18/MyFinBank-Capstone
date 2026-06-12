package com.myfinbank.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "loan_applications")
public class LoanApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String vehicleName;

    private BigDecimal vehiclePrice;

    private BigDecimal loanAmount;

    private Integer tenureMonths;

    private BigDecimal interestRate;

    private BigDecimal emi;

    @Enumerated(EnumType.STRING)
    private LoanStatus status;

    private LocalDateTime appliedAt;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private User customer;

    public LoanApplication() {
        this.appliedAt = LocalDateTime.now();
        this.status = LoanStatus.PENDING;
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

    public LoanStatus getStatus() {
        return status;
    }

    public LocalDateTime getAppliedAt() {
        return appliedAt;
    }

    public User getCustomer() {
        return customer;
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

    public void setStatus(LoanStatus status) {
        this.status = status;
    }

    public void setAppliedAt(LocalDateTime appliedAt) {
        this.appliedAt = appliedAt;
    }

    public void setCustomer(User customer) {
        this.customer = customer;
    }
}