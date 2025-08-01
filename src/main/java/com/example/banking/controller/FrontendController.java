package com.example.banking.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Controller for serving the frontend application
 * Handles routing for React SPA
 */
@Controller
public class FrontendController {
    
    /**
     * Serve the main frontend application for all non-API routes
     * This allows React Router to handle client-side routing
     */
    @GetMapping(value = {"/", "/login", "/signup", "/calculator", "/test", "/dashboard"})
    public String index() {
        return "index.html";
    }
    
    /**
     * Handle any other routes that don't match API endpoints
     * This ensures React Router can handle all client-side routes
     */
    @RequestMapping(value = "/{path:[^\\.]*}")
    public String redirect() {
        return "index.html";
    }
}
