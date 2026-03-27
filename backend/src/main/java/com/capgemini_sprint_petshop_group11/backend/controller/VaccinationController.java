package com.capgemini_sprint_petshop_group11.backend.controller;

import com.capgemini_sprint_petshop_group11.backend.dto.VaccinationDTO;
import com.capgemini_sprint_petshop_group11.backend.service.VaccinationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    public VaccinationDTO create(@RequestBody VaccinationDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public VaccinationDTO update(@PathVariable Long id, @RequestBody VaccinationDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

}
