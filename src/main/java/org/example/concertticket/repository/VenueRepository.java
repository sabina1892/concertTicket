package org.example.concertticket.repository;

import org.example.concertticket.model.entity.VenueEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface VenueRepository extends JpaRepository<VenueEntity, UUID> {
    Optional<VenueEntity> findByVenueNameIgnoreCase(String name);

    @Query("""
            SELECT v FROM VenueEntity v WHERE 
            (:searchText IS NULL OR LOWER(v.venueName) LIKE LOWER(CONCAT('%', :searchText, '%')))""")
    Page<VenueEntity> filterByVenueNameIgnoreCase(@Param("searchText") String searchText, Pageable pageable);
}
