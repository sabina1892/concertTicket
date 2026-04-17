package org.example.concertticket.controller;

import lombok.RequiredArgsConstructor;
import org.example.concertticket.dto.request.ConcertRequest;
import org.example.concertticket.dto.response.ConcertDeleteResponse;
import org.example.concertticket.dto.response.ConcertDetailsResponse;
import org.example.concertticket.dto.response.ConcertFilterResponse;
import org.example.concertticket.dto.response.ConcertResponse;
import org.example.concertticket.dto.response.ConcertUpdateResponse;
import org.example.concertticket.dto.response.FavoriteResponse;
import org.example.concertticket.service.api.ConcertService;
import org.example.concertticket.swagger.ConcertSwagger;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/concert")
@RequiredArgsConstructor
public class ConcertController implements ConcertSwagger {
    private final ConcertService concertService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Override
    public ConcertResponse createConcert(@RequestBody ConcertRequest concertRequest) {
        return concertService.createConcert(concertRequest);
    }

    @PutMapping("/{concertId}")
    @PreAuthorize("hasRole('ADMIN')")
    @Override
    public ConcertUpdateResponse updateConcert(@PathVariable UUID concertId,
                                               @RequestBody ConcertRequest concertRequest) {
        return concertService.updateConcert(concertId, concertRequest);
    }

    @GetMapping("/{concertId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @Override
    public ConcertDetailsResponse getConcert(@PathVariable UUID concertId) {
        return concertService.getConcert(concertId);
    }

    @GetMapping("/venue/{venueId}")
    @Override
    public Page<ConcertResponse> getConcertsByVenue(@PathVariable UUID venueId,
                                                    Pageable pageable) {
        return concertService.getConcertsByVenue(venueId, pageable);
    }

    @GetMapping("/active")
    @Override
    public Page<ConcertResponse> getAllActiveConcerts(Pageable pageable) {
        return concertService.getAllActiveConcerts(pageable);
    }

    @GetMapping("/filter")
    @Override
    public Page<ConcertFilterResponse> filterConcert(@RequestParam(required = false) String searchText,
                                                     Pageable pageable) {
        return concertService.filterConcert(searchText, pageable);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Override
    public ConcertDeleteResponse deleteConcert(@PathVariable UUID id) {
        return concertService.deleteConcert(id);
    }

    @PostMapping("/{concertId}/favorite")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @Override
    public FavoriteResponse favoriteByUser(@PathVariable UUID concertId) {
        return concertService.favoriteByUser(concertId);
    }
}
