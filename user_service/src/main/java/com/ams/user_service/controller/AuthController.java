package com.ams.user_service.controller;

import com.ams.user_service.dto.AuthResponse;
import com.ams.user_service.dto.LoginRequest;
import com.ams.user_service.dto.UserDto;
import com.ams.user_service.service.AuthService;
import jakarta.transaction.SystemException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(
            @Valid @RequestBody UserDto userDto
            ) throws SystemException {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.signup(userDto));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest loginRequest
    ) throws SystemException {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                authService.login(loginRequest.getEmail(), loginRequest.getPassword())
        );
    }
}
