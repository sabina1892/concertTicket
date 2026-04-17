package org.example.concertticket.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class FavoriteResponse {
    private UUID concertId;
    private String message;
    private boolean isFavorite;
}
