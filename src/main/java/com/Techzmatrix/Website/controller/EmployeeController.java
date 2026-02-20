package com.Techzmatrix.Website.controller;

import com.Techzmatrix.Website.entity.Employee;
import com.Techzmatrix.Website.entity.User;
import com.Techzmatrix.Website.Repository.EmployeeRepository;
import com.Techzmatrix.Website.Repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;

    public EmployeeController(EmployeeRepository employeeRepository,
                              UserRepository userRepository) {
        this.employeeRepository = employeeRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/profile")
    public String employeeProfile(Authentication authentication) {

        String username = authentication.getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Employee emp = employeeRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        return "Name: " + emp.getName()
                + ", Department: " + emp.getDepartment()
                + ", Designation: " + emp.getDesignation();
    }
}
