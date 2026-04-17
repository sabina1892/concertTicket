package org.example.concertticket.mapper;

import org.example.concertticket.dto.request.VenueZoneRequest;
import org.example.concertticket.dto.response.VenueZoneResponse;
import org.example.concertticket.model.entity.VenueZoneEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface VenueZoneMapper {
    VenueZoneResponse toResponse(VenueZoneEntity venueZoneEntity);
    void updateVenueZoneEntity(VenueZoneRequest venueZoneRequest,
                               @MappingTarget VenueZoneEntity venueZoneEntity);
}
