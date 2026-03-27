package com.capgemini_sprint_petshop_group11.backend.controller;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.capgemini_sprint_petshop_group11.backend.dto.PetCategoryDTO;
import com.capgemini_sprint_petshop_group11.backend.service.PetCategoryService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/categories")
@CrossOrigin("*")
@RequiredArgsConstructor
public class PetCategoryController {

    private final PetCategoryService service;

    @GetMapping
    public List<PetCategoryDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public PetCategoryDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public PetCategoryDTO create(@RequestBody PetCategoryDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public PetCategoryDTO update(@PathVariable Long id, @RequestBody PetCategoryDTO dto) {
        return service.update(id, dto);
    }

    @PatchMapping("/{id}")
    public PetCategoryDTO patch(@PathVariable Long id, @RequestBody Map<String, Object> fields) {
        return service.patch(id, fields);
    }

    @GetMapping("/page")
    public Page<PetCategoryDTO> getPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "categoryId") String sortField,
            @RequestParam(defaultValue = "asc") String sortDir) {
        return service.getPaginated(page, size, sortField, sortDir);
    }
}
