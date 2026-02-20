package com.Techzmatrix.Website.Repository;

import com.Techzmatrix.Website.entity.OtpToken;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OtpTokenRepository extends JpaRepository<OtpToken, String> {
}
