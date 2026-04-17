package org.example.concertticket.dto.request;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class PaymentConfirmationRequest {
    private UUID id; //bookingId
    String transactionId;
}
