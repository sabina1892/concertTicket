package org.example.concertticket.dto.request;

import jakarta.validation.constraints.FutureOrPresent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.concertticket.enums.ConcertStatus;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConcertRequest {
    private String concertName;
    private String description;
    @FutureOrPresent
    private LocalDateTime eventTime;
    private UUID venueId;
    private ConcertStatus concertStatus;
}
