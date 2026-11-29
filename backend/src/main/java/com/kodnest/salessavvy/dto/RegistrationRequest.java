package com.kodnest.salessavvy.dto;

public record RegistrationRequest(
        String username,
        String email,
        String password,
        String role,
        String adminRegistrationKey) {
}