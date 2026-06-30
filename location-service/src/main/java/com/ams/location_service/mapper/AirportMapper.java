package com.ams.location_service.mapper;

import com.ams.location_service.dto.airport.AirportRequest;
import com.ams.location_service.dto.airport.AirportResponse;
import com.ams.location_service.model.Airport;

public class AirportMapper {

    public static Airport toEntity(AirportRequest airportRequest) {
        if (airportRequest == null) return null;
        return Airport.builder()
                .iataCode(airportRequest.getIataCode())
                .name(airportRequest.getName())
//                .timeZone(airportRequest.getTimeZone())
                .address(airportRequest.getAddress())
                .geoCode(airportRequest.getGeoCode())
                .build();
    }
    public static AirportResponse toResponse(Airport airport) {
        if (airport == null) return null;
        return AirportResponse.builder()
                .id(airport.getId())
                .iataCode(airport.getIataCode())
                .name(airport.getName())
                .detailedName(airport.getDetailedName())
//                .timeZone(airport.getTimeZone())
                .address(airport.getAddress())
                .city(CityMapper.toResponse(airport.getCity()))
                .geoCode(airport.getGeoCode())
                .build();
    }

    public static void updateEntity(AirportRequest airportRequest, Airport airport) {
        if (airportRequest == null || airport == null) return;

        if (airportRequest.getIataCode() != null) {
            airport.setIataCode(airportRequest.getIataCode());
        }

        if (airportRequest.getName() != null) {
            airport.setName(airportRequest.getName());
        }

        if (airportRequest.getAddress() != null) {
            airport.setAddress(airportRequest.getAddress());
        }

        if (airportRequest.getGeoCode() != null) {
            airport.setGeoCode(airportRequest.getGeoCode());
        }
    }
}
