package org.example.concertticket.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.concertticket.dto.request.SectorRequest;
import org.example.concertticket.dto.response.SectorDeleteResponse;
import org.example.concertticket.dto.response.SectorResponse;
import org.example.concertticket.dto.response.SectorUpdateResponse;
import org.example.concertticket.mapper.SectorMapper;
import org.example.concertticket.model.entity.SectorEntity;
import org.example.concertticket.model.entity.VenueZoneEntity;
import org.example.concertticket.repository.SectorRepository;
import org.example.concertticket.repository.VenueZoneRepository;
import org.example.concertticket.service.api.SectorService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SectorServiceImpl implements SectorService {
    private final SectorRepository sectorRepository;
    private final SectorMapper sectorMapper;
    private final VenueZoneRepository venueZoneRepository;

    @Override
    @Transactional
    public SectorResponse createSector(SectorRequest sectorRequest) {
        VenueZoneEntity zoneEntity = venueZoneRepository.findById(sectorRequest.getZoneId())
                .orElseThrow(() -> new EntityNotFoundException("Zone not found"));

        int actualRows = sectorRequest.isSeated() ? sectorRequest.getRowsCount() : 0;
        int actualSeat = sectorRequest.isSeated() ? sectorRequest.getSeatPerRow() : 0;

        SectorEntity sectorEntity = SectorEntity.builder()
                .sectorName(sectorRequest.getSectorName())
                .capacity(sectorRequest.getCapacity())
                .rowsCount(actualRows)
                .price(sectorRequest.getPrice())
                .seatPerRow(actualSeat)
                .isSeated(sectorRequest.isSeated())
                .zone(zoneEntity)
                .build();

        return sectorMapper.toResponse(sectorRepository.save(sectorEntity));
    }

    @Override
    @Transactional
    public SectorUpdateResponse updateSector(UUID id, SectorRequest sectorRequest) {
        SectorEntity sectorEntity = sectorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Sector not found"));

        sectorMapper.updateEntityFromRequest(sectorRequest, sectorEntity);

        VenueZoneEntity zoneEntity = venueZoneRepository.findById(sectorRequest.getZoneId())
                .orElseThrow(() -> new EntityNotFoundException("Zone not found"));

        sectorEntity.setZone(zoneEntity);

        if(!sectorRequest.isSeated()) {
            sectorRequest.setRowsCount(0);
            sectorRequest.setSeatPerRow(0);
        }

        return SectorUpdateResponse.builder()
                .sector(sectorMapper.toResponse(sectorRepository.save(sectorEntity)))
                .message("Sector updated successfully")
                .build();
    }

    @Override
    public SectorResponse getSector(UUID id) {
        SectorEntity sectorEntity = sectorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Sector not found"));

        return sectorMapper.toResponse(sectorEntity);
    }

    @Override
    public List<SectorResponse> getSectorByZoneId(UUID zoneId) {
        List<SectorEntity> sectors = sectorRepository.findAllByZoneId(zoneId);

        return sectors.stream()
                .map(sectorMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public SectorDeleteResponse deleteSector(UUID id) {
        SectorEntity sectorEntity = sectorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Sector not found"));

        sectorRepository.delete(sectorEntity);

        return SectorDeleteResponse.builder()
                .id(id)
                .message("Sector '" + sectorEntity.getSectorName() + "' has been deleted")
                .success(true)
                .build();
    }
}
