package com.example.banking.service;

import com.example.banking.dto.FixedDepositRequest;
import com.example.banking.dto.FixedDepositResponse;
import org.springframework.stereotype.Service;

import java.text.DecimalFormat;

/**
 * Service class for Fixed Deposit calculations
 * Handles compound interest calculations with different compounding frequencies
 */
@Service
public class FixedDepositService {
    
    private final DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");
    
    /**
     * Calculate Fixed Deposit maturity amount and interest
     * Formula: A = P(1 + r/n)^(nt)
     * Where: A = final amount, P = principal, r = annual interest rate, 
     *        n = compounding frequency, t = time in years
     */
    public FixedDepositResponse calculateFixedDeposit(FixedDepositRequest request) {
        double principal = request.getPrincipal();
        double annualRate = request.getInterestRate() / 100.0; // Convert percentage to decimal
        double timeInYears = request.getTimeInMonths() / 12.0;
        int compoundingFrequency = getCompoundingFrequency(request.getCompoundingFrequency());
        
        // Calculate compound interest
        double maturityAmount = principal * Math.pow(
            (1 + annualRate / compoundingFrequency), 
            compoundingFrequency * timeInYears
        );
        
        double totalInterest = maturityAmount - principal;
        double monthlyInterest = totalInterest / request.getTimeInMonths();
        
        // Create calculation breakdown
        String breakdown = createCalculationBreakdown(
            principal, annualRate * 100, timeInYears, 
            request.getCompoundingFrequency(), maturityAmount, totalInterest
        );
        
        return new FixedDepositResponse(
            principal,
            request.getInterestRate(),
            request.getTimeInMonths(),
            request.getCompoundingFrequency(),
            Math.round(maturityAmount * 100.0) / 100.0,
            Math.round(totalInterest * 100.0) / 100.0,
            Math.round(monthlyInterest * 100.0) / 100.0,
            breakdown
        );
    }
    
    /**
     * Get compounding frequency as integer
     */
    private int getCompoundingFrequency(String frequency) {
        switch (frequency.toUpperCase()) {
            case "MONTHLY":
                return 12;
            case "QUARTERLY":
                return 4;
            case "HALF_YEARLY":
                return 2;
            case "YEARLY":
                return 1;
            default:
                return 4; // Default to quarterly
        }
    }
    
    /**
     * Create detailed calculation breakdown
     */
    private String createCalculationBreakdown(double principal, double rate, double years, 
                                            String frequency, double maturityAmount, double totalInterest) {
        StringBuilder breakdown = new StringBuilder();
        breakdown.append("Calculation Details:\n");
        breakdown.append("Principal Amount: ₹").append(decimalFormat.format(principal)).append("\n");
        breakdown.append("Interest Rate: ").append(rate).append("% per annum\n");
        breakdown.append("Time Period: ").append(years).append(" years\n");
        breakdown.append("Compounding: ").append(frequency).append("\n");
        breakdown.append("Maturity Amount: ₹").append(decimalFormat.format(maturityAmount)).append("\n");
        breakdown.append("Total Interest Earned: ₹").append(decimalFormat.format(totalInterest)).append("\n");
        breakdown.append("Effective Yield: ").append(
            decimalFormat.format((totalInterest / principal) * 100)
        ).append("%");
        
        return breakdown.toString();
    }
}
