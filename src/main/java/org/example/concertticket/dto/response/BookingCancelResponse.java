package org.example.concertticket.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class BookingCancelResponse {
    private UUID bookingId;
    private String previousStatus;
    private String message;
    private LocalDateTime cancelledAt;
}
