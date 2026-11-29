
package com.kodnest.salessavvy.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kodnest.salessavvy.dto.RegistrationRequest;
import com.kodnest.salessavvy.entity.User;
import com.kodnest.salessavvy.service.UserService;

@RestController
@CrossOrigin(origins = {"http://localhost:5174", "http://127.0.0.1:5174"})
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegistrationRequest request) {
        try {
            User registeredUser = userService.registerUser(request);
            return ResponseEntity.ok(Map.of(
                    "message", "User registered successfully",
                    "user", Map.of(
                            "userId", registeredUser.getUserId(),
                            "username", registeredUser.getUsername(),
                            "email", registeredUser.getEmail(),
                            "role", registeredUser.getRole().name())));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}