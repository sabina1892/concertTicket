package org.example.concertticket.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.data.domain.Pageable;
import org.example.concertticket.dto.request.SeatUpdateRequest;
import org.example.concertticket.dto.response.SeatResponse;
import org.example.concertticket.dto.response.SeatUpdateResponse;
import org.example.concertticket.dto.response.SeatDeleteResponse;
import java.math.BigDecimal;


import java.util.UUID;

@Tag(name = "Seat", description = "Management of concert seating, pricing, and availability")
public interface SeatSwagger {

    @Operation(summary = "Generate seats for concert", description = "Automatically generates seating map for a specific concert based on venue layout")
    @PostMapping("/generate/{concertId}")
    void generateSeatsForConcerts(@PathVariable UUID concertId);

    @Operation(summary = "Update seat price", description = "Updates the price for specific seats or zones")
    @PatchMapping("/price")
    SeatUpdateResponse updateSeatPrice(@RequestBody SeatUpdateRequest seatUpdateRequest);

    @Operation(summary = "Get available seats", description = "Returns a paginated list of available seats for a specific concert")
    @GetMapping("/available/{concertId}")
    Page<SeatResponse> getAvailableSeatsByConcert(@PathVariable UUID concertId,
                                                  @PageableDefault(sort = "id", direction = Sort.Direction.ASC)Pageable pageable);

    @Operation(summary = "Get seats by price range", description = "Filters available seats for a concert within a specific price range")
    @GetMapping("/available/{concertId}/price-range")
    Page<SeatResponse> getAvailableSeatsByPriceRange(
            @PathVariable UUID concertId,
            @RequestParam BigDecimal minPrice,
            @RequestParam BigDecimal maxPrice,
            Pageable pageable);

    @Operation(summary = "Delete seat", description = "Removes a seat from the concert layout")
    @DeleteMapping("/{seatId}")
    SeatDeleteResponse deleteSeat(@PathVariable UUID seatId);
}
