package com.capgemini_sprint_petshop_group11.backend.controller;

import com.capgemini_sprint_petshop_group11.backend.dto.PetFoodDTO;
import com.capgemini_sprint_petshop_group11.backend.service.PetFoodService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/pet-food")
@CrossOrigin("*")
@RequiredArgsConstructor
public class PetFoodController {

    private final PetFoodService service;

    @GetMapping
    public List<PetFoodDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public PetFoodDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<PetFoodDTO> create(@RequestBody PetFoodDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @PutMapping("/{id}")
    public PetFoodDTO update(@PathVariable Long id, @RequestBody PetFoodDTO dto) {
        return service.update(id, dto);
    }

    @PatchMapping("/{id}")
    public PetFoodDTO patch(@PathVariable Long id, @RequestBody Map<String, Object> fields) {
        return service.patch(id, fields);
    }

    @GetMapping("/search/name")
    public List<PetFoodDTO> getByName(@RequestParam String name) {
        return service.getByName(name);
    }

    @GetMapping("/search/brand")
    public List<PetFoodDTO> getByBrand(@RequestParam String brand) {
        return service.getByBrand(brand);
    }

    @GetMapping("/search/type")
    public List<PetFoodDTO> getByType(@RequestParam String type) {
        return service.getByType(type);
    }

    @GetMapping("/search/quantity")
    public List<PetFoodDTO> getByQuantity(@RequestParam Integer quantity) {
        return service.getByQuantity(quantity);
    }

    @GetMapping("/page")
    public Page<PetFoodDTO> getPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "foodId") String sortField,
            @RequestParam(defaultValue = "asc") String sortDir) {
        return service.getPaginated(page, size, sortField, sortDir);
    }
}
