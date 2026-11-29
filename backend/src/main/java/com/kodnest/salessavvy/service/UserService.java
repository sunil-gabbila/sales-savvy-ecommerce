package com.kodnest.salessavvy.service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.LocalDateTime;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.kodnest.salessavvy.dto.RegistrationRequest;
import com.kodnest.salessavvy.entity.Role;
import com.kodnest.salessavvy.entity.User;
import com.kodnest.salessavvy.repository.UserRepository;
@Service
public class UserService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final String adminRegistrationKey;

    @Autowired
    public UserService(UserRepository userRepository,
                       @Value("${salessavvy.admin.registration-key:}") String adminRegistrationKey) {
        this.userRepository = userRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
        this.adminRegistrationKey = adminRegistrationKey;
    }

    public User registerUser(RegistrationRequest request) {
        if (request == null || isBlank(request.username()) || isBlank(request.email())
                || isBlank(request.password()) || isBlank(request.role())) {
            throw new IllegalArgumentException("Username, email, password, and role are required");
        }

        Role role;
        try {
            role = Role.valueOf(request.role().trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Role must be ADMIN or CUSTOMER");
        }

        if (role == Role.ADMIN && !hasValidAdminRegistrationKey(request.adminRegistrationKey())) {
            throw new IllegalArgumentException("A valid admin registration key is required");
        }

        // Check if username or email already exists
        if (userRepository.findByUsername(request.username()).isPresent()) {
            throw new IllegalArgumentException("Username is already taken");
        }
        if (userRepository.findByEmail(request.email()).isPresent()) {
            throw new IllegalArgumentException("Email is already registered");
        }

        LocalDateTime now = LocalDateTime.now();
        User user = new User(request.username(), request.email(), passwordEncoder.encode(request.password()), role, now, now);
        return userRepository.save(user);
    }

    private boolean hasValidAdminRegistrationKey(String providedKey) {
        return adminRegistrationKey != null && !adminRegistrationKey.isBlank()
                && providedKey != null
                && MessageDigest.isEqual(
                        adminRegistrationKey.getBytes(StandardCharsets.UTF_8),
                        providedKey.getBytes(StandardCharsets.UTF_8));
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
