package com.drive.project.DTO;

import jakarta.validation.constraints.NotBlank;

public class AuthDto {

    public record LoginRequest(
            @NotBlank(message = "Username cannot be blank") 
            String username,
            @NotBlank(message = "Password cannot be blank") 
            String password) {
    }

    public record LoginRespose(
            String token,
            String type,
            String username,
            String name) {
    }
}
