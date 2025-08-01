package com.example.banking.controller;

import com.example.banking.dto.AuthResponse;
import com.example.banking.dto.LoginRequest;
import com.example.banking.dto.SignupRequest;
import com.example.banking.entity.User;
import com.example.banking.service.UserService;
import com.example.banking.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for authentication endpoints
 * Handles user login, signup, and logout operations
 */
@RestController
@RequestMapping
@CrossOrigin(origins = "*", maxAge = 3600)
public class AuthController {
    
    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final JwtUtil jwtUtil;
    
    @Autowired
    public AuthController(AuthenticationManager authenticationManager, 
                         UserService userService, 
                         JwtUtil jwtUtil) {
        this.authenticationManager = authenticationManager;
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }
    
    /**
     * User login endpoint
     * @param loginRequest contains email and password
     * @return JWT token and user details
     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        // Authenticate user credentials
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                loginRequest.getEmail(),
                loginRequest.getPassword()
            )
        );
        
        // Generate JWT token
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String jwt = jwtUtil.generateToken(userDetails);
        
        // Get user details
        User user = userService.findByEmail(loginRequest.getEmail());
        
        return ResponseEntity.ok(new AuthResponse(jwt, user.getEmail(), user.getName()));
    }
    
    /**
     * User signup endpoint
     * @param signupRequest contains name, email, and password
     * @return success message
     */
    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(@Valid @RequestBody SignupRequest signupRequest) {
        // Create new user
        User user = userService.createUser(signupRequest);
        
        return ResponseEntity.ok(new AuthResponse("User registered successfully"));
    }
    
    /**
     * User logout endpoint
     * @param request HTTP request
     * @return success message
     */
    @PostMapping("/logout")
    public ResponseEntity<AuthResponse> logout(HttpServletRequest request) {
        // Clear security context
        SecurityContextHolder.clearContext();
        
        return ResponseEntity.ok(new AuthResponse("User logged out successfully"));
    }
}
