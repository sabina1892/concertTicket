package org.example.concertticket.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.concertticket.dto.request.ConcertRequest;
import org.example.concertticket.dto.response.ConcertDeleteResponse;
import org.example.concertticket.dto.response.ConcertDetailsResponse;
import org.example.concertticket.dto.response.ConcertFilterResponse;
import org.example.concertticket.dto.response.ConcertResponse;
import org.example.concertticket.dto.response.ConcertUpdateResponse;
import org.example.concertticket.dto.response.FavoriteResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.UUID;

@Tag(name = "Concert", description = "Endpoints for searching and managing")
public interface ConcertSwagger {

    @Operation(summary = "Create new concert", description = "Adds the new concert information")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Concert was created successfully"),
            @ApiResponse(responseCode = "400", description = "Inputs are wrong")
    })
    @PostMapping
    ConcertResponse createConcert(@RequestBody ConcertRequest concertRequest);

    @Operation(summary = "Update concert information", description = "It can update the current concert's information due de ID")
    @PutMapping("/{concertId}")
    ConcertUpdateResponse updateConcert(
            @Parameter(description = "UUID") @PathVariable UUID concertId,
            @RequestBody ConcertRequest concertRequest);

    @Operation(summary = "It returns concert information", description = "It returns all information due ID")
    @GetMapping("/{concertId}")
    ConcertDetailsResponse getConcert(@PathVariable UUID concertId);

    @Operation(summary = "Getting concert via venue", description = "It returns venues due ID")
    @GetMapping("/venue/{venueId}")
    Page<ConcertResponse> getConcertsByVenue(@PathVariable UUID venueId, Pageable pageable);

    @Operation(summary = "List all active concerts", description = "Returns concerts with an active status in the system")
    @GetMapping("/active")
    Page<ConcertResponse> getAllActiveConcerts(Pageable pageable);

    @Operation(summary = "Filter concerts", description = "Finds concerts via text-based search (name, artist, etc.)")
    @GetMapping("/filter")
    Page<ConcertFilterResponse> filterConcert(
            @Parameter(description = "Search text") @RequestParam String searchText,
            Pageable pageable);

    @Operation(summary = "Delete concert", description = "Permanently removes a concert from the system (or performs a soft-delete)")
    @DeleteMapping("/{id}")
    ConcertDeleteResponse deleteConcert(@PathVariable UUID id);

    @Operation(summary = "Add to favorites", description = "Adds a concert to the user's favorite list")
    @PostMapping("/{concertId}/favorite")
    FavoriteResponse favoriteByUser(@PathVariable UUID concertId);
}
