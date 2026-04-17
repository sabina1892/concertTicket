package org.example.concertticket.controller;

import lombok.RequiredArgsConstructor;
import org.example.concertticket.dto.request.VenueZoneRequest;
import org.example.concertticket.dto.response.VenueZoneDeleteResponse;
import org.example.concertticket.dto.response.VenueZoneResponse;
import org.example.concertticket.dto.response.VenueZoneUpdateResponse;
import org.example.concertticket.service.api.VenueZoneService;
import org.example.concertticket.swagger.VenueZoneSwagger;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/venueZone")
public class VenueZoneController implements VenueZoneSwagger {
    private final VenueZoneService venueZoneService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Override
    public VenueZoneResponse createVenueZone(@RequestBody VenueZoneRequest venueZoneRequest) {
        return venueZoneService.createVenueZone(venueZoneRequest);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Override
    public VenueZoneUpdateResponse updateVenueZone(@PathVariable UUID id,
                                                   @RequestBody VenueZoneRequest venueZoneRequest) {
        return venueZoneService.updateVenueZone(id, venueZoneRequest);
    }

    @GetMapping("/venue/{venueId}")
    @Override
    public List<VenueZoneResponse> getZonesByVenueId(@PathVariable UUID venueId) {
        return venueZoneService.getZonesByVenueId(venueId);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Override
    public VenueZoneDeleteResponse deleteVenueZone(@PathVariable UUID id) {
        return venueZoneService.deleteVenueZone(id);
    }
}
