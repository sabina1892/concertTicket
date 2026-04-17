package org.example.concertticket.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.concertticket.dto.request.SeatUpdateRequest;
import org.example.concertticket.dto.response.SeatDeleteResponse;
import org.example.concertticket.dto.response.SeatResponse;
import org.example.concertticket.dto.response.SeatUpdateResponse;
import org.example.concertticket.enums.SeatStatus;
import org.example.concertticket.exceptions.SeatsAlreadyExistException;
import org.example.concertticket.exceptions.SeatsAlreadyReservedException;
import org.example.concertticket.mapper.SeatMapper;
import org.example.concertticket.model.entity.ConcertEntity;
import org.example.concertticket.model.entity.SeatEntity;
import org.example.concertticket.model.entity.SectorEntity;
import org.example.concertticket.model.entity.VenueZoneEntity;
import org.example.concertticket.repository.ConcertRepository;
import org.example.concertticket.repository.SeatRepository;
import org.example.concertticket.repository.VenueZoneRepository;
import org.example.concertticket.service.api.SeatService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@RequiredArgsConstructor
@Service
public class SeatServiceImpl implements SeatService {
    private final SeatRepository seatRepository;
    private final ConcertRepository concertRepository;
    private final VenueZoneRepository venueZoneRepository;
    private final SeatMapper seatMapper;

    @Override
    @Transactional
    public void generateSeatsForConcerts(UUID concertId) {
        ConcertEntity concertEntity = concertRepository.findById(concertId).orElseThrow(()->
                new EntityNotFoundException("Concert not found"));

        boolean seatsExist = seatRepository.existsByConcertId(concertId);

        if(seatsExist){
            throw new SeatsAlreadyExistException();
        }

        UUID venueId = concertEntity.getVenue().getId();

        List<VenueZoneEntity> venueZoneEntities = venueZoneRepository.getZonesByVenueId(venueId);

        if(venueZoneEntities.isEmpty()){
            throw new EntityNotFoundException("Venue zone not found!");
        }

        List<SeatEntity> seats = venueZoneEntities.stream()
                .flatMap(zone -> zone.getSectors().stream())
                .flatMap(sector -> generateSeatsForSector(concertEntity, sector).stream())
                .collect(Collectors.toList());

        seatRepository.saveAll(seats);
    }

    private List<SeatEntity> generateSeatsForSector(ConcertEntity concertEntity, SectorEntity sectorEntity) {
        if(!sectorEntity.isSeated()){
            return IntStream.rangeClosed(1,sectorEntity.getCapacity())
                    .mapToObj(x -> createSeat(concertEntity, sectorEntity, 0, x))
                    .collect(Collectors.toList());
        }

        return IntStream.rangeClosed(1, sectorEntity.getRowsCount())
                .boxed()
                .flatMap(row -> IntStream.rangeClosed(1, sectorEntity.getSeatPerRow())
                        .mapToObj(seatNum -> createSeat(concertEntity, sectorEntity, row, seatNum)))
                .collect(Collectors.toList());
    }

    private SeatEntity createSeat(ConcertEntity concertEntity, SectorEntity sectorEntity, int row, int seatNum){
        return SeatEntity.builder()
                .rowNumber(row)
                .seatNumber(seatNum)
                .price(sectorEntity.getPrice() != null ? sectorEntity.getPrice() : BigDecimal.ZERO)
                .seatStatus(SeatStatus.AVAILABLE)
                .concertEntity(concertEntity)
                .sectorEntity(sectorEntity)
                .build();
    }

    @Override
    @Transactional
    public SeatUpdateResponse updateSeatPrice(SeatUpdateRequest seatUpdateRequest) {
        ConcertEntity concertEntity = concertRepository.findById(seatUpdateRequest.getConcertId())
                .orElseThrow(() -> new EntityNotFoundException("Concert not found"));

        VenueZoneEntity venueZoneEntity = venueZoneRepository.findById(seatUpdateRequest.getZoneId())
                .orElseThrow(() -> new EntityNotFoundException("Venue zone not found"));

        int updatedCount = seatRepository.updatedPriceByConcertAndZone(seatUpdateRequest.getConcertId(),
                seatUpdateRequest.getZoneId(),seatUpdateRequest.getPrice());

        if(updatedCount == 0){
            throw new EntityNotFoundException("Seat not found");
        }

        return SeatUpdateResponse.builder()
                .concertName(concertEntity.getConcertName())
                .zoneName(venueZoneEntity.getZoneName())
                .price(seatUpdateRequest.getPrice())
                .message(String.format("Successfully updated", updatedCount))
                .build();
    }

    @Override
    @Transactional
    public void blockSeats(List<UUID> seatsIds) {
        for(UUID seatId: seatsIds){
            int updatedCount = seatRepository.updateStatusIfAvailable(seatId, SeatStatus.RESERVED);

            if(updatedCount == 0){
                throw new SeatsAlreadyReservedException();
            }
        }
    }

    @Override
    public Page<SeatResponse> getAvailableSeatsByConcert(UUID concertId, Pageable pageable) {
        return seatRepository.findByConcertEntityIdAndSeatStatus(concertId, SeatStatus.AVAILABLE, pageable)
                .map(seatMapper::toResponse);
    }

    @Override
    public List<SeatResponse> getSeatsByZone(UUID concertId, UUID zoneId) {
        List<SeatEntity> seats = seatRepository.findSeatsByConcertAndZone(concertId, zoneId);
        return seatMapper.toListResponse(seats);
    }

    @Override
    public Page<SeatResponse> getAvailableSeatsByPriceRange(UUID concertId, BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable) {
        return seatRepository.findByConcertEntityIdAndSeatStatusAndPriceBetween(concertId, SeatStatus.AVAILABLE, minPrice,maxPrice, pageable)
                .map(seatMapper::toResponse);
    }

    @Override
    @Transactional
    public void reserveSeat(UUID seatId) {
        int updatedCount = seatRepository.updateStatusIfAvailable(seatId, SeatStatus.RESERVED);

        if(updatedCount == 0){
            throw new SeatsAlreadyReservedException();
        }
    }

    @Override
    @Transactional
    public void releaseSeat(UUID seatId) {
        int count = seatRepository.updateStatusIfReserved(seatId);

        if (count == 0) {
            throw new IllegalStateException("Seat was not reserved and you can not change status");
        }
    }

    @Override
    public void confirmSeatPurchase(List<UUID> seatIds) {
        List<SeatEntity> seats = seatRepository.findAllById(seatIds);
        seats.forEach(seat -> seat.setSeatStatus(SeatStatus.SOLD));
        seatRepository.saveAll(seats);
    }

    @Override
    public SeatDeleteResponse deleteSeat(UUID seatId) {
        SeatEntity seatEntity = seatRepository.findById(seatId)
                .orElseThrow(() -> new EntityNotFoundException("Seat not found"));

        if(seatEntity.getSeatStatus() == SeatStatus.SOLD){
            throw new IllegalStateException("Seat is already sold and you can't delete it");
        }

        seatEntity.setSeatStatus(SeatStatus.DELETED);
        SeatEntity savedEntity = seatRepository.save(seatEntity);

        return seatMapper.toDeleteResponse(savedEntity);
    }
}
