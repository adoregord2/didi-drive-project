package com.drive.project.Service;

import java.net.http.HttpResponse;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.drive.project.DTO.AuthDto;
import com.drive.project.DTO.AuthDto.LoginRequest;
import com.drive.project.DTO.AuthDto.LoginRespose;
import com.drive.project.Model.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;

    public LoginRespose login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.username(),
                request.password())
        ) ;

        User user = new User();

        return new LoginRespose(null, null, null, null);
    }

}
