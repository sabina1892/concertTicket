package org.example.concertticket.controller;

import lombok.RequiredArgsConstructor;
import org.example.concertticket.dto.request.VenueRequest;
import org.example.concertticket.dto.response.VenueResponse;
import org.example.concertticket.dto.response.VenueUpdateResponse;
import org.example.concertticket.service.api.VenueService;
import org.example.concertticket.swagger.VenueSwagger;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/venue")
public class VenueController implements VenueSwagger {
    private final VenueService venueService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Override
    public VenueResponse createVenue(@RequestBody VenueRequest venueRequest) {
        return venueService.createVenue(venueRequest);
    }

    @GetMapping
    @Override
    public Page<VenueResponse> getAllVenues(@RequestParam(required = false) String searchText, Pageable pageable) {
        return venueService.getAllVenues(searchText, pageable);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Override
    public VenueUpdateResponse updateVenue(@PathVariable UUID id,
                                           @RequestBody VenueRequest venueRequest) {
        return venueService.updateVenue(id, venueRequest);
    }
}
