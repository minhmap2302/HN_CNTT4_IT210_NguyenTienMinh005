package com.example.ss15.controller;

import com.example.ss15.entity.Vehicle;
import com.example.ss15.service.FileStorageService;
import com.example.ss15.service.ServiceCategoryService;
import com.example.ss15.service.VehicleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/vehicles")
@RequiredArgsConstructor
public class VehicleController {
    private final VehicleService vehicleService;
    private final ServiceCategoryService categoryService;
    private final FileStorageService fileStorageService;

    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page, Model model) {
        Pageable pageable = PageRequest.of(page, 5);
        model.addAttribute("vehiclePage", vehicleService.findAll(pageable));
        return "vehicle/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("vehicle", new Vehicle());
        model.addAttribute("categories", categoryService.findAll());
        return "vehicle/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("vehicle") Vehicle vehicle,
                       BindingResult result,
                       @RequestParam("imageFile") MultipartFile imageFile,
                       Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.findAll());
            return "vehicle/form";
        }
        String fileName = fileStorageService.store(imageFile);
        if (fileName != null) vehicle.setVehicleImage(fileName);
        vehicleService.save(vehicle);
        return "redirect:/vehicles";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("vehicle", vehicleService.findById(id));
        model.addAttribute("categories", categoryService.findAll());
        return "vehicle/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        vehicleService.delete(id);
        return "redirect:/vehicles";
    }
}
