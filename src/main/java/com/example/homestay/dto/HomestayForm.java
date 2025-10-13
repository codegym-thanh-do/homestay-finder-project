package com.example.homestay.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;


public class HomestayForm {

    private Long id;

    @NotBlank(message = "Tên không được để trống")
    private String name;

    @NotNull(message = "Vui lòng chọn thành phố")
    private Integer cityId;

    @NotNull(message = "Số phòng ngủ là bắt buộc")
    @Min(value = 1, message = "Số phòng ngủ phải là số dương")
    private Integer bedrooms;

    @NotNull(message = "Số phòng vệ sinh là bắt buộc")
    @Min(value = 1, message = "Số phòng vệ sinh phải là số dương")
    private Integer bathrooms;

    private String description;

    @NotNull(message = "Giá là bắt buộc")
    @Positive(message = "Giá phải là số dương")
    private java.math.BigDecimal price;

    public String getName() {
        return name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getCityId() {
        return cityId;
    }

    public void setCityId(Integer cityId) {
        this.cityId = cityId;
    }

    public Integer getBedrooms() {
        return bedrooms;
    }

    public void setBedrooms(Integer bedrooms) {
        this.bedrooms = bedrooms;
    }

    public Integer getBathrooms() {
        return bathrooms;
    }

    public void setBathrooms(Integer bathrooms) {
        this.bathrooms = bathrooms;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public java.math.BigDecimal getPrice() {
        return price;
    }

    public void setPrice(java.math.BigDecimal price) {
        this.price = price;
    }
}
