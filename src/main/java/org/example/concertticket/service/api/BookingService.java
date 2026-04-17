package org.example.concertticket.service.api;

import org.example.concertticket.dto.response.BookingCancelResponse;
import org.example.concertticket.dto.response.BookingResponse;
import org.example.concertticket.dto.request.BookingRequest;
import org.example.concertticket.dto.response.PaymentConfirmationResponse;
import org.example.concertticket.dto.request.PaymentConfirmationRequest;

import java.util.List;

public interface BookingService {
    BookingResponse createBooking(BookingRequest bookingRequest);
    PaymentConfirmationResponse confirmPayment(PaymentConfirmationRequest paymentConfirmationRequest);
    List<BookingResponse> getUserBookingHistory();
    BookingCancelResponse cancelBookings();
}
