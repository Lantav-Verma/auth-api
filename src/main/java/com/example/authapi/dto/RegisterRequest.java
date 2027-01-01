package com.example.authapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "Name is Required")
        String name,
        @NotBlank(message = "Email is Required")
        @Email(message = "Email format is invalid")
        String email,

        @NotBlank(message = "Password is Required")
        @Size(min = 6,message = "Password must be at least 6 characters")
        String password) {}