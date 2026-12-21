package com.kodnest.salessavvy.controller;


import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kodnest.salessavvy.dto.LoginRequest;
import com.kodnest.salessavvy.entity.User;
import com.kodnest.salessavvy.service.AuthService;
import com.kodnest.salessavvy.constant.ApiConstants;
import com.kodnest.salessavvy.constant.AuthConstants;
import com.kodnest.salessavvy.constant.CorsConstants;
import com.kodnest.salessavvy.constant.MessageConstants;
import com.kodnest.salessavvy.constant.RequestConstants;
import com.kodnest.salessavvy.constant.ResponseConstants;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@CrossOrigin(origins = {CorsConstants.LOCALHOST_5174, CorsConstants.LOCALHOST_5175}, allowCredentials = CorsConstants.ALLOW_CREDENTIALS)
@RequestMapping(ApiConstants.API_AUTH)

public class AuthController {
    private final AuthService authService;
    
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    
    @PostMapping(ApiConstants.AUTH_LOGIN)
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest, HttpServletResponse response) {
        try {
            User user = authService.authenticate(loginRequest.getUsername(), loginRequest.getPassword());
            String token = authService.generateToken(user);

            Cookie cookie = new Cookie(RequestConstants.AUTH_TOKEN_COOKIE, token);
            cookie.setHttpOnly(true);
            cookie.setSecure(false); // Set to true if using HTTPS
            cookie.setPath("/");
            cookie.setMaxAge(AuthConstants.COOKIE_MAX_AGE_SECONDS);
            cookie.setDomain("localhost");
            response.addCookie(cookie);
           // Optional but useful
            
            response.addHeader("Set-Cookie",
                    String.format("authToken=%s; HttpOnly; Path=/; Max-Age=3600; SameSite=None", token));

            
            Map<String, Object> responseBody = new HashMap<>();
            responseBody.put(ResponseConstants.MESSAGE, MessageConstants.LOGIN_SUCCESSFUL);
            responseBody.put(ResponseConstants.ROLE, user.getRole().name());
            responseBody.put(ResponseConstants.USERNAME, user.getUsername());

            return ResponseEntity.ok(responseBody);
            
        } 
        catch (RuntimeException e) 
        {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of(ResponseConstants.ERROR, e.getMessage()));
        }
    }

    
    @PostMapping(ApiConstants.AUTH_LOGOUT)
    public ResponseEntity<Map<String, String>> logout(HttpServletRequest request,HttpServletResponse response) {
        try {
        	User user=(User) request.getAttribute(RequestConstants.AUTHENTICATED_USER);
            authService.logout(user);
            Cookie cookie = new Cookie(RequestConstants.AUTH_TOKEN_COOKIE, null);
            cookie.setHttpOnly(true);
            cookie.setMaxAge(AuthConstants.COOKIE_DELETED_MAX_AGE);
            cookie.setPath("/");
            response.addCookie(cookie);
            Map<String, String> responseBody = new HashMap<>();
            responseBody.put(ResponseConstants.MESSAGE, MessageConstants.LOGOUT_SUCCESSFUL);
            return ResponseEntity.ok(responseBody);
        } catch (RuntimeException e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put(ResponseConstants.MESSAGE, MessageConstants.LOGOUT_FAILED);
            return ResponseEntity.status(500).body(errorResponse);
        }
    }
    
}

