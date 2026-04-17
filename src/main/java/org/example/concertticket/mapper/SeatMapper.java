package org.example.concertticket.mapper;

import org.example.concertticket.dto.response.SeatDeleteResponse;
import org.example.concertticket.dto.response.SeatResponse;
import org.example.concertticket.dto.response.SeatUpdateResponse;
import org.example.concertticket.model.entity.SeatEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SeatMapper {

    @Mapping(target = "concertId", source = "concertEntity.id")
    @Mapping(target = "zoneId", source = "sectorEntity.zone.id")
    SeatResponse toResponse(SeatEntity seatEntity);

    List<SeatResponse> toListResponse(List<SeatEntity> seatEntityList);
    SeatUpdateResponse toUpdateResponse(SeatEntity seatEntity);
    SeatDeleteResponse toDeleteResponse(SeatEntity seatEntity);
}
