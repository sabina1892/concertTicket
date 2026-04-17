package org.example.concertticket.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class ConcertDeleteResponse {
    private UUID id;
    private String message;
    private boolean success;
}
