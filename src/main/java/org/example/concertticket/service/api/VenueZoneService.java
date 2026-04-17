package org.example.concertticket.service.api;

import org.example.concertticket.dto.request.VenueZoneRequest;
import org.example.concertticket.dto.response.VenueZoneDeleteResponse;
import org.example.concertticket.dto.response.VenueZoneResponse;
import org.example.concertticket.dto.response.VenueZoneUpdateResponse;

import java.util.List;
import java.util.UUID;

public interface VenueZoneService {
    VenueZoneResponse createVenueZone(VenueZoneRequest venueZoneRequest);
    VenueZoneUpdateResponse updateVenueZone(UUID id, VenueZoneRequest venueZoneRequest);
    List<VenueZoneResponse> getZonesByVenueId(UUID venueId);
    VenueZoneDeleteResponse deleteVenueZone(UUID id);
}
