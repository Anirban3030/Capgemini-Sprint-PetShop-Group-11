package com.capgemini_sprint_petshop_group11.backend.controller;

import com.capgemini_sprint_petshop_group11.backend.dto.GroomingServiceDTO;
import com.capgemini_sprint_petshop_group11.backend.service.GroomingServiceService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/grooming-services")
@CrossOrigin("*")
@RequiredArgsConstructor
public class GroomingServiceController {

    private final GroomingServiceService service;

    @GetMapping
    public List<GroomingServiceDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public GroomingServiceDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public GroomingServiceDTO create(@RequestBody GroomingServiceDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public GroomingServiceDTO update(@PathVariable Long id, @RequestBody GroomingServiceDTO dto) {
        return service.update(id, dto);
    }

    @PatchMapping("/{id}")
    public GroomingServiceDTO patch(@PathVariable Long id, @RequestBody Map<String, Object> fields) {
        return service.patch(id, fields);
    }

    @GetMapping("/search/name")
    public List<GroomingServiceDTO> getByName(@RequestParam String name) {
        return service.getByName(name);
    }

    @GetMapping("/search/price")
    public List<GroomingServiceDTO> getByPrice(@RequestParam Double price) {
        return service.getByPrice(price);
    }

    @GetMapping("/search/availability")
    public List<GroomingServiceDTO> getByAvailability(@RequestParam Boolean available) {
        return service.getByAvailability(available);
    }

    @GetMapping("/page")
    public Page<GroomingServiceDTO> getPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "serviceId") String sortField,
            @RequestParam(defaultValue = "asc") String sortDir) {
        return service.getPaginated(page, size, sortField, sortDir);
    }
}
