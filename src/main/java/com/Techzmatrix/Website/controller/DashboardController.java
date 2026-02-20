package com.Techzmatrix.Website.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/user")
    public ResponseEntity<String> userDashboard() {
        return ResponseEntity.ok("Welcome USER Dashboard");
    }

    @PreAuthorize("hasRole('EMPLOYEE')")
    @GetMapping("/employee")
    public ResponseEntity<String> employeeDashboard() {
        return ResponseEntity.ok("Welcome EMPLOYEE Dashboard");
    }
    
}
