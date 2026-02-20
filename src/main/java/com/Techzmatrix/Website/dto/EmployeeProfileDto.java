package com.Techzmatrix.Website.dto;

public class EmployeeProfileDto {

    private String name;
    private String department;
    private String designation;
    private String username;

    public EmployeeProfileDto(String name,
                              String department,
                              String designation,
                              String username) {
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.username = username;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getDesignation() {
        return designation;
    }

    public String getUsername() {
        return username;
    }
}
