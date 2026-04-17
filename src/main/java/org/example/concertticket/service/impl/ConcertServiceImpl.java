package org.example.concertticket.service.impl;

import jakarta.persistence.EntityNotFoundException;

import lombok.RequiredArgsConstructor;
import org.example.concertticket.dto.request.ConcertRequest;
import org.example.concertticket.dto.response.ConcertDeleteResponse;
import org.example.concertticket.dto.response.ConcertDetailsResponse;
import org.example.concertticket.dto.response.ConcertFilterResponse;
import org.example.concertticket.dto.response.ConcertResponse;
import org.example.concertticket.dto.response.ConcertUpdateResponse;
import org.example.concertticket.dto.response.FavoriteResponse;
import org.example.concertticket.enums.ConcertStatus;
import org.example.concertticket.mapper.ConcertMapper;
import org.example.concertticket.model.entity.ConcertEntity;
import org.example.concertticket.model.entity.UserEntity;
import org.example.concertticket.model.entity.VenueEntity;
import org.example.concertticket.repository.ConcertRepository;
import org.example.concertticket.repository.UserRepository;
import org.example.concertticket.repository.VenueRepository;
import org.example.concertticket.service.api.ConcertService;
import org.example.concertticket.service.api.SeatService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ConcertServiceImpl implements ConcertService {
    private final ConcertRepository concertRepository;
    private final VenueRepository venueRepository;
    private final ConcertMapper concertMapper;
    private final UserRepository userRepository;
    private final SeatService seatService;

    @Override
    @Transactional
    public ConcertResponse createConcert(ConcertRequest concertRequest) {
        VenueEntity venueEntity = venueRepository.findById(concertRequest.getVenueId())
                .orElseThrow(() -> new EntityNotFoundException("Venue not found"));

        ConcertEntity concertEntity = ConcertEntity.builder()
                .concertName(concertRequest.getConcertName())
                .description(concertRequest.getDescription())
                .eventTime(concertRequest.getEventTime())
                .concertStatus(ConcertStatus.ACTIVE)
                .venue(venueEntity).build();

        seatService.generateSeatsForConcerts(concertRepository.save(concertEntity).getId());

        return concertMapper.toResponse(concertRepository.save(concertEntity));
    }

    @Override
    @Transactional
    public ConcertUpdateResponse updateConcert(UUID concertId, ConcertRequest concertRequest) {
        ConcertEntity concertEntity = concertRepository.findById(concertId)
                .orElseThrow(() -> new EntityNotFoundException("Venue not found"));

        concertMapper.UpdateResponse(concertRequest, concertEntity);

        return ConcertUpdateResponse.builder()
                .concertResponse(concertMapper.toResponse(concertRepository.save(concertEntity)))
                .message("Concert updated")
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public ConcertDetailsResponse getConcert(UUID concertId) {
        ConcertEntity concertEntity = concertRepository.findById(concertId)
                .orElseThrow(() -> new EntityNotFoundException("Concert not found"));

        return concertMapper.toDetailsResponse(concertEntity);
    }

    @Override
    public Page<ConcertResponse> getConcertsByVenue(UUID venueId, Pageable pageable) {
        if (!venueRepository.existsById(venueId)) {
            throw new EntityNotFoundException("Venue not found with id: " + venueId);
        }
        Page<ConcertEntity> concertEntities = concertRepository.findAllByVenueId(venueId, pageable);

        return concertEntities.map(concertMapper::toResponse);
    }

    @Override
    public Page<ConcertResponse> getAllActiveConcerts(Pageable pageable) {
        Page<ConcertEntity> concertEntities = concertRepository.findAllByConcertStatus(ConcertStatus.ACTIVE, pageable);

        return concertEntities.map(concertMapper::toResponse);
    }

    @Override
    public Page<ConcertFilterResponse> filterConcert(String searchText, Pageable pageable) {
        Page<ConcertEntity> concertEntities = concertRepository.findByConcertNameContainingIgnoreCase(searchText, pageable);
        return concertEntities.map(concertMapper::toFilterResponse);
    }

    @Override
    @Transactional
    public ConcertDeleteResponse deleteConcert(UUID id) {
        ConcertEntity concertEntity = concertRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Venue not found"));

        concertRepository.delete(concertEntity);

        return ConcertDeleteResponse.builder()
                .id(id)
                .message("Concert " + concertEntity.getConcertName() + " has been deleted")
                .success(true)
                .build();
    }

    @Override
    @Transactional
    public FavoriteResponse favoriteByUser(UUID concertId) {
        String currentUserEmail = SecurityContextHolder.getContext().getAuthentication().getName();
        UserEntity userEntity = userRepository.findByEmail(currentUserEmail)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        ConcertEntity concertEntity = concertRepository.findById(concertId)
                .orElseThrow(() -> new EntityNotFoundException("Venue not found"));

        String message;
        boolean isFavoriteNow;

        if (userEntity.getFavoriteConcerts().contains(concertEntity)) {
            userEntity.getFavoriteConcerts().remove(concertEntity);
            isFavoriteNow = false;
            message = "Removed from favorite";
        } else {
            userEntity.getFavoriteConcerts().add(concertEntity);
            isFavoriteNow = true;
            message = "Added to favorite";
        }

        return FavoriteResponse.builder()
                .isFavorite(isFavoriteNow)
                .concertId(concertId)
                .message(message).build();
    }
}
