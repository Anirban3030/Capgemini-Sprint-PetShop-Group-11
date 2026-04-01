package com.capgemini_sprint_petshop_group11.backend.controller;

import java.util.List;
import java.util.Map;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import org.springframework.validation.annotation.Validated;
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

import com.capgemini_sprint_petshop_group11.backend.dto.PetDTO;
import com.capgemini_sprint_petshop_group11.backend.service.PetService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/pets")
@CrossOrigin("*")
@RequiredArgsConstructor
@Validated
public class PetController {

    private final PetService service;

    @GetMapping
    public ResponseEntity<List<PetDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PetDTO> getById(@PathVariable @Min(1) Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<PetDTO> create(@Valid @RequestBody PetDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PetDTO> update(@PathVariable @Min(1) Long id, @Valid @RequestBody PetDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<PetDTO> patch(@PathVariable @Min(1) Long id, @RequestBody Map<String, Object> fields) {
        return ResponseEntity.ok(service.patch(id, fields));
    }

    @GetMapping("/category/{name}")
    public ResponseEntity<List<PetDTO>> getPetsByCategory(@PathVariable @NotBlank String name) {
        return ResponseEntity.ok(service.getPetsByCategory(name));
    }

    @GetMapping("/search/breed")
    public ResponseEntity<List<PetDTO>> getPetsByBreed(@RequestParam @NotBlank String breed) {
        return ResponseEntity.ok(service.getPetsByBreed(breed));
    }

    @GetMapping("/search/age")
    public ResponseEntity<List<PetDTO>> getPetsByAge(@RequestParam @Min(0) @Max(30) Integer age) {
        return ResponseEntity.ok(service.getPetsByAge(age));
    }

    @PatchMapping("/{id}/price")
    public ResponseEntity<PetDTO> updatePetPrice(@PathVariable @Min(1) Long id,
            @RequestBody Map<String, Double> payload) {
        Double newPrice = payload.get("price");
        return ResponseEntity.ok(service.updatePetPrice(id, newPrice));
    }

    @GetMapping("/{id}/services")
    public ResponseEntity<Map<String, Object>> getPetServices(@PathVariable @Min(1) Long id) {
        return ResponseEntity.ok(Map.of(
                "grooming", service.getPetGroomingServices(id),
                "vaccinations", service.getPetVaccinations(id)));
    }
}