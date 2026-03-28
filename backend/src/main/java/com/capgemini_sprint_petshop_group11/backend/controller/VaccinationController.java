package com.capgemini_sprint_petshop_group11.backend.controller;

import com.capgemini_sprint_petshop_group11.backend.dto.VaccinationDTO;
import com.capgemini_sprint_petshop_group11.backend.service.VaccinationService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/vaccinations")
@CrossOrigin("*")
@RequiredArgsConstructor
public class VaccinationController {

    private final VaccinationService service;

    @GetMapping
    public List<VaccinationDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public VaccinationDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<VaccinationDTO> create(@RequestBody VaccinationDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @PutMapping("/{id}")
    public VaccinationDTO update(@PathVariable Long id, @RequestBody VaccinationDTO dto) {
        return service.update(id, dto);
    }

    @PatchMapping("/{id}")
    public VaccinationDTO patch(@PathVariable Long id, @RequestBody Map<String, Object> fields) {
        return service.patch(id, fields);
    }

    @GetMapping("/search/name")
    public List<VaccinationDTO> getByName(@RequestParam String name) {
        return service.getByName(name);
    }

    @GetMapping("/search/availability")
    public List<VaccinationDTO> getByAvailability(@RequestParam Boolean available) {
        return service.getByAvailability(available);
    }

    @GetMapping("/page")
    public Page<VaccinationDTO> getPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "vaccinationId") String sortField,
            @RequestParam(defaultValue = "asc") String sortDir) {
        return service.getPaginated(page, size, sortField, sortDir);
    }
}
