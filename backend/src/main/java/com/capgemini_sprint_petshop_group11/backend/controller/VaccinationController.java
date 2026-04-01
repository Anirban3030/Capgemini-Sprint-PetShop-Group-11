package com.capgemini_sprint_petshop_group11.backend.controller;

import com.capgemini_sprint_petshop_group11.backend.dto.VaccinationDTO;
import com.capgemini_sprint_petshop_group11.backend.service.VaccinationService;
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
@RequestMapping("/vaccinations")
@CrossOrigin("*")
@RequiredArgsConstructor
@Validated
public class VaccinationController {

    private final VaccinationService service;

    @GetMapping
    public ResponseEntity<List<VaccinationDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VaccinationDTO> getById(@PathVariable @Min(1) Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<VaccinationDTO> create(@Valid @RequestBody VaccinationDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VaccinationDTO> update(@PathVariable @Min(1) Long id, @Valid @RequestBody VaccinationDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<VaccinationDTO> patch(@PathVariable @Min(1) Long id, @RequestBody Map<String, Object> fields) {
        return ResponseEntity.ok(service.patch(id, fields));
    }

    @GetMapping("/search/name")
    public ResponseEntity<List<VaccinationDTO>> getByName(@RequestParam @NotBlank String name) {
        return ResponseEntity.ok(service.getByName(name));
    }

    @GetMapping("/search/availability")
    public ResponseEntity<List<VaccinationDTO>> getByAvailability(@RequestParam Boolean available) {
        return ResponseEntity.ok(service.getByAvailability(available));
    }
}
