package org.example.concertticket.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ConcertFilterResponse {
    String concertName;
}
