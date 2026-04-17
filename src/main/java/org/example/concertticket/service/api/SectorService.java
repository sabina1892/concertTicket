package org.example.concertticket.service.api;

import org.example.concertticket.dto.request.SectorRequest;
import org.example.concertticket.dto.response.SectorDeleteResponse;
import org.example.concertticket.dto.response.SectorResponse;
import org.example.concertticket.dto.response.SectorUpdateResponse;

import java.util.List;
import java.util.UUID;

public interface SectorService {
    SectorResponse createSector(SectorRequest sectorRequest);
    SectorUpdateResponse updateSector(UUID id, SectorRequest sectorRequest);
    SectorResponse getSector(UUID id);
    List<SectorResponse> getSectorByZoneId(UUID zoneId);
    SectorDeleteResponse deleteSector(UUID id);
}
