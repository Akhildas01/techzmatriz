package com.Techzmatrix.Website.Repository;

import com.Techzmatrix.Website.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.Techzmatrix.Website.entity.Role;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByRole(Role role);
    Optional<User> findByUsername(String username);
    
    Optional<User> findByEmailAndResetOtp(String email, String resetOtp);
}
