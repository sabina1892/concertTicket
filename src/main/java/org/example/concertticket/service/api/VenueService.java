package org.example.concertticket.service.api;

import org.example.concertticket.dto.request.VenueRequest;
import org.example.concertticket.dto.response.VenueDeleteResponse;
import org.example.concertticket.dto.response.VenueResponse;
import org.example.concertticket.dto.response.VenueUpdateResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface VenueService {
    VenueResponse createVenue(VenueRequest venueRequest);
    VenueUpdateResponse updateVenue(UUID id, VenueRequest venueRequest);
    Page<VenueResponse> getAllVenues(String searchText, Pageable pageable);
    VenueResponse getVenue(UUID venueId);
    VenueDeleteResponse deleteVenue(UUID venueId);
}
