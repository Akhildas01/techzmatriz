package com.Techzmatrix.Website.Service;

import com.Techzmatrix.Website.entity.User;
import com.Techzmatrix.Website.Repository.UserRepository;
import com.Techzmatrix.Website.Security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class AuthService {

    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepo,
                       PasswordEncoder encoder,
                       JwtUtil jwtUtil) {
        this.userRepo = userRepo;
        this.encoder = encoder;
        this.jwtUtil = jwtUtil;
    }

    // ================= LOGIN =================
    public String login(String username, String password) {

        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!encoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwtUtil.generateToken(user.getUsername(), user.getRole());
    }

    // ================= REGISTER =================
    public void register(String username, String email, String password, String role) {

        User user = new User(
                username,
                email,
                encoder.encode(password),
                role
        );

        userRepo.save(user);
    }

    // ================= FORGOT PASSWORD (OTP GENERATION) =================
    public void forgotPassword(String email) {

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Generate 6-digit OTP
        String otp = String.valueOf(100000 + new Random().nextInt(900000));

        user.setResetOtp(otp);
        user.setOtpExpiry(LocalDateTime.now().plusMinutes(5));

        userRepo.save(user);

        // For now we just print OTP (later you can send email)
        System.out.println("Generated OTP: " + otp);
    }

    // ================= RESET PASSWORD =================
    public void resetPassword(String email, String otp, String newPassword) {

        User user = userRepo.findByEmailAndResetOtp(email, otp)
                .orElseThrow(() -> new RuntimeException("Invalid OTP or Email"));

        if (user.getOtpExpiry() == null ||
            user.getOtpExpiry().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP expired");
        }

        user.setPassword(encoder.encode(newPassword));
        user.setResetOtp(null);
        user.setOtpExpiry(null);

        userRepo.save(user);
    }

    // ================= DELETE USER (AUTHENTICATED) =================
    public void deleteUser(String username) {

        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        userRepo.delete(user);
    }
}
