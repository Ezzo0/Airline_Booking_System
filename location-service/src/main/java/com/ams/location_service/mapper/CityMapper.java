package com.ams.location_service.mapper;

import com.ams.location_service.dto.city.CityRequest;
import com.ams.location_service.dto.city.CityResponse;
import com.ams.location_service.model.City;

public class CityMapper {

    public static City toEntity(CityRequest cityRequest) {
        if (cityRequest == null) return null;
        return City.builder()
                .name(cityRequest.getName())
                .cityCode(cityRequest.getCityCode())
                .countryCode(cityRequest.getCountryCode())
                .countryName(cityRequest.getCountryName())
                .regionCode(cityRequest.getRegionCode())
                .timeZoneId(cityRequest.getTimeZoneOffset())
                .build();
    }

    public static CityResponse toResponse(City city) {
        if (city == null) return null;
        return CityResponse.builder()
                .id(city.getId())
                .name(city.getName())
                .cityCode(city.getCityCode())
                .countryCode(city.getCountryCode())
                .countryName(city.getCountryName())
                .regionCode(city.getRegionCode())
                .timeZoneOffset(city.getTimeZoneId())
                .build();
    }

    public static City updateEntity(City city, CityRequest cityRequest) {
        if (cityRequest.getName() != null) {
            city.setName(cityRequest.getName().trim());
        }
        if (cityRequest.getCityCode() != null) {
            city.setCityCode(cityRequest.getCityCode().toUpperCase().trim());
        }
        if (cityRequest.getCountryCode() != null) {
            city.setCountryCode(cityRequest.getCountryCode().toUpperCase().trim());
        }
        if (cityRequest.getCountryName() != null) {
            city.setCountryName(city.getCountryName().trim());
        }
        if (cityRequest.getRegionCode() != null) {
            city.setRegionCode(city.getRegionCode().toUpperCase().trim());
        }
        if (cityRequest.getTimeZoneOffset() != null) {
            city.setTimeZoneId(city.getTimeZoneId());
        }
        return city;
    }
}
