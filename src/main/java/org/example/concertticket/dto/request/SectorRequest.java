package org.example.concertticket.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SectorRequest {
    @NotBlank
    private String sectorName;

    @Min(1)
    private int capacity;

    @Min(0)
    private boolean isSeated;

    private BigDecimal price;
    private int rowsCount;
    private int seatPerRow;
    private UUID zoneId;
}
