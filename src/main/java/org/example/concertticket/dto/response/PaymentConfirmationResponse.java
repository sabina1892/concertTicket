package org.example.concertticket.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
@Builder
public class PaymentConfirmationResponse {
    private UUID bookingId;
    private String status;
    private List<String> ticketNumbers;
    private String message;
}
