package org.example.concertticket.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Data
@Builder
public class VenueZoneDetailsResponse {
    private UUID id;
    private String zoneName;
    private UUID venueId;
    private List<SeatResponse> seats;
}
