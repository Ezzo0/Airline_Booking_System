package com.ams.location_service.repository;

import com.ams.location_service.model.City;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.UUID;

public interface CityRepository extends JpaRepository<City, UUID> {

    boolean existsByCityCode(String cityCode);
    boolean existsByCityCodeAndIdNot(String cityCode,UUID id);

    Page<City> findByCountryCodeIgnoreCase(String countryCode, Pageable pageable);
    @Query("""
            SELECT c FROM City c
            WHERE LOWER(c.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(c.cityCode) LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(c.countryCode) LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(c.countryName) LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(c.regionCode) LIKE LOWER(CONCAT('%', :keyword, '%'))
    """)
    Page<City> searchByKeyword(@Param("keyword")String keyword, Pageable pageable);
}
