package org.example.concertticket.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ConcertUpdateResponse {
    private ConcertResponse concertResponse;
    private String message;
}
