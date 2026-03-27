package com.capgemini_sprint_petshop_group11.backend.controller;

import com.capgemini_sprint_petshop_group11.backend.dto.PetFoodDTO;
import com.capgemini_sprint_petshop_group11.backend.service.PetFoodService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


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
    public PetFoodDTO create(@Valid @RequestBody PetFoodDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public PetFoodDTO update(@PathVariable Long id, @Valid @RequestBody PetFoodDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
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

}
