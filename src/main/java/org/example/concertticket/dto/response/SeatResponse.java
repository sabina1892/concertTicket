package org.example.concertticket.dto.response;

import lombok.Builder;
import lombok.Data;
import org.example.concertticket.enums.SeatStatus;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
public class SeatResponse {
    private UUID id;
    private int rowNumber;
    private int seatNumber;
    private BigDecimal price;
    private SeatStatus seatStatus;
    private UUID zoneId;
    private UUID concertId;
}
