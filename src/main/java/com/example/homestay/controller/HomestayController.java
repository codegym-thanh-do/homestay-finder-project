package com.example.homestay.controller;

import com.example.homestay.model.Homestay;
import com.example.homestay.service.HomestayService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.example.homestay.dto.HomestayForm;
import com.example.homestay.model.City;
import java.time.LocalDateTime;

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
        if (h == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Homestay not found");
        }
        model.addAttribute("homestay", h);
        return "homestay-detail";
    }

    @GetMapping("/homestays/new")
    public String newHomestayForm(Model model) {
        if (!model.containsAttribute("homestayForm")) {
            model.addAttribute("homestayForm", new HomestayForm());
        }
        model.addAttribute("cities", homestayService.findAllCities());
        return "homestay-new";
    }

    @GetMapping("/homestays/{id}/edit")
    public String editHomestayForm(@PathVariable Long id, Model model) {
        Homestay h = homestayService.findById(id);
        if (h == null) {
            return "redirect:/homestays";
        }
        HomestayForm form = new HomestayForm();
        form.setId(h.getId());
        form.setName(h.getName());
        form.setCityId(h.getCityId());
        form.setBedrooms(h.getBedrooms());
        form.setBathrooms(h.getBathrooms());
        form.setDescription(h.getDescription());
        form.setPrice(h.getPrice());
        model.addAttribute("homestayForm", form);
        model.addAttribute("cities", homestayService.findAllCities());
        return "homestay-edit";
    }

    @PostMapping("/homestays")
    public String createHomestay(@org.springframework.web.bind.annotation.ModelAttribute("homestayForm") @jakarta.validation.Valid HomestayForm form,
                                 BindingResult bindingResult,
                                 RedirectAttributes redirectAttributes,
                                 Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("cities", homestayService.findAllCities());
            return "homestay-new";
        }

        Homestay h = new Homestay();
        h.setName(form.getName());
        // set the city relationship so the FK (city_id) is populated
        if (form.getCityId() != null) {
            City c = homestayService.findCityById(form.getCityId());
            h.setCity(c);
        }
        h.setBedrooms(form.getBedrooms());
        h.setBathrooms(form.getBathrooms());
        // set price
        if (form.getPrice() != null) {
            h.setPrice(form.getPrice());
        }
        h.setDescription(form.getDescription());
        h.setCreatedAt(LocalDateTime.now());
        h.setUpdatedAt(LocalDateTime.now());

        Homestay saved = homestayService.create(h);
        redirectAttributes.addFlashAttribute("successMessage", "Tạo homestay thành công");
        return "redirect:/homestays";
    }

    @PostMapping("/homestays/{id}")
    public String updateHomestay(@PathVariable Long id,
                                 @org.springframework.web.bind.annotation.ModelAttribute("homestayForm") @jakarta.validation.Valid HomestayForm form,
                                 BindingResult bindingResult,
                                 RedirectAttributes redirectAttributes,
                                 Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("cities", homestayService.findAllCities());
            return "homestay-edit";
        }
        Homestay h = homestayService.findById(id);
        if (h == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Homestay không tồn tại");
            return "redirect:/homestays";
        }

        h.setName(form.getName());
        if (form.getCityId() != null) {
            City c = homestayService.findCityById(form.getCityId());
            h.setCity(c);
        }
        h.setBedrooms(form.getBedrooms());
        h.setBathrooms(form.getBathrooms());
        h.setPrice(form.getPrice());
        h.setDescription(form.getDescription());
        h.setUpdatedAt(java.time.LocalDateTime.now());

        homestayService.update(h);
        redirectAttributes.addFlashAttribute("successMessage", "Cập nhật homestay thành công");
        return "redirect:/homestays";
    }

    @PostMapping("/homestays/{id}/delete")
    public String deleteHomestay(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Homestay h = homestayService.findById(id);
        if (h == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Homestay không tồn tại");
            return "redirect:/homestays";
        }
        homestayService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Xóa homestay thành công");
        return "redirect:/homestays";
    }

    @GetMapping("/")
    public String home(Model model,
                       @RequestParam(name = "page", required = false, defaultValue = "0") int page,
                       @RequestParam(name = "size", required = false, defaultValue = "10") int size) {
        // Redirect to /homestays so filtering is handled consistently by the list endpoint
        return "redirect:/homestays";
    }
}
