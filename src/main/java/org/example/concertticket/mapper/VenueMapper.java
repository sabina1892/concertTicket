package org.example.concertticket.mapper;

import org.example.concertticket.dto.request.VenueRequest;
import org.example.concertticket.dto.response.VenueDeleteResponse;
import org.example.concertticket.dto.response.VenueResponse;
import org.example.concertticket.dto.response.VenueUpdateResponse;
import org.example.concertticket.model.entity.VenueEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VenueMapper {
    VenueResponse toResponse(VenueEntity venueEntity);
    VenueUpdateResponse toUpdateResponse(VenueEntity venueEntity);
    VenueDeleteResponse toDeleteResponse(VenueEntity venueEntity);
    List<VenueResponse> toResponses(List<VenueEntity> venueEntities);
    void updateVenueFromRequest(VenueRequest venue,
                     @MappingTarget VenueEntity venueEntity);
}
