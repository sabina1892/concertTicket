package org.example.concertticket.dto.response;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Data
@Builder
@Getter
@Setter
public class VenueZoneDeleteResponse {
    private UUID id;
    private String message;
    private boolean success;
}
