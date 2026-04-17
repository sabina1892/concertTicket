package org.example.concertticket.repository;

import org.example.concertticket.enums.SeatStatus;
import org.example.concertticket.model.entity.SeatEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Repository
public interface SeatRepository extends JpaRepository<SeatEntity,UUID> {
    @Query("""
        SELECT COUNT(s) >0 FROM SeatEntity s
        WHERE s.concertEntity.id = :concertEntityId
    """)
    boolean existsByConcertId(@Param("concertEntityId") UUID concertId);

    @Modifying
    @Query("""
        UPDATE SeatEntity s
        SET s.price = :price
        WHERE s.concertEntity.id = :concertId
        AND s.sectorEntity.zone.id = :zoneId
        AND s.seatStatus = 'AVAILABLE'
        """)
    int updatedPriceByConcertAndZone(@Param("concertId") UUID concertId,
                                     @Param("zoneId") UUID zoneId,
                                     @Param("price") BigDecimal price);

    @Modifying
    @Query("""
        UPDATE SeatEntity s
        SET s.seatStatus = :status
        WHERE s.id = :id 
        AND s.seatStatus = 'AVAILABLE'
        """)
    int updateStatusIfAvailable(@Param("id") UUID id,
                                @Param("status") SeatStatus status);

    Page<SeatEntity> findByConcertEntityIdAndSeatStatus(UUID concertId, SeatStatus status, Pageable pageable);

    Page<SeatEntity> findByConcertEntityIdAndSeatStatusAndPriceBetween(
            UUID concertId, SeatStatus status, BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable);

    @Query("""
        SELECT s FROM SeatEntity s 
        WHERE s.concertEntity.id = :concertId 
        AND s.sectorEntity.zone.id = :zoneId
        """)
    List<SeatEntity> findSeatsByConcertAndZone(
            @Param("concertId") UUID concertId,
            @Param("zoneId") UUID zoneId
    );

    @Modifying
    @Query("""
        UPDATE SeatEntity s
        SET s.seatStatus = 'AVAILABLE'
        WHERE s.id = :id
        AND s.seatStatus = 'RESERVED'
    """)
    int updateStatusIfReserved(@Param("id") UUID id);
}
