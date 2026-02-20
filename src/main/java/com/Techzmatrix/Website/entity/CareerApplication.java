package com.Techzmatrix.Website.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "career_applications")
public class CareerApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String phone;
    private String message;
    private boolean replied = false;

    @ManyToOne
    @JoinColumn(name = "career_id")
    private Career career;

    // Constructors
    public CareerApplication() {}
    public CareerApplication(String name, String email, String phone, String message, Career career) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.message = message;
        this.career = career;
        this.replied = false;
    }

    // Getters
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getMessage() { return message; }
    public boolean isReplied() { return replied; }
    public Career getCareer() { return career; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setMessage(String message) { this.message = message; }
    public void setReplied(boolean replied) { this.replied = replied; }
    public void setCareer(Career career) { this.career = career; }
}
