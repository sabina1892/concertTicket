package org.example.concertticket.service.api;

import org.example.concertticket.model.entity.UserEntity;
import org.springframework.security.core.userdetails.UserDetails;

public interface JwtService {
    String extractEmail(String token);
    String generateToken(UserEntity user);
    boolean isTokenValid(String token, UserDetails userDetails);
}
