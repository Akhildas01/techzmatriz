package com.Techzmatrix.Website.controller;

import com.Techzmatrix.Website.dto.ContactRequest;
import com.Techzmatrix.Website.entity.ContactMessage;
import com.Techzmatrix.Website.Service.ContactService;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "*")
public class ContactController {

    private final ContactService service;

    public ContactController(ContactService service) {
        this.service = service;
    }

    // ================= PUBLIC SUBMIT =================
    @PostMapping
    public String submit(@RequestBody ContactRequest request) {
        service.save(request);
        return "Message submitted successfully";
    }

    // ================= EMPLOYEE VIEW ALL =================
    @GetMapping("/all")
    @PreAuthorize("hasRole('EMPLOYEE')")
    public List<ContactMessage> getAllMessages() {
        return service.getAllMessages();
    }

    // ================= EMPLOYEE DELETE =================
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('EMPLOYEE')")
    public String deleteMessage(@PathVariable Long id) {
        service.deleteMessage(id);
        return "Message deleted successfully";
    }
}