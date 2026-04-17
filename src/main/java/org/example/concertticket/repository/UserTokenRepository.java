package org.example.concertticket.repository;

import org.example.concertticket.enums.TokenType;
import org.example.concertticket.model.entity.UserTokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserTokenRepository extends JpaRepository<UserTokenEntity, UUID> {
    Optional<UserTokenEntity> findByToken(String token);
    Optional<UserTokenEntity> findByTokenAndTokenType(String token, TokenType type);
}
