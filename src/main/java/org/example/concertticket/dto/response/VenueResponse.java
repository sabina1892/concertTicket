package org.example.concertticket.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VenueResponse {
    private UUID id;
    private String venueName;
    private String address;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private String mapUrl;
}
