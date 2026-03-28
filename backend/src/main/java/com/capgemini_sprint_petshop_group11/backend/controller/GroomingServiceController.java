package com.capgemini_sprint_petshop_group11.backend.controller;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

import com.capgemini_sprint_petshop_group11.backend.dto.GroomingServiceDTO;
import com.capgemini_sprint_petshop_group11.backend.service.GroomingServiceService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/grooming-services")
@CrossOrigin("*")
@RequiredArgsConstructor
public class GroomingServiceController {

    private final GroomingServiceService service;

    @GetMapping
    public ResponseEntity<List<GroomingServiceDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GroomingServiceDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<GroomingServiceDTO> create(@RequestBody GroomingServiceDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GroomingServiceDTO> update(@PathVariable Long id, @RequestBody GroomingServiceDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<GroomingServiceDTO> patch(@PathVariable Long id, @RequestBody Map<String, Object> fields) {
        return ResponseEntity.ok(service.patch(id, fields));
    }

    @GetMapping("/search/name")
    public ResponseEntity<List<GroomingServiceDTO>> getByName(@RequestParam String name) {
        return ResponseEntity.ok(service.getByName(name));
    }

    @GetMapping("/search/price")
    public ResponseEntity<List<GroomingServiceDTO>> getByPrice(@RequestParam Double price) {
        return ResponseEntity.ok(service.getByPrice(price));
    }

    @GetMapping("/search/availability")
    public ResponseEntity<List<GroomingServiceDTO>> getByAvailability(@RequestParam Boolean available) {
        return ResponseEntity.ok(service.getByAvailability(available));
    }

    @GetMapping("/page")
    public ResponseEntity<Page<GroomingServiceDTO>> getPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "serviceId") String sortField,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(required = false) String filterField,
            @RequestParam(required = false, defaultValue = "eq") String filterOp,
            @RequestParam(required = false) String filterValue) {
        return ResponseEntity
                .ok(service.getPaginated(page, size, sortField, sortDir, filterField, filterOp, filterValue));
    }
}
