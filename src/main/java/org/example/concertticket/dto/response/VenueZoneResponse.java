package org.example.concertticket.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class VenueZoneResponse {
    private UUID id;
    private String zoneName;
    private UUID venueId;
}
