package org.example.concertticket.repository;

import org.example.concertticket.model.entity.VenueZoneEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface VenueZoneRepository extends JpaRepository<VenueZoneEntity, UUID> {
    List<VenueZoneEntity> getZonesByVenueId(UUID venueId);
}
