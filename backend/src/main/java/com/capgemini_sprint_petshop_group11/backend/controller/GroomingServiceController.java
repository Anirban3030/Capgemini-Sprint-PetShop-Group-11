package com.capgemini_sprint_petshop_group11.backend.controller;

import com.capgemini_sprint_petshop_group11.backend.dto.GroomingServiceDTO;
import com.capgemini_sprint_petshop_group11.backend.service.GroomingServiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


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

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

}
