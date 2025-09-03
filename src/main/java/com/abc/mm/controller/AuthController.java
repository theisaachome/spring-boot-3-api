package com.abc.mm.controller;

import com.abc.mm.payload.AuthResponse;
import com.abc.mm.payload.LoginRequest;
import com.abc.mm.payload.RegisterRequest;
import com.abc.mm.service.AppAuthenticationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AppAuthenticationService authenticationService;

    public AuthController(AppAuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest dto) {
        var result = authenticationService.register(dto);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest dto) {
        return new ResponseEntity<>(authenticationService.login(dto), HttpStatus.OK);
    }
}
