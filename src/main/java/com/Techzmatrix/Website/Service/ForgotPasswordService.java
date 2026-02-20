package com.Techzmatrix.Website.Service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Techzmatrix.Website.entity.User;
import com.Techzmatrix.Website.Repository.UserRepository;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Service
public class ForgotPasswordService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    private Map<String, String> otpStorage = new HashMap<>();

    public ForgotPasswordService(UserRepository userRepository,
                                 PasswordEncoder passwordEncoder,
                                 EmailService emailService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }
//@Transactional
//    public void sendOtp(String email) {
//
//        User user = userRepository.findByEmail(email)
//                .orElseThrow(() -> new RuntimeException("Email not found"));
//
//        String otp = String.valueOf(new Random().nextInt(900000) + 100000);
//
//        otpStorage.put(email, otp);
//
//        emailService.sendEmail(
//                email,
//                "Password Reset OTP",
//                "Your OTP is: " + otp
//        );
//    }
//
//    public void resetPassword(String email, String otp, String newPassword) {
//
//        String storedOtp = otpStorage.get(email);
//
//        if (storedOtp == null || !storedOtp.equals(otp)) {
//            throw new RuntimeException("Invalid OTP");
//        }
//
//        User user = userRepository.findByEmail(email)
//                .orElseThrow(() -> new RuntimeException("Email not found"));
//
//        user.setPassword(passwordEncoder.encode(newPassword));
//        userRepository.save(user);
//
//        otpStorage.remove(email);
//    }
    
    @Transactional
    public void sendOtp(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email not found"));

        String otp = String.valueOf(new Random().nextInt(900000) + 100000);

        // 1. Update the User object (This maps to your DB columns)
        user.setResetOtp(otp);
        user.setOtpExpiry(LocalDateTime.now().plusMinutes(5)); 

        // 2. Save to DB
        userRepository.save(user);

        // 3. Send the email
//        emailService.sendEmail(
//                email,
//                "Password Reset OTP",
//                "Your OTP is: " + otp
     //   );
    }
    
    public void resetPassword(String email, String otp, String newPassword) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email not found"));

        // 1. Check if OTP matches and if it is not expired
        if (user.getResetOtp() == null || !user.getResetOtp().equals(otp)) {
            throw new RuntimeException("Invalid OTP");
        }
        
        if (user.getOtpExpiry().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP has expired");
        }

        // 2. Update password
        user.setPassword(passwordEncoder.encode(newPassword));
        
        // 3. Clear OTP fields so they can't be reused
        user.setResetOtp(null);
        user.setOtpExpiry(null);
        
        userRepository.save(user);
    }
}
