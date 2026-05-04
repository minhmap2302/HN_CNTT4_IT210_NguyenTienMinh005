package com.example.ss15.controller;

import com.example.ss15.entity.ServiceCategory;
import com.example.ss15.service.ServiceCategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categories")
@RequiredArgsConstructor
public class ServiceCategoryController {
    private final ServiceCategoryService service;

    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page, Model model) {
        Pageable pageable = PageRequest.of(page, 5);
        model.addAttribute("categoryPage", service.findAll(pageable));
        return "service-category/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("category", new ServiceCategory());
        return "service-category/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("category") ServiceCategory category, BindingResult result) {
        if (result.hasErrors()) return "service-category/form";
        service.save(category);
        return "redirect:/categories";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("category", service.findById(id));
        return "service-category/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/categories";
    }
}
