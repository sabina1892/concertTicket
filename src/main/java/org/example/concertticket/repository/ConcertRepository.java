package org.example.concertticket.repository;

import org.example.concertticket.enums.ConcertStatus;
import org.example.concertticket.model.entity.ConcertEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ConcertRepository extends JpaRepository<ConcertEntity, UUID> {

    Page<ConcertEntity> findAllByVenueId(UUID venueId, Pageable pageable);

    Page<ConcertEntity> findAllByConcertStatus(ConcertStatus concertStatus, Pageable pageable);

    Page<ConcertEntity> findByConcertNameContainingIgnoreCase(String concertName, Pageable pageable);
}
