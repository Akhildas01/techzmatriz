package com.Techzmatrix.Website.Service;

import java.time.LocalDateTime;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.Techzmatrix.Website.Repository.UserRepository;
import com.Techzmatrix.Website.entity.User;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JavaMailSender mailSender;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JavaMailSender mailSender) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.mailSender = mailSender;
    }

    // 1️⃣ Send OTP automatically
    public void sendOtp(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Generate 6-digit OTP
        String otp = String.valueOf((int)((Math.random() * 900000) + 100000));
        user.setResetOtp(otp);
        user.setOtpExpiry(LocalDateTime.now().plusMinutes(10));
        userRepository.save(user);

        // Send OTP via email
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(user.getEmail());
        message.setSubject("Techzmatrix Password Reset OTP");
        message.setText("Hello " + user.getUsername() + ",\n\n" +
                        "Your OTP to reset your password is: " + otp + "\n" +
                        "This OTP is valid for 10 minutes.\n\n" +
                        "If you did not request a password reset, please ignore this email.\n\n" +
                        "Techzmatrix Team");
        mailSender.send(message);

        System.out.println("OTP sent to " + user.getEmail() + ": " + otp); // for debugging
    }

    // 2️⃣ Validate OTP
    public void validateOtp(String email, String otp) {
        User user = userRepository.findByEmailAndResetOtp(email, otp)
                .orElseThrow(() -> new RuntimeException("Invalid OTP"));

        if (user.getOtpExpiry() == null || user.getOtpExpiry().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP expired");
        }
    }

    // 3️⃣ Reset password
    public void resetPassword(String email, String otp, String newPassword) {
        validateOtp(email, otp);
        User user = userRepository.findByEmail(email).get();
        user.setPassword(passwordEncoder.encode(newPassword));
        user.setResetOtp(null);
        user.setOtpExpiry(null);
        userRepository.save(user);
    }
}
