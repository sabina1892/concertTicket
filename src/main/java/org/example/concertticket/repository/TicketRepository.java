package org.example.concertticket.repository;

import org.example.concertticket.model.entity.TicketEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TicketRepository extends JpaRepository<TicketEntity, UUID> {
    Optional<TicketEntity> findByTicketNumber(String ticketNumber);

    @Query("""
        SELECT t FROM TicketEntity t 
        WHERE t.bookingEntity.id = :bookingId
        ORDER BY t.issuedAt ASC
    """)
    List<TicketEntity> findByBookingId(@Param("bookingId") UUID bookingId);
}
