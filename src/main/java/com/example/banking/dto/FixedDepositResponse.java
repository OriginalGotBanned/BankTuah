package com.example.banking.dto;

/**
 * Data Transfer Object for Fixed Deposit calculation responses
 */
public class FixedDepositResponse {
    
    private Double principal;
    private Double interestRate;
    private Integer timeInMonths;
    private String compoundingFrequency;
    private Double maturityAmount;
    private Double totalInterest;
    private Double monthlyInterest;
    private String calculationBreakdown;
    
    // Constructors
    public FixedDepositResponse() {}
    
    public FixedDepositResponse(Double principal, Double interestRate, Integer timeInMonths, 
                               String compoundingFrequency, Double maturityAmount, Double totalInterest, 
                               Double monthlyInterest, String calculationBreakdown) {
        this.principal = principal;
        this.interestRate = interestRate;
        this.timeInMonths = timeInMonths;
        this.compoundingFrequency = compoundingFrequency;
        this.maturityAmount = maturityAmount;
        this.totalInterest = totalInterest;
        this.monthlyInterest = monthlyInterest;
        this.calculationBreakdown = calculationBreakdown;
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
    
    public Double getMaturityAmount() {
        return maturityAmount;
    }
    
    public void setMaturityAmount(Double maturityAmount) {
        this.maturityAmount = maturityAmount;
    }
    
    public Double getTotalInterest() {
        return totalInterest;
    }
    
    public void setTotalInterest(Double totalInterest) {
        this.totalInterest = totalInterest;
    }
    
    public Double getMonthlyInterest() {
        return monthlyInterest;
    }
    
    public void setMonthlyInterest(Double monthlyInterest) {
        this.monthlyInterest = monthlyInterest;
    }
    
    public String getCalculationBreakdown() {
        return calculationBreakdown;
    }
    
    public void setCalculationBreakdown(String calculationBreakdown) {
        this.calculationBreakdown = calculationBreakdown;
    }
}
