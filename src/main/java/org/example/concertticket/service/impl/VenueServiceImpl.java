package org.example.concertticket.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.concertticket.dto.request.VenueRequest;
import org.example.concertticket.dto.response.VenueDeleteResponse;
import org.example.concertticket.dto.response.VenueResponse;
import org.example.concertticket.dto.response.VenueUpdateResponse;
import org.example.concertticket.mapper.VenueMapper;
import org.example.concertticket.model.entity.VenueEntity;
import org.example.concertticket.repository.VenueRepository;
import org.example.concertticket.service.api.VenueService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class VenueServiceImpl implements VenueService {

    private final VenueRepository venueRepository;
    private final VenueMapper venueMapper;

    @Override
    @Transactional
    public VenueResponse createVenue(VenueRequest venueRequest) {
        VenueEntity entity = VenueEntity.builder()
                .venueName(venueRequest.getVenueName())
                .address(venueRequest.getAddress())
                .latitude(venueRequest.getLatitude())
                .longitude(venueRequest.getLongitude())
                .mapUrl(venueRequest.getMapUrl())
                .build();
        return venueMapper.toResponse(venueRepository.save(entity));
    }

    @Override
    @Transactional
    public VenueUpdateResponse updateVenue(UUID id, VenueRequest venueRequest) {
        VenueEntity entity = venueRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Venue not found"));

        venueMapper.updateVenueFromRequest(venueRequest, entity);

        return VenueUpdateResponse.builder()
                .venue(venueMapper.toResponse(venueRepository.save(entity)))
                .message("Venue updated successfully").build();
    }

    @Override
    public Page<VenueResponse> getAllVenues(String searchText, Pageable pageable) {
        Page<VenueEntity> venueEntities = venueRepository.filterByVenueNameIgnoreCase(searchText, pageable);
        return venueEntities.map(venueMapper::toResponse);
    }

    @Override
    public VenueResponse getVenue(UUID venueId) {
        return venueMapper.toResponse(venueRepository.findById(venueId)
                .orElseThrow(() -> new EntityNotFoundException("Venue not found")));
    }

    @Override
    @Transactional
    public VenueDeleteResponse deleteVenue(UUID venueId) {
        VenueEntity venueEntity = venueRepository.findById(venueId)
                .orElseThrow(() -> new EntityNotFoundException("Venue not found"));

        venueRepository.delete(venueEntity);

        return VenueDeleteResponse.builder()
                .id(venueId)
                .message("Venue " + venueEntity.getVenueName() + " has been deleted")
                .success(true)
                .build();
    }
}
