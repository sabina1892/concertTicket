package org.example.concertticket.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.concertticket.dto.request.VenueZoneRequest;
import org.example.concertticket.dto.response.SectorResponse;
import org.example.concertticket.dto.response.VenueZoneDeleteResponse;
import org.example.concertticket.dto.response.VenueZoneResponse;
import org.example.concertticket.dto.response.VenueZoneUpdateResponse;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.UUID;

@Tag(name = "Venue Zone", description = "Management of zones and sectors within a venue")
public interface VenueZoneSwagger {

    @PostMapping
    @Operation(summary = "Create venue zone", description = "Defines a new zone for a specific venue")
    VenueZoneResponse createVenueZone(@RequestBody VenueZoneRequest venueZoneRequest);

    @PutMapping("/{id}")
    @Operation(summary = "Update venue zone", description = "Updates the details of an existing zone by its ID")
    VenueZoneUpdateResponse updateVenueZone(@PathVariable UUID id, @RequestBody VenueZoneRequest venueZoneRequest);

    @GetMapping("/venue/{venueId}")
    @Operation(summary = "Get zones by venue", description = "Retrieves all zones associated with a specific venue ID")
    List<VenueZoneResponse> getZonesByVenueId(@PathVariable UUID venueId);

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete venue zone", description = "Removes a zone from the system")
    VenueZoneDeleteResponse deleteVenueZone(@PathVariable UUID id);
}
