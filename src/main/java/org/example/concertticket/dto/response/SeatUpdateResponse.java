package org.example.concertticket.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class SeatUpdateResponse {
    private String concertName;
    private String zoneName;
    private BigDecimal price;
    private String message;
}
