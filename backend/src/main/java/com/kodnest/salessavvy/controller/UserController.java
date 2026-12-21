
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
import com.kodnest.salessavvy.constant.ApiConstants;
import com.kodnest.salessavvy.constant.CorsConstants;
import com.kodnest.salessavvy.constant.MessageConstants;
import com.kodnest.salessavvy.constant.ResponseConstants;
import com.kodnest.salessavvy.constant.RequestConstants;

@RestController
@CrossOrigin(origins = {CorsConstants.LOCALHOST_5174, CorsConstants.LOOPBACK_5174})
@RequestMapping(ApiConstants.API_USERS)
public class UserController {

    private final UserService userService;
    
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping(ApiConstants.USER_REGISTER)
    public ResponseEntity<?> registerUser(@RequestBody RegistrationRequest request) {
        try {
            User registeredUser = userService.registerUser(request);
            return ResponseEntity.ok(Map.of(
                    ResponseConstants.MESSAGE, MessageConstants.USER_REGISTERED_SUCCESSFULLY,
                    ResponseConstants.USER, Map.of(
                            RequestConstants.USER_ID, registeredUser.getUserId(),
                            ResponseConstants.USERNAME, registeredUser.getUsername(),
                            ResponseConstants.EMAIL, registeredUser.getEmail(),
                            ResponseConstants.ROLE, registeredUser.getRole().name())));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}