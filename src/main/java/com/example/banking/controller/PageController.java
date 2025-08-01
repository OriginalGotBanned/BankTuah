package com.example.banking.controller;

import com.example.banking.dto.FixedDepositRequest;
import com.example.banking.dto.FixedDepositResponse;
import com.example.banking.service.FixedDepositService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for page endpoints
 * Handles calculator and test page requests
 */
@RestController
@RequestMapping
@CrossOrigin(origins = "*", maxAge = 3600)
public class PageController {
    
    private final FixedDepositService fixedDepositService;
    
    @Autowired
    public PageController(FixedDepositService fixedDepositService) {
        this.fixedDepositService = fixedDepositService;
    }
    
    /**
     * Calculator page endpoint (public)
     * @return HTML content for calculator page
     */
    @GetMapping("/calculator")
    public ResponseEntity<String> calculator() {
        String html = "<h1>Calculator Page</h1>";
        return ResponseEntity.ok()
            .header("Content-Type", "text/html")
            .body(html);
    }
    
    /**
     * Test page endpoint (protected)
     * @return HTML content for test page
     */
    @GetMapping("/test")
    public ResponseEntity<String> test() {
        String html = "<h1>Test Page</h1>";
        return ResponseEntity.ok()
            .header("Content-Type", "text/html")
            .body(html);
    }
    
    /**
     * Fixed Deposit Calculator API endpoint (public)
     * @param request Fixed deposit calculation parameters
     * @return Calculated fixed deposit details
     */
    @PostMapping("/api/calculate-fd")
    public ResponseEntity<FixedDepositResponse> calculateFixedDeposit(@Valid @RequestBody FixedDepositRequest request) {
        FixedDepositResponse response = fixedDepositService.calculateFixedDeposit(request);
        return ResponseEntity.ok(response);
    }
}
