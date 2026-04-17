package org.example.concertticket.controller;

import lombok.RequiredArgsConstructor;
import org.example.concertticket.dto.request.BookingRequest;
import org.example.concertticket.dto.request.PaymentConfirmationRequest;
import org.example.concertticket.dto.response.BookingCancelResponse;
import org.example.concertticket.dto.response.BookingResponse;
import org.example.concertticket.dto.response.PaymentConfirmationResponse;
import org.example.concertticket.service.api.BookingService;
import org.example.concertticket.swagger.BookingSwagger;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/booking")
public class BookingController implements BookingSwagger {
    private final BookingService bookingService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @Override
    public BookingResponse createBooking(@RequestBody BookingRequest bookingRequest) {
        return bookingService.createBooking(bookingRequest);
    }

    @PutMapping("/confirm")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @Override
    public PaymentConfirmationResponse confirmPayment(
           @RequestBody PaymentConfirmationRequest paymentConfirmationRequest) {
        return bookingService.confirmPayment(paymentConfirmationRequest);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @Override
    public List<BookingResponse> getUserBookingHistory() {
        return bookingService.getUserBookingHistory();
    }

    @DeleteMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @Override
    public BookingCancelResponse cancelBookings() {
        return bookingService.cancelBookings();
    }
}
