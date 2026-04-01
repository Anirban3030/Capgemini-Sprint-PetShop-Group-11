package com.capgemini_sprint_petshop_group11.backend.controller;

import com.capgemini_sprint_petshop_group11.backend.dto.PetFoodDTO;
import com.capgemini_sprint_petshop_group11.backend.service.PetFoodService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/pet-food")
@CrossOrigin("*")
@RequiredArgsConstructor
@Validated
public class PetFoodController {

    private final PetFoodService service;

    @GetMapping
    public ResponseEntity<List<PetFoodDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PetFoodDTO> getById(@PathVariable @Min(1) Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<PetFoodDTO> create(@Valid @RequestBody PetFoodDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PetFoodDTO> update(@PathVariable @Min(1) Long id, @Valid @RequestBody PetFoodDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<PetFoodDTO> patch(@PathVariable @Min(1) Long id, @RequestBody Map<String, Object> fields) {
        return ResponseEntity.ok(service.patch(id, fields));
    }

    @GetMapping("/search/name")
    public ResponseEntity<List<PetFoodDTO>> getByName(@RequestParam @NotBlank String name) {
        return ResponseEntity.ok(service.getByName(name));
    }

    @GetMapping("/search/brand")
    public ResponseEntity<List<PetFoodDTO>> getByBrand(@RequestParam @NotBlank String brand) {
        return ResponseEntity.ok(service.getByBrand(brand));
    }

    @GetMapping("/search/type")
    public ResponseEntity<List<PetFoodDTO>> getByType(@RequestParam @NotBlank String type) {
        return ResponseEntity.ok(service.getByType(type));
    }

    @GetMapping("/search/quantity")
    public ResponseEntity<List<PetFoodDTO>> getByQuantity(@RequestParam @Min(0) Integer quantity) {
        return ResponseEntity.ok(service.getByQuantity(quantity));
    }
}
