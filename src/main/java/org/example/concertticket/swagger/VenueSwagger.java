package org.example.concertticket.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.concertticket.dto.request.VenueRequest;
import org.example.concertticket.dto.request.VenueZoneRequest;
import org.example.concertticket.dto.response.SectorResponse;
import org.example.concertticket.dto.response.VenueResponse;
import org.example.concertticket.dto.response.VenueUpdateResponse;
import org.example.concertticket.dto.response.VenueZoneResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.UUID;

@Tag(name = "Venue", description = "Operations related to concert venues and hall layouts")
public interface VenueSwagger {

    @PostMapping
    @Operation(summary = "Create a venue", description = "Adds a new concert hall or stadium to the system")
    VenueResponse createVenue(@RequestBody VenueRequest venueRequest);

    @GetMapping
    @Operation(summary = "Get all venues", description = "Retrieves a paginated list of venues with optional search filtering")
    Page<VenueResponse> getAllVenues(@RequestParam(required = false) String searchText, Pageable pageable);

    @PutMapping("/{id}")
    @Operation(summary = "Update venue", description = "Updates general information of a venue by ID")
    VenueUpdateResponse updateVenue(@PathVariable UUID id, @RequestBody VenueRequest venueRequest);
}

