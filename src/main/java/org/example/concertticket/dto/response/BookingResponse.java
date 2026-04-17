package org.example.concertticket.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.concertticket.enums.BookingStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BookingResponse {
    private UUID id;
    private BigDecimal totalAmount;
    private BookingStatus bookingStatus;
    private LocalDateTime expiresAt;
    private String message;
    private String transactionId;
    private UUID concertId;
    private UUID userId;
    private List<String> ticketNumbers;
}
