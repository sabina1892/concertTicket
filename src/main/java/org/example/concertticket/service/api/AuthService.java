package org.example.concertticket.service.api;

import org.example.concertticket.dto.request.LoginRequest;
import org.example.concertticket.dto.request.RegisterRequest;
import org.example.concertticket.dto.response.AuthResponse;

public interface AuthService {
    void checkDuplicateEmail(String email);
    void checkDuplicatePhone(String phone);
    void register(RegisterRequest registerRequest);
    AuthResponse login(LoginRequest loginRequest);
    void verifyEmail(String tokenValue);
    void forgetPassword(String email);
    void resetPassword(String token, String newPassword);

}
