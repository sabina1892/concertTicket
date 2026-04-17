package org.example.concertticket.dto.response;

import lombok.Builder;
import lombok.Data;
import org.example.concertticket.enums.SeatStatus;

import java.util.UUID;

@Data
@Builder
public class SeatDeleteResponse {
    private UUID id;
    private String message;
    private SeatStatus status;
}
