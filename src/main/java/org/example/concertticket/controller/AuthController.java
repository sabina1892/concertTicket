package org.example.concertticket.controller;

import lombok.RequiredArgsConstructor;
import org.example.concertticket.dto.request.LoginRequest;
import org.example.concertticket.dto.request.RegisterRequest;
import org.example.concertticket.dto.response.AuthResponse;
import org.example.concertticket.service.api.AuthService;
import org.example.concertticket.swagger.AuthSwagger;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController implements AuthSwagger {
    private final AuthService authService;

    @PostMapping("/register")
    @Override
    public void register(@RequestBody RegisterRequest registerRequest) {
        authService.register(registerRequest);
    }

    @PostMapping("/login")
    @Override
    public AuthResponse login(@RequestBody LoginRequest loginRequest) {
        return authService.login(loginRequest);
    }

    @GetMapping("/verify-email")
    @Override
    public void verifyEmail(@RequestParam String tokenValue) {
        authService.verifyEmail(tokenValue);
    }

    @PostMapping("/forget-password")
    @Override
    public void forgetPassword(@RequestParam String email) {
        authService.forgetPassword(email);
    }

    @PutMapping("/reset-password")
    @Override
    public void resetPassword(@RequestParam String token,
                              @RequestParam String newPassword) {
        authService.resetPassword(token, newPassword);

    }
}
