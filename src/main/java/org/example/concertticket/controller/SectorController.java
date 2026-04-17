package org.example.concertticket.controller;

import lombok.RequiredArgsConstructor;
import org.example.concertticket.dto.request.SectorRequest;
import org.example.concertticket.dto.response.SectorDeleteResponse;
import org.example.concertticket.dto.response.SectorResponse;
import org.example.concertticket.dto.response.SectorUpdateResponse;
import org.example.concertticket.service.api.SectorService;
import org.example.concertticket.swagger.SectorSwagger;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/sector")
@RequiredArgsConstructor
public class SectorController implements SectorSwagger {
    private final SectorService sectorService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    @Override
    public SectorResponse createSector(@RequestBody SectorRequest sectorRequest) {
        return sectorService.createSector(sectorRequest);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    @Override
    public SectorUpdateResponse updateSector(@PathVariable UUID id,
                                             @RequestBody SectorRequest sectorRequest) {
        return sectorService.updateSector(id, sectorRequest);
    }

    @GetMapping("/{id}")
    @Override
    public SectorResponse getSector(@PathVariable UUID id) {
        return sectorService.getSector(id);
    }

    @GetMapping("/all/{zoneId}")
    @Override
    public List<SectorResponse> getSectorsByZoneId(@PathVariable UUID zoneId) {
        return sectorService.getSectorByZoneId(zoneId);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    @Override
    public SectorDeleteResponse deleteSector(@PathVariable UUID id) {
        return sectorService.deleteSector(id);
    }
}
