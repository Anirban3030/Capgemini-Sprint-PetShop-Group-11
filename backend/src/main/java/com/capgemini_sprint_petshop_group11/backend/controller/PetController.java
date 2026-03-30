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

import com.capgemini_sprint_petshop_group11.backend.dto.PetDTO;
import com.capgemini_sprint_petshop_group11.backend.service.PetService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/pets")
@CrossOrigin("*")
@RequiredArgsConstructor
public class PetController {

    private final PetService service;

    @GetMapping
    public List<PetDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public PetDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<PetDTO> create(@RequestBody PetDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @PutMapping("/{id}")
    public PetDTO update(@PathVariable Long id, @RequestBody PetDTO dto) {
        return service.update(id, dto);
    }

    @PatchMapping("/{id}")
    public PetDTO patch(@PathVariable Long id, @RequestBody Map<String, Object> fields) {
        return service.patch(id, fields);
    }

    @GetMapping("/category/{name}")
    public List<PetDTO> getPetsByCategory(@PathVariable String name) {
        return service.getPetsByCategory(name);
    }

    @GetMapping("/search/breed")
    public List<PetDTO> getPetsByBreed(@RequestParam String breed) {
        return service.getPetsByBreed(breed);
    }

    @GetMapping("/search/age")
    public List<PetDTO> getPetsByAge(@RequestParam Integer age) {
        return service.getPetsByAge(age);
    }

    @PatchMapping("/{id}/price")
    public PetDTO updatePetPrice(@PathVariable Long id, @RequestBody Map<String, Double> payload) {
        Double newPrice = payload.get("price");
        return service.updatePetPrice(id, newPrice);
    }

    @GetMapping("/{id}/services")
    public Map<String, Object> getPetServices(@PathVariable Long id) {
        return Map.of(
                "grooming", service.getPetGroomingServices(id),
                "vaccinations", service.getPetVaccinations(id));
    }

    @GetMapping("/page")
    public Page<PetDTO> getPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "petId") String sortField,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(required = false) String filterField,
            @RequestParam(required = false, defaultValue = "eq") String filterOp,
            @RequestParam(required = false) String filterValue) {
        return service.getPaginated(page, size, sortField, sortDir, filterField, filterOp, filterValue);
    }
}
