package com.Techzmatrix.Website.Service;

import com.Techzmatrix.Website.dto.ContactRequest;
import com.Techzmatrix.Website.entity.ContactMessage;
import com.Techzmatrix.Website.Repository.ContactRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactService {

    private final ContactRepository repo;

    public ContactService(ContactRepository repo) {
        this.repo = repo;
    }

    // Save Contact Message
    public void save(ContactRequest request) {
        ContactMessage msg = new ContactMessage();
        msg.setName(request.getName());
        msg.setEmail(request.getEmail());
        msg.setMessage(request.getMessage());
        msg.setPhno(request.getPhno());
        msg.setSubject(request.getSubject());

        repo.save(msg);
    }

    // Get All Messages (Admin/Employee Use)
    public List<ContactMessage> getAllMessages() {
        return repo.findAll();
    }

    // Delete Message
    public void deleteMessage(Long id) {
        repo.deleteById(id);
    }
}