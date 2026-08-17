package com.drive.project.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.drive.project.DTO.AuthDto;
import com.drive.project.DTO.AuthDto.LoginRequest;
import com.drive.project.DTO.AuthDto.LoginRespose;
import com.drive.project.Service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginRespose> postMethodName(@Valid @RequestBody LoginRequest request) {
        LoginRespose response = authService.login(request);
        return ResponseEntity.ok(response);
    }
    

}
