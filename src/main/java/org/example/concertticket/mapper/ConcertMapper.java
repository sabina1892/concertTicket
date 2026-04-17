package org.example.concertticket.mapper;

import org.example.concertticket.dto.request.ConcertRequest;
import org.example.concertticket.dto.response.ConcertDeleteResponse;
import org.example.concertticket.dto.response.ConcertDetailsResponse;
import org.example.concertticket.dto.response.ConcertFilterResponse;
import org.example.concertticket.dto.response.ConcertResponse;
import org.example.concertticket.model.entity.ConcertEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ConcertMapper {
    ConcertResponse toResponse(ConcertEntity entity);
    ConcertDeleteResponse toDeleteResponse(ConcertEntity entity);
    void UpdateResponse(ConcertRequest concertRequest,
                        @MappingTarget ConcertEntity entity);
    ConcertFilterResponse toFilterResponse(ConcertEntity concertentity);

    @Mapping(target = "seats", source = "seats")
    ConcertDetailsResponse toDetailsResponse(ConcertEntity entity);
}
