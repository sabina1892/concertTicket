package org.example.concertticket.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.concertticket.dto.response.AuthResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.example.concertticket.dto.request.LoginRequest;
import org.example.concertticket.dto.request.RegisterRequest;

@Tag(name = "Authentication", description = "Operations for user registration, login, and password management")
public interface AuthSwagger {

    @Operation(summary = "Register a new user", description = "Creates a new user account and triggers email verification")
    @PostMapping("/register")
    void register(@RequestBody RegisterRequest registerRequest);

    @Operation(summary = "User login", description = "Authenticates user and returns a JWT token")
    @PostMapping("/login")
    AuthResponse login(@RequestBody LoginRequest loginRequest);

    @Operation(summary = "Verify email", description = "Verifies user's email address using the token sent via email")
    @GetMapping("/verify-email")
    void verifyEmail(@RequestParam String tokenValue);

    @Operation(summary = "Forget password", description = "Initiates password reset process by sending a link to the user's email")
    @PostMapping("/forget-password")
    void forgetPassword(@RequestParam String email);

    @Operation(summary = "Reset password", description = "Sets a new password using the reset token provided")
    @PutMapping("/reset-password")
    void resetPassword(@RequestParam String token, @RequestParam String newPassword);
}
