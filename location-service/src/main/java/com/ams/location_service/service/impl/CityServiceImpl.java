package com.ams.location_service.service.impl;

import com.ams.location_service.dto.city.CityRequest;
import com.ams.location_service.dto.city.CityResponse;
import com.ams.location_service.exception.ResourceAlreadyExistsException;
import com.ams.location_service.exception.ResourceNotFoundException;
import com.ams.location_service.mapper.CityMapper;
import com.ams.location_service.model.City;
import com.ams.location_service.repository.CityRepository;
import com.ams.location_service.service.CityService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
public class CityServiceImpl implements CityService {

    private final CityRepository cityRepository;

    @Override
    public CityResponse createCity(CityRequest request) {
        if (cityRepository.existsByCityCode(request.getCityCode())) {
            throw new ResourceAlreadyExistsException("City with given code already exists");
        }

        City city = CityMapper.toEntity(request);
        city = cityRepository.save(city);
        return CityMapper.toResponse(city);
    }

    @Override
    public CityResponse getCityById(UUID id) {
        City city = cityRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("City", "Id", id.toString()));
        return CityMapper.toResponse(city);
    }

    @Override
    public CityResponse updateCity(UUID id, CityRequest request) {
        City city = cityRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("City", "Id", id.toString()));

        if (cityRepository.existsByCityCodeAndIdNot(request.getCityCode(), city.getId())) {
            throw new ResourceAlreadyExistsException("City with given code already exists");
        }

        City updatedCity = cityRepository.save(CityMapper.updateEntity(city, request));
        return CityMapper.toResponse(updatedCity);
    }

    @Override
    public void deleteCityById(UUID id) {
        City city = cityRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("City", "Id", id.toString()));
        cityRepository.delete(city);
    }

    @Override
    public Page<CityResponse> getAllCities(Pageable pageable) {
        return cityRepository.findAll(pageable).map(CityMapper::toResponse);
    }

    @Override
    public Page<CityResponse> searchCities(String keyword, Pageable pageable) {
        return cityRepository.searchByKeyword(keyword, pageable).map(CityMapper::toResponse);
    }

    @Override
    public Page<CityResponse> getCitiesByCountryCode(String countryCode, Pageable pageable) {
        return cityRepository.findByCountryCodeIgnoreCase(countryCode, pageable).map(CityMapper::toResponse);
    }

    @Override
    public boolean cityExists(String cityCode) {
        return cityRepository.existsByCityCode(cityCode);
    }
}
