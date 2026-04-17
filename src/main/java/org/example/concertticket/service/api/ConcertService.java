package org.example.concertticket.service.api;

import org.example.concertticket.dto.request.ConcertRequest;
import org.example.concertticket.dto.response.ConcertDeleteResponse;
import org.example.concertticket.dto.response.ConcertDetailsResponse;
import org.example.concertticket.dto.response.ConcertFilterResponse;
import org.example.concertticket.dto.response.ConcertResponse;
import org.example.concertticket.dto.response.ConcertUpdateResponse;
import org.example.concertticket.dto.response.FavoriteResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface ConcertService {
    ConcertResponse createConcert(ConcertRequest concertRequest);
    ConcertUpdateResponse updateConcert(UUID concertId, ConcertRequest concertRequest);
    ConcertDetailsResponse getConcert(UUID concertId);
    Page<ConcertResponse> getConcertsByVenue(UUID venueId, Pageable pageable);
    Page<ConcertResponse> getAllActiveConcerts(Pageable pageable);
    Page<ConcertFilterResponse> filterConcert(String searchText, Pageable pageable);
    ConcertDeleteResponse deleteConcert(UUID id);
    FavoriteResponse favoriteByUser(UUID concertId);
}
