package org.example.concertticket.service.api;

import org.example.concertticket.dto.request.SeatUpdateRequest;
import org.example.concertticket.dto.response.SeatDeleteResponse;
import org.example.concertticket.dto.response.SeatResponse;
import org.example.concertticket.dto.response.SeatUpdateResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface SeatService {
    void generateSeatsForConcerts(UUID concertId);
    SeatUpdateResponse updateSeatPrice(SeatUpdateRequest seatUpdateRequest);
    void blockSeats(List<UUID> seats);
    Page<SeatResponse> getAvailableSeatsByConcert(UUID concertId, Pageable pageable);
    List<SeatResponse> getSeatsByZone(UUID concertId, UUID zoneId);
    Page<SeatResponse> getAvailableSeatsByPriceRange(UUID concertId, BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable);
    void reserveSeat(UUID seatId);
    void releaseSeat(UUID seatId);
    void confirmSeatPurchase(List<UUID> seatIds);
    SeatDeleteResponse deleteSeat(UUID seatId);
}