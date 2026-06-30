package com.ams.location_service.service;

import com.ams.location_service.dto.airport.AirportRequest;
import com.ams.location_service.dto.airport.AirportResponse;

import java.util.List;
import java.util.UUID;

public interface AirportService {

    AirportResponse createAirport(AirportRequest airportRequest);
    List<AirportResponse> getAllAirports();
    AirportResponse getAirportById(UUID id);
    AirportResponse updateAirport(UUID id, AirportRequest airportRequest);
    void deleteAirport(UUID id);
    List<AirportResponse> getAirportsByCityId(UUID cityId);
}
