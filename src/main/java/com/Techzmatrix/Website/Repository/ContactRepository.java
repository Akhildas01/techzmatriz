package com.Techzmatrix.Website.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Techzmatrix.Website.entity.ContactMessage;

public interface ContactRepository extends JpaRepository<ContactMessage, Long> {
}
