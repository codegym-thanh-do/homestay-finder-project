package com.example.homestay.service.impl;

import com.example.homestay.model.City;
import com.example.homestay.model.Homestay;
import com.example.homestay.repository.CityRepository;
import com.example.homestay.repository.HomestayRepository;
import com.example.homestay.service.HomestayService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.math.BigDecimal;
import com.example.homestay.repository.HomestaySpecifications;

@Service
public class HomestayServiceImpl implements HomestayService {

    private final HomestayRepository homestayRepository;
    private final CityRepository cityRepository;

    public HomestayServiceImpl(HomestayRepository homestayRepository, CityRepository cityRepository) {
        this.homestayRepository = homestayRepository;
        this.cityRepository = cityRepository;
    }

    @Override
    public Page<Homestay> findAll(Pageable pageable) {
        return homestayRepository.findAll(pageable);
    }

    @Override
    public Page<Homestay> findByCity(Integer cityId, Pageable pageable) {
        return homestayRepository.findByCityId(cityId, pageable);
    }

    @Override
    public Homestay findById(Long id) {
        return homestayRepository.findById(id).orElse(null);
    }

    @Override
    public List<City> findAllCities() {
        return cityRepository.findAll();
    }

    @Override
    public Page<Homestay> filter(Integer cityId, String name, Integer bedrooms, Integer bathrooms, BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable) {
        return homestayRepository.findAll(HomestaySpecifications.filterBy(cityId, name, bedrooms, bathrooms, minPrice, maxPrice), pageable);
    }

    @Override
    public Homestay create(Homestay homestay) {
        // Ensure city relationship is set so city_id is written
        if (homestay.getCity() == null && homestay.getCityId() != null) {
            City c = cityRepository.findById(homestay.getCityId()).orElse(null);
            homestay.setCity(c);
        }
        return homestayRepository.save(homestay);
    }

    @Override
    public Homestay update(Homestay homestay) {
        // Expect homestay.id to be set; simply save will perform merge
        if (homestay.getCity() == null && homestay.getCityId() != null) {
            City c = cityRepository.findById(homestay.getCityId()).orElse(null);
            homestay.setCity(c);
        }
        return homestayRepository.save(homestay);
    }

    @Override
    public void deleteById(Long id) {
        homestayRepository.deleteById(id);
    }

    @Override
    public City findCityById(Integer id) {
        return cityRepository.findById(id).orElse(null);
    }
}
