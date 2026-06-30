package com.ams.location_service.service.impl;

import com.ams.location_service.dto.airport.AirportRequest;
import com.ams.location_service.dto.airport.AirportResponse;
import com.ams.location_service.exception.ResourceAlreadyExistsException;
import com.ams.location_service.exception.ResourceNotFoundException;
import com.ams.location_service.mapper.AirportMapper;
import com.ams.location_service.mapper.CityMapper;
import com.ams.location_service.model.Airport;
import com.ams.location_service.model.City;
import com.ams.location_service.repository.AirportRepository;
import com.ams.location_service.repository.CityRepository;
import com.ams.location_service.service.AirportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AirportServiceImpl implements AirportService {

    private final AirportRepository airportRepository;
    private final CityRepository cityRepository;

    @Override
    public AirportResponse createAirport(AirportRequest airportRequest) {

        if (airportRepository.findByIataCode(airportRequest.getIataCode()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Airport with Iata Code already exists");
        }

        City city = cityRepository.findById(airportRequest.getCityId()).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "City id not found")
        );
        Airport airport = AirportMapper.toEntity(airportRequest);
        airport.setCity(city);
        Airport savedAirport = airportRepository.save(airport);
        return AirportMapper.toResponse(savedAirport);
    }

    @Override
    public List<AirportResponse> getAllAirports() {

        List<Airport> airports = airportRepository.findAll();
        return airports.stream().map(AirportMapper::toResponse).toList();
    }

    @Override
    public AirportResponse getAirportById(UUID id) {

        Airport airport = airportRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Airport",  "id", id.toString())
        );
        return AirportMapper.toResponse(airport);
    }

    @Override
    public AirportResponse updateAirport(UUID id, AirportRequest airportRequest) {

        Airport airport = airportRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Airport",  "id", id.toString())
        );

        if (
                airportRequest.getIataCode() != null
                && !airport.getIataCode().equals(airportRequest.getIataCode())
                && airportRepository.findByIataCode(airportRequest.getIataCode()).isPresent()
        ) {
            throw new ResourceAlreadyExistsException("Airport with Iata Code already exists");
        }

        AirportMapper.updateEntity(airportRequest, airport);
        Airport updatedAirport = airportRepository.save(airport);

        return AirportMapper.toResponse(updatedAirport);
    }

    @Override
    public void deleteAirport(UUID id) {
        airportRepository.deleteById(id);
    }

    @Override
    public List<AirportResponse> getAirportsByCityId(UUID cityId) {
        List<Airport> airports = airportRepository.getByCityId(cityId);
        return airports.stream().map(AirportMapper::toResponse).toList();
    }
}
