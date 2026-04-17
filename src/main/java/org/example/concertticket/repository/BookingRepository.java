package org.example.concertticket.repository;

import org.example.concertticket.enums.BookingStatus;
import org.example.concertticket.model.entity.BookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface BookingRepository extends JpaRepository<BookingEntity, UUID> {
    List<BookingEntity> findAllByUserId(UUID userId);

    List<BookingEntity> findAllByBookingStatusAndExpiresAtBefore(BookingStatus status, LocalDateTime expiresAt);
}
