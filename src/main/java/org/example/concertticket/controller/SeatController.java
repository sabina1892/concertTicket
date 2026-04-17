package org.example.concertticket.controller;

import lombok.RequiredArgsConstructor;
import org.example.concertticket.dto.request.SeatUpdateRequest;
import org.example.concertticket.dto.response.SeatDeleteResponse;
import org.example.concertticket.dto.response.SeatResponse;
import org.example.concertticket.dto.response.SeatUpdateResponse;
import org.example.concertticket.service.api.SeatService;
import org.example.concertticket.swagger.SeatSwagger;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/seat")
public class SeatController implements SeatSwagger {
    private final SeatService seatService;

    @PostMapping("/generate/{concertId}")
    @PreAuthorize("hasRole('ADMIN')")
    @Override
    public void generateSeatsForConcerts(@PathVariable UUID concertId) {
        seatService.generateSeatsForConcerts(concertId);
    }

    @PatchMapping("/price")
    @PreAuthorize("hasRole('ADMIN')")
    @Override
    public SeatUpdateResponse updateSeatPrice(@RequestBody SeatUpdateRequest seatUpdateRequest) {
        return seatService.updateSeatPrice(seatUpdateRequest);
    }

    @GetMapping("/available/{concertId}")
    @Override
    public Page<SeatResponse> getAvailableSeatsByConcert(@PathVariable UUID concertId,
                                                         Pageable pageable) {
        return seatService.getAvailableSeatsByConcert(concertId, pageable);
    }

    @GetMapping("/available/{concertId}/price-range")
    @Override
    public Page<SeatResponse> getAvailableSeatsByPriceRange(@PathVariable UUID concertId,
                                                            @RequestParam BigDecimal minPrice,
                                                            @RequestParam BigDecimal maxPrice,
                                                            Pageable pageable) {
        return seatService.getAvailableSeatsByPriceRange(concertId, minPrice, maxPrice, pageable);
    }

    @DeleteMapping("/{seatId}")
    @PreAuthorize("hasRole('ADMIN')")
    @Override
    public SeatDeleteResponse deleteSeat(@PathVariable UUID seatId) {
        return seatService.deleteSeat(seatId);
    }
}
