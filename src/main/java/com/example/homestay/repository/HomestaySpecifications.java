package com.example.homestay.repository;

import com.example.homestay.model.Homestay;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;

public final class HomestaySpecifications {

    private HomestaySpecifications() {}

    public static Specification<Homestay> filterBy(
            Integer cityId,
            String name,
            Integer bedrooms,
            Integer bathrooms,
            BigDecimal minPrice,
            BigDecimal maxPrice) {

        return (root, query, cb) -> {
            Predicate p = cb.conjunction();

            if (cityId != null) {
                p = cb.and(p, cb.equal(root.get("cityId"), cityId));
            }

            if (name != null && !name.isBlank()) {
                p = cb.and(p, cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
            }

            if (bedrooms != null) {
                p = cb.and(p, cb.equal(root.get("bedrooms"), bedrooms));
            }

            if (bathrooms != null) {
                p = cb.and(p, cb.equal(root.get("bathrooms"), bathrooms));
            }

            if (minPrice != null) {
                p = cb.and(p, cb.ge(root.get("price"), minPrice));
            }

            if (maxPrice != null) {
                p = cb.and(p, cb.le(root.get("price"), maxPrice));
            }

            return p;
        };
    }
}
