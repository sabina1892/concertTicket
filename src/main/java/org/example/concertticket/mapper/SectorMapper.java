package org.example.concertticket.mapper;

import org.example.concertticket.dto.request.SectorRequest;
import org.example.concertticket.dto.response.SectorDeleteResponse;
import org.example.concertticket.dto.response.SectorResponse;
import org.example.concertticket.dto.response.SectorUpdateResponse;
import org.example.concertticket.model.entity.SectorEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface SectorMapper {
    SectorEntity toEntity(SectorRequest request);
    SectorResponse toResponse(SectorEntity sectorEntity);
    SectorDeleteResponse toDeleteResponse(SectorEntity sectorEntity);
    SectorUpdateResponse toUpdateResponse(SectorEntity sectorEntity);
    void updateEntityFromRequest(SectorRequest request,
                                 @MappingTarget SectorEntity entity);
}
