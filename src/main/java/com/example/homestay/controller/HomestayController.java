package com.example.homestay.controller;

import com.example.homestay.model.Homestay;
import com.example.homestay.service.HomestayService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomestayController {

    private final HomestayService homestayService;

    public HomestayController(HomestayService homestayService) {
        this.homestayService = homestayService;
    }

    @GetMapping("/homestays")
    public String listHomestays(
            @RequestParam(name = "cityId", required = false) Integer cityId,
        @RequestParam(name = "name", required = false) String name,
        @RequestParam(name = "bedrooms", required = false) Integer bedrooms,
        @RequestParam(name = "bathrooms", required = false) Integer bathrooms,
        @RequestParam(name = "minPrice", required = false) java.math.BigDecimal minPrice,
        @RequestParam(name = "maxPrice", required = false) java.math.BigDecimal maxPrice,
            @RequestParam(name = "page", required = false, defaultValue = "0") int page,
            @RequestParam(name = "size", required = false, defaultValue = "10") int size,
            Model model) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Homestay> homestayPage;
        homestayPage = homestayService.filter(cityId, name, bedrooms, bathrooms, minPrice, maxPrice, pageable);

        model.addAttribute("selectedCity", cityId);
        model.addAttribute("filterName", name);
        model.addAttribute("filterBedrooms", bedrooms);
        model.addAttribute("filterBathrooms", bathrooms);
        model.addAttribute("filterMinPrice", minPrice);
        model.addAttribute("filterMaxPrice", maxPrice);

        model.addAttribute("homestayPage", homestayPage);
        model.addAttribute("homestays", homestayPage.getContent());
        model.addAttribute("page", page);
        model.addAttribute("size", size);
        model.addAttribute("cities", homestayService.findAllCities());

        return "homestay-list";
    }

    @GetMapping("/homestays/{id}")
    public String homestayDetail(@PathVariable Long id, Model model) {
        Homestay h = homestayService.findById(id);
        model.addAttribute("homestay", h);
        return "homestay-detail";
    }

    @GetMapping("/")
    public String home(Model model,
                       @RequestParam(name = "page", required = false, defaultValue = "0") int page,
                       @RequestParam(name = "size", required = false, defaultValue = "10") int size) {
        // Redirect to /homestays so filtering is handled consistently by the list endpoint
        return "redirect:/homestays";
    }
}
