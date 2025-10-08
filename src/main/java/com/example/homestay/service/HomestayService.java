package com.example.homestay.service;

import com.example.homestay.model.Homestay;

import java.util.List;

public interface HomestayService {
    List<Homestay> findAll();
    List<Homestay> findByCity(Integer cityId);
}
