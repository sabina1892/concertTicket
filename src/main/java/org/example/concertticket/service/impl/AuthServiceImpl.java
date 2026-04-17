package org.example.concertticket.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.concertticket.dto.request.LoginRequest;
import org.example.concertticket.dto.request.RegisterRequest;
import org.example.concertticket.dto.response.AuthResponse;
import org.example.concertticket.enums.TokenType;
import org.example.concertticket.enums.UserRole;
import org.example.concertticket.exceptions.EmailAlreadyExistException;
import org.example.concertticket.exceptions.InvalidTokenException;
import org.example.concertticket.exceptions.PhoneAlreadyExistException;
import org.example.concertticket.model.entity.UserEntity;
import org.example.concertticket.model.entity.UserTokenEntity;
import org.example.concertticket.repository.UserRepository;
import org.example.concertticket.repository.UserTokenRepository;
import org.example.concertticket.service.api.AuthService;
import org.example.concertticket.service.api.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserTokenRepository userTokenRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Override
    public void checkDuplicateEmail(String email) {
        if(userRepository.existsByEmail(email)){
            throw new EmailAlreadyExistException();
        };
    }

    @Override
    public void checkDuplicatePhone(String phone) {
        if(userRepository.existsByPhone(phone)){
            throw new PhoneAlreadyExistException();
        };
    }

    @Override
    @Transactional
    public void register(RegisterRequest registerRequest) {
        checkDuplicateEmail(registerRequest.getEmail());
        checkDuplicatePhone(registerRequest.getPhone());

        String password = passwordEncoder.encode(registerRequest.getPassword());

        UserEntity userEntity = UserEntity.builder()
                .email(registerRequest.getEmail())
                .password(password)
                .phone(registerRequest.getPhone())
                .role(UserRole.USER)
                .firstName(registerRequest.getFirstName())
                .lastName(registerRequest.getLastName())
                .enabled(false)
                .build();

        userRepository.save(userEntity);

        String tokenValue = UUID.randomUUID().toString();
        UserTokenEntity userTokenEntity = UserTokenEntity.builder()
                .token(tokenValue)
                .user(userEntity)
                .tokenType(TokenType.REGISTRATION)
                .expireDate(LocalDateTime.now().plusHours(24))
                .build();

        userTokenRepository.save(userTokenEntity);
    }

    @Override
    @Transactional
    public AuthResponse login(LoginRequest loginRequest) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getEmail(),
                        loginRequest.getPassword()
                )
        );

        UserEntity userEntity = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new RuntimeException("User Not Found"));


        if(!userEntity.isEnabled()){
            throw new RuntimeException("Account is not enabled");
        }

        String token = jwtService.generateToken(userEntity);

        return AuthResponse.builder()
                .token(token)
                .build();
    }

    @Override
    @Transactional
    public void verifyEmail(String tokenValue) {
        UserTokenEntity userTokenEntity = userTokenRepository.findByToken(tokenValue)
                .orElseThrow(InvalidTokenException::new);

        if(userTokenEntity.getTokenType() != TokenType.REGISTRATION){
            throw new InvalidTokenException();
        }

        if(userTokenEntity.isExpired()){
            throw new InvalidTokenException();
        }

        UserEntity userEntity = userTokenEntity.getUser();
        userEntity.setEnabled(true);
        userRepository.save(userEntity);

        userTokenRepository.delete(userTokenEntity);
    }

    @Override
    public void forgetPassword(String email) {
        UserEntity userEntity = userRepository.findByEmail(email).orElseThrow(RuntimeException::new);
        if(!userEntity.isEnabled()){
            throw new RuntimeException("Account is not enabled");
        }

        String resetToken = UUID.randomUUID().toString();
        UserTokenEntity userTokenEntity = UserTokenEntity.builder()
                .token(resetToken)
                .tokenType(TokenType.FORGOT_PASSWORD)
                .user(userEntity)
                .expireDate(LocalDateTime.now().plusMinutes(10))
                .build();

        userTokenRepository.save(userTokenEntity);
    }

    @Override
    @Transactional
    public void resetPassword(String token, String newPassword) {
        UserTokenEntity userTokenEntity = userTokenRepository.findByTokenAndTokenType(token, TokenType.FORGOT_PASSWORD)
                .orElseThrow(InvalidTokenException::new);

        if(userTokenEntity.getExpireDate().isBefore(LocalDateTime.now())){
            userTokenRepository.delete(userTokenEntity);
            throw new InvalidTokenException();
        }

        UserEntity userEntity = userTokenEntity.getUser();
        userEntity.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(userEntity);

        userTokenRepository.delete(userTokenEntity);
    }
}