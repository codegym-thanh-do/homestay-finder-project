package com.example.homestay.repository;

import com.example.homestay.model.Homestay;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HomestayRepository extends JpaRepository<Homestay, Long>, JpaSpecificationExecutor<Homestay> {
    List<Homestay> findByCityId(Integer cityId);

    Page<Homestay> findByCityId(Integer cityId, Pageable pageable);
}
