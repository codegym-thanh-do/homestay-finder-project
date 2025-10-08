package com.example.homestay.controller;

import com.example.homestay.service.HomestayService;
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
    public String listHomestays(@RequestParam(name = "cityId", required = false) Integer cityId,
                                Model model) {
        if (cityId == null) {
            model.addAttribute("homestays", homestayService.findAll());
        } else {
            model.addAttribute("homestays", homestayService.findByCity(cityId));
        }
        return "homestay-list";
    }

    @GetMapping("/homestays/{id}")
    public String homestayDetail(@PathVariable Long id, Model model) {
        // Simple placeholder: find by id and show minimal details
        homestayService.findAll().stream()
                .filter(h -> h.getId().equals(id))
                .findFirst()
                .ifPresent(h -> model.addAttribute("homestay", h));
        return "homestay-detail";
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("homestays", homestayService.findAll());
        return "homestay-list";
    }
}
