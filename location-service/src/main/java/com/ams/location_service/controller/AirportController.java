package com.ams.location_service.controller;

import com.ams.location_service.dto.airport.AirportRequest;
import com.ams.location_service.dto.airport.AirportResponse;
import com.ams.location_service.service.AirportService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/airports")
public class AirportController {

    private final AirportService airportService;

    @PostMapping
    public ResponseEntity<AirportResponse> create(
            @Valid @RequestBody AirportRequest airportRequest
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(airportService.createAirport(airportRequest));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AirportResponse> getAirportById(
            @PathVariable UUID id
    ) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(airportService.getAirportById(id));
    }

    @GetMapping
    public ResponseEntity<List<AirportResponse>> getAllAirports() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(airportService.getAllAirports());
    }

    @GetMapping("/city/{cityId}")
    public ResponseEntity<List<AirportResponse>> getAirportByCityId(
            @PathVariable UUID cityId
    ) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(airportService.getAirportsByCityId(cityId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AirportResponse> updateAirport(
            @PathVariable UUID id,
            @Valid @RequestBody AirportRequest airportRequest
    ) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(airportService.updateAirport(id, airportRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<AirportResponse> deleteAirport(
            @PathVariable UUID id
    ) {
        airportService.deleteAirport(id);
        return ResponseEntity.noContent().build();
    }
}
