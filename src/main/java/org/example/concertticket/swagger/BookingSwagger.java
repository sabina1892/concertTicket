package org.example.concertticket.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.concertticket.dto.request.BookingRequest;
import org.example.concertticket.dto.request.PaymentConfirmationRequest;
import org.example.concertticket.dto.response.BookingCancelResponse;
import org.example.concertticket.dto.response.BookingResponse;
import org.example.concertticket.dto.response.PaymentConfirmationResponse;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Tag(name = "Booking", description = "Endpoints for ticket reservations, payments, and booking history")
public interface BookingSwagger {

    @Operation(summary = "Create a booking", description = "Initiates a ticket reservation for selected seats")
    @PostMapping
    BookingResponse createBooking(@RequestBody BookingRequest bookingRequest);

    @PutMapping("/confirm")
    @Operation(summary = "Confirm payment", description = "Finalizes the booking after a successful payment transaction")
    PaymentConfirmationResponse confirmPayment(@RequestBody PaymentConfirmationRequest paymentConfirmationRequest);

    @GetMapping
    @Operation(summary = "Get booking history", description = "Retrieves the booking history for the authenticated user")
    List<BookingResponse> getUserBookingHistory();

    @DeleteMapping
    @Operation(summary = "Cancel bookings", description = "Cancels pending or unpaid bookings for the user")
    BookingCancelResponse cancelBookings();
}
