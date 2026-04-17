package org.example.concertticket.mapper;

import org.example.concertticket.dto.response.PaymentConfirmationResponse;
import org.example.concertticket.model.entity.BookingEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PaymentMapper {
    @Mapping(target = "status", constant = "SUCCESS")
    @Mapping(target = "message", constant = "Payment was completed successfully")
    @Mapping(source = "id", target = "bookingId")
    @Mapping(target = "ticketNumbers", expression = "java(bookingEntity.getTicketEntities().stream().map(t -> t.getTicketNumber()).toList())")
    PaymentConfirmationResponse toResponse(BookingEntity bookingEntity);
}
