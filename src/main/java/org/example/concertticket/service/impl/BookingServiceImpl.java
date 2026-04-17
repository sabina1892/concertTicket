package org.example.concertticket.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.concertticket.dto.request.BookingRequest;
import org.example.concertticket.dto.request.PaymentConfirmationRequest;
import org.example.concertticket.dto.response.BookingCancelResponse;
import org.example.concertticket.dto.response.BookingResponse;
import org.example.concertticket.dto.response.PaymentConfirmationResponse;
import org.example.concertticket.enums.BookingStatus;
import org.example.concertticket.enums.SeatStatus;
import org.example.concertticket.mapper.BookingMapper;
import org.example.concertticket.mapper.PaymentMapper;
import org.example.concertticket.model.entity.BookingEntity;
import org.example.concertticket.model.entity.ConcertEntity;
import org.example.concertticket.model.entity.SeatEntity;
import org.example.concertticket.model.entity.TicketEntity;
import org.example.concertticket.model.entity.UserEntity;
import org.example.concertticket.repository.BookingRepository;
import org.example.concertticket.repository.SeatRepository;
import org.example.concertticket.repository.TicketRepository;
import org.example.concertticket.repository.UserRepository;
import org.example.concertticket.service.api.BookingService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class BookingServiceImpl implements BookingService {
    private final SeatRepository seatRepository;
    private final BookingMapper bookingMapper;
    private final BookingRepository bookingRepository;
    private final TicketRepository ticketRepository;
    private final PaymentMapper paymentMapper;
    private final UserRepository userRepository;

    @Override
    public BookingResponse createBooking(BookingRequest bookingRequest) {
        List<SeatEntity> selectedSeats = seatRepository.findAllById(
                bookingRequest.getSeatIds());

        if(selectedSeats.isEmpty()) {
            throw new EntityNotFoundException("None of places was selected");
        }

        boolean isAnySeatUnavailable = selectedSeats.stream()
                .anyMatch(seat -> !seat.getSeatStatus().equals(SeatStatus.AVAILABLE));

        if(isAnySeatUnavailable) {
            throw new IllegalStateException("Selected seat was sold or allocated");
        }

        String currentUserEmail = SecurityContextHolder.getContext().getAuthentication().getName();
        UserEntity user = userRepository.findByEmail(currentUserEmail)
                        .orElseThrow(() -> new EntityNotFoundException("User not found"));

        ConcertEntity concert = selectedSeats.get(0).getConcertEntity();

        BigDecimal totalAmount = selectedSeats.stream()
                .map(SeatEntity::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BookingEntity booking = bookingMapper.toBookingEntity(bookingRequest);
        booking.setTotalAmount(totalAmount);
        booking.setBookingStatus(BookingStatus.PENDING);
        booking.setSeatEntities(selectedSeats);
        booking.setExpiresAt(LocalDateTime.now().plusMinutes(15));
        booking.setTransactionId(UUID.randomUUID().toString());
        booking.setConcert(concert);
        booking.setUser(user);

        selectedSeats.forEach(seat -> {
                    seat.setSeatStatus(SeatStatus.RESERVED);
                    seat.getBookingEntities().add(booking);
                });

        BookingEntity savedBooking = bookingRepository.save(booking);
        seatRepository.saveAll(selectedSeats);

        BookingResponse response = bookingMapper.toResponse(savedBooking);
        response.setMessage("Booking successfully created and pls pay in 15 minutes");

        return response;
    }

    @Override
    public PaymentConfirmationResponse confirmPayment(PaymentConfirmationRequest paymentConfirmationRequest) {
        BookingEntity booking = bookingRepository.findById(paymentConfirmationRequest.getId())
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setBookingStatus(BookingStatus.CONFIRMED);
        booking.setTransactionId(paymentConfirmationRequest.getTransactionId());
        booking.getSeatEntities().forEach(seat -> seat.setSeatStatus(SeatStatus.SOLD));

        List<TicketEntity> ticketEntities = booking.getSeatEntities().stream()
                .map(seat -> TicketEntity.builder()
                        .ticketNumber(UUID.randomUUID().toString())
                        .seatEntity(seat)
                        .attendanceAge(18)
                        .bookingEntity(booking)
                        .issuedAt(LocalDateTime.now())
                        .build())
                .collect(Collectors.toCollection(ArrayList::new));

        ticketRepository.saveAll(ticketEntities);
        booking.setTicketEntities(ticketEntities);

        BookingEntity savedBooking = bookingRepository.save(booking);

        return paymentMapper.toResponse(savedBooking);
    }

    @Override
    public List<BookingResponse> getUserBookingHistory() {
        String currentEmail = SecurityContextHolder.getContext().getAuthentication().getName();
        UserEntity userEntity = userRepository.findByEmail(currentEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<BookingEntity> entities = bookingRepository.findAllByUserId(userEntity.getId());
        return bookingMapper.toListBookingEntities(entities);
    }

    @Override
    public BookingCancelResponse cancelBookings() {
        String currentEmail = SecurityContextHolder.getContext().getAuthentication().getName();
        UserEntity userEntity = userRepository.findByEmail(currentEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<BookingEntity> bookingEntities = bookingRepository.findAllByUserId(userEntity.getId());

        List<BookingEntity> expiredBooking = bookingEntities.stream()
                .filter(entity -> entity.getBookingStatus().equals(BookingStatus.PENDING))
                .filter(entity -> entity.getExpiresAt().isBefore(LocalDateTime.now()))
                .toList();

        expiredBooking.forEach(entity -> {
            entity.setBookingStatus(BookingStatus.CANCELLED);
            entity.getSeatEntities().forEach(seat -> seat.setSeatStatus(SeatStatus.AVAILABLE));
        });

        bookingRepository.saveAll(bookingEntities);

        return BookingCancelResponse.builder()
                .message("Booking cancelled")
                .build();
    }

    @Scheduled(fixedRate = 60000)
    public void autoCancel() {
        LocalDateTime now = LocalDateTime.now();
        List<BookingEntity> expiredBooking = bookingRepository.findAllByBookingStatusAndExpiresAtBefore(BookingStatus.PENDING, now);
        if(!expiredBooking.isEmpty()) {
            expiredBooking.forEach(entity -> {
                entity.setBookingStatus(BookingStatus.CANCELLED);
                entity.getSeatEntities().forEach(seat -> seat.setSeatStatus(SeatStatus.AVAILABLE));
            });
            bookingRepository.saveAll(expiredBooking);
        }
    }
}
