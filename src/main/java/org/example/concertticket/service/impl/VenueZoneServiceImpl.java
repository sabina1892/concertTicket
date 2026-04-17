package org.example.concertticket.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.concertticket.dto.request.VenueZoneRequest;
import org.example.concertticket.dto.response.VenueZoneDeleteResponse;
import org.example.concertticket.dto.response.VenueZoneResponse;
import org.example.concertticket.dto.response.VenueZoneUpdateResponse;
import org.example.concertticket.mapper.VenueZoneMapper;
import org.example.concertticket.model.entity.VenueEntity;
import org.example.concertticket.model.entity.VenueZoneEntity;
import org.example.concertticket.repository.VenueRepository;
import org.example.concertticket.repository.VenueZoneRepository;
import org.example.concertticket.service.api.VenueZoneService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VenueZoneServiceImpl implements VenueZoneService {
    private final VenueZoneRepository venueZoneRepository;
    private final VenueRepository venueRepository;
    private final VenueZoneMapper venueZoneMapper;

    @Override
    @Transactional
    public VenueZoneResponse createVenueZone(VenueZoneRequest venueZoneRequest) {
        VenueEntity venueEntity = venueRepository.findById(venueZoneRequest.getVenueId()).
                orElseThrow(()->new EntityNotFoundException("Venue not found"));

        VenueZoneEntity venueZoneEntity = VenueZoneEntity.builder()
                .zoneName(venueZoneRequest.getZoneName())
                .venue(venueEntity)
                .build();
        return venueZoneMapper.toResponse(venueZoneRepository.save(venueZoneEntity));
    }

    @Override
    @Transactional
    public VenueZoneUpdateResponse updateVenueZone(UUID id, VenueZoneRequest venueZoneRequest) {
        VenueZoneEntity venueZoneEntity = venueZoneRepository.findById(id)
                .orElseThrow(()->new EntityNotFoundException("Venue not found"));

        venueZoneMapper.updateVenueZoneEntity(venueZoneRequest, venueZoneEntity);

        VenueEntity venue = venueRepository.findById(venueZoneRequest.getVenueId())
                .orElseThrow(() -> new EntityNotFoundException("Venue not found"));

        venueZoneEntity.setVenue(venue);

        venueZoneMapper.updateVenueZoneEntity(venueZoneRequest, venueZoneEntity);
        return VenueZoneUpdateResponse.builder()
                .venueZoneResponse(venueZoneMapper.toResponse(venueZoneRepository.save(venueZoneEntity)))
                .message("VenueZone updated successfully")
                .build();
    }

    @Override
    public List<VenueZoneResponse> getZonesByVenueId(UUID venueId) {
        List<VenueZoneEntity> venueZones = venueZoneRepository.getZonesByVenueId(venueId);

        return venueZones.stream()
                .map(venueZoneMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public VenueZoneDeleteResponse deleteVenueZone(UUID id) {
        VenueZoneEntity venueZoneEntity = venueZoneRepository.findById(id)
                .orElseThrow(()->new EntityNotFoundException("Venue not found"));

        venueZoneRepository.delete(venueZoneEntity);
        return VenueZoneDeleteResponse.builder()
                .id(id)
                .message("VenueZone " + venueZoneEntity.getZoneName() + " has been deleted")
                .success(true)
                .build();
    }
}
