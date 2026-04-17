package org.example.concertticket.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.concertticket.dto.request.SectorRequest;
import org.example.concertticket.dto.response.SectorDeleteResponse;
import org.example.concertticket.dto.response.SectorResponse;
import org.example.concertticket.dto.response.SectorUpdateResponse;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.UUID;

@Tag(name = "Sector Management", description = "Operations related to sectors within venue zones")
public interface SectorSwagger {

    @Operation(
            summary = "Create a new sector",
            description = "Allows an admin to create a new sector for a specific zone."
    )
    @PostMapping
    SectorResponse createSector(@RequestBody SectorRequest sectorRequest);

    @Operation(
            summary = "Update sector",
            description = "Updates the details of an existing sector using its UUID."
    )
    @PutMapping("/{id}")
    SectorUpdateResponse updateSector(@PathVariable UUID id,
                                      @RequestBody SectorRequest sectorRequest);

    @Operation(
            summary = "Get sector details",
            description = "Retrieves detailed information about a specific sector by its UUID."
    )
    @GetMapping("/{id}")
    SectorResponse getSector(@PathVariable UUID id);

    @Operation(
            summary = "Get sectors by Zone ID",
            description = "Returns a list of all sectors belonging to a specific venue zone."
    )
    @GetMapping("/all/{zoneId}")
    List<SectorResponse> getSectorsByZoneId(@PathVariable UUID zoneId);

    @Operation(
            summary = "Delete sector",
            description = "Permanently removes a sector from the system using its UUID."
    )
    @DeleteMapping("/{id}")
    SectorDeleteResponse deleteSector(@PathVariable UUID id);
}
