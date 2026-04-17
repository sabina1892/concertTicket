package org.example.concertticket.mapper;

import org.example.concertticket.dto.request.BookingRequest;
import org.example.concertticket.dto.response.BookingCancelResponse;
import org.example.concertticket.dto.response.BookingResponse;
import org.example.concertticket.model.entity.BookingEntity;
import org.example.concertticket.model.entity.TicketEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface BookingMapper {
    @Mapping(target = "message", ignore = true)
    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "concertId", source = "concert.id")
    @Mapping(target = "ticketNumbers", expression = "java(mapTicketsToNumbers(bookingEntity.getTicketEntities()))")
    BookingResponse toResponse(BookingEntity bookingEntity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "expiresAt", ignore = true)
    @Mapping(target = "totalAmount", ignore = true)
    @Mapping(target = "bookingStatus", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "concert", ignore = true)
    @Mapping(target = "ticketEntities", ignore = true)
    BookingEntity toBookingEntity(BookingRequest bookingRequest);

    List<BookingResponse> toListBookingEntities(List<BookingEntity> bookingEntities);

    List<BookingCancelResponse> toListCancelBookingEntities(List<BookingEntity> bookingEntities);

    default List<String> mapTicketsToNumbers(List<TicketEntity> ticketEntities) {
        if (ticketEntities == null || ticketEntities.isEmpty()) {
            return new ArrayList<>();
        }
        return ticketEntities.stream()
                .map(TicketEntity::getTicketNumber)
                .collect(Collectors.toList());
    }
}
