package org.example.concertticket.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VenueZoneUpdateResponse {
    private VenueZoneResponse venueZoneResponse;
    private String message;
}
