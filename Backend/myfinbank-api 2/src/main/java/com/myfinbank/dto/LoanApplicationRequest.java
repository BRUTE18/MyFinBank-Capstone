package com.myfinbank.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class LoanApplicationRequest {

    @NotBlank(message = "Vehicle name is required")
    private String vehicleName;

    @NotNull(message = "Vehicle price is required")
    @DecimalMin(value = "10000.0", message = "Vehicle price must be at least 10000")
    private BigDecimal vehiclePrice;

    @NotNull(message = "Loan amount is required")
    @DecimalMin(value = "10000.0", message = "Loan amount must be at least 10000")
    private BigDecimal loanAmount;

    @NotNull(message = "Tenure is required")
    @Min(value = 6, message = "Tenure must be at least 6 months")
    private Integer tenureMonths;

    @NotNull(message = "Customer id is required")
    private Long customerId;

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

    public Long getCustomerId() {
        return customerId;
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

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }
}