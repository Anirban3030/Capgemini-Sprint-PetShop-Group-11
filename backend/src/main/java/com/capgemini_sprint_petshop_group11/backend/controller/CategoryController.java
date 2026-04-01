package com.capgemini_sprint_petshop_group11.backend.controller;

import com.capgemini_sprint_petshop_group11.backend.dto.PetCategoryDTO;
import com.capgemini_sprint_petshop_group11.backend.service.PetCategoryService;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/categories")
@CrossOrigin("*")
@RequiredArgsConstructor
@Validated
public class CategoryController {

    private final PetCategoryService service;

    @GetMapping
    public ResponseEntity<List<PetCategoryDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PetCategoryDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<PetCategoryDTO> create(@Valid @RequestBody PetCategoryDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PetCategoryDTO> update(@PathVariable Long id, @Valid @RequestBody PetCategoryDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<PetCategoryDTO> patch(@PathVariable Long id, @RequestBody Map<String, Object> fields) {
        return ResponseEntity.ok(service.patch(id, fields));
    }
}
