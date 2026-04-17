package org.example.concertticket.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data

@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VenueZoneRequest {
    private String zoneName;
    private UUID venueId;
}
