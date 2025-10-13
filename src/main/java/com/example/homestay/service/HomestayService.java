package com.example.homestay.service;

import com.example.homestay.model.Homestay;
import com.example.homestay.model.City;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface HomestayService {
    Page<Homestay> findAll(Pageable pageable);
    Page<Homestay> findByCity(Integer cityId, Pageable pageable);
    Homestay findById(Long id);
    List<City> findAllCities();

    // New: filter with multiple params
    Page<Homestay> filter(Integer cityId,
                          String name,
                          Integer bedrooms,
                          Integer bathrooms,
                          java.math.BigDecimal minPrice,
                          java.math.BigDecimal maxPrice,
                          Pageable pageable);

    Homestay create(Homestay homestay);

    // Find a city by id (helper for create flow)
    com.example.homestay.model.City findCityById(Integer id);

    Homestay update(Homestay homestay);

    void deleteById(Long id);
}
