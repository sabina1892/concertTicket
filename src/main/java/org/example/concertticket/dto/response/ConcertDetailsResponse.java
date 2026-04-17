package org.example.concertticket.dto.response;

import lombok.Builder;
import lombok.Data;
import org.example.concertticket.enums.ConcertStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
public class ConcertDetailsResponse {
    private UUID id;
    private String concertName;
    private String description;
    private LocalDateTime eventTime;
    private ConcertStatus concertStatus;
    private VenueResponse venue;
    private List<SeatResponse> seats;
}
