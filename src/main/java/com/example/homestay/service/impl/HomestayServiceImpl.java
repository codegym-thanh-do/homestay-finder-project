package com.example.homestay.service.impl;

import com.example.homestay.model.Homestay;
import com.example.homestay.repository.HomestayRepository;
import com.example.homestay.service.HomestayService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HomestayServiceImpl implements HomestayService {

    private final HomestayRepository homestayRepository;

    public HomestayServiceImpl(HomestayRepository homestayRepository) {
        this.homestayRepository = homestayRepository;
    }

    @Override
    public List<Homestay> findAll() {
        return homestayRepository.findAll();
    }

    @Override
    public List<Homestay> findByCity(Integer cityId) {
        return homestayRepository.findByCityId(cityId);
    }
}
