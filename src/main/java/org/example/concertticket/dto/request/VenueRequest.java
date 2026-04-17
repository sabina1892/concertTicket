package org.example.concertticket.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VenueRequest {
    private String venueName;
    private String address;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private String mapUrl;
}
