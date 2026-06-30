package com.ams.location_service.service;

import com.ams.location_service.dto.city.CityRequest;
import com.ams.location_service.dto.city.CityResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface CityService {

    CityResponse createCity(CityRequest request);
    CityResponse getCityById(UUID id);
    CityResponse updateCity(UUID id, CityRequest request);
    void deleteCityById(UUID id);
    Page<CityResponse> getAllCities(Pageable pageable);

    Page<CityResponse> searchCities(String keyword, Pageable pageable);
    Page<CityResponse> getCitiesByCountryCode(String countryCode, Pageable pageable);

    boolean cityExists(String cityCode);
}
