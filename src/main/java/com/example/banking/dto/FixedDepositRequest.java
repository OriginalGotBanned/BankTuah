package com.example.banking.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/**
 * Data Transfer Object for Fixed Deposit calculation requests
 */
public class FixedDepositRequest {
    
    @NotNull(message = "Principal amount is required")
    @DecimalMin(value = "1000.0", message = "Principal amount must be at least ₹1,000")
    private Double principal;
    
    @NotNull(message = "Interest rate is required")
    @DecimalMin(value = "0.1", message = "Interest rate must be at least 0.1%")
    @Max(value = 50, message = "Interest rate cannot exceed 50%")
    private Double interestRate;
    
    @NotNull(message = "Time period is required")
    @Min(value = 1, message = "Time period must be at least 1 month")
    @Max(value = 120, message = "Time period cannot exceed 120 months")
    private Integer timeInMonths;
    
    @NotNull(message = "Compounding frequency is required")
    private String compoundingFrequency; // MONTHLY, QUARTERLY, HALF_YEARLY, YEARLY
    
    // Constructors
    public FixedDepositRequest() {}
    
    public FixedDepositRequest(Double principal, Double interestRate, Integer timeInMonths, String compoundingFrequency) {
        this.principal = principal;
        this.interestRate = interestRate;
        this.timeInMonths = timeInMonths;
        this.compoundingFrequency = compoundingFrequency;
    }
    
    // Getters and Setters
    public Double getPrincipal() {
        return principal;
    }
    
    public void setPrincipal(Double principal) {
        this.principal = principal;
    }
    
    public Double getInterestRate() {
        return interestRate;
    }
    
    public void setInterestRate(Double interestRate) {
        this.interestRate = interestRate;
    }
    
    public Integer getTimeInMonths() {
        return timeInMonths;
    }
    
    public void setTimeInMonths(Integer timeInMonths) {
        this.timeInMonths = timeInMonths;
    }
    
    public String getCompoundingFrequency() {
        return compoundingFrequency;
    }
    
    public void setCompoundingFrequency(String compoundingFrequency) {
        this.compoundingFrequency = compoundingFrequency;
    }
}
