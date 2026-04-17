package org.example.concertticket.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class SectorResponse {
    private UUID id;
    private String sectorName;
    private int capacity;
    private int rowsCount;
    private int seatPerRow;
    private boolean isSeated;
    private BigDecimal price;
    private UUID zoneId;
}
