package com.capgemini_sprint_petshop_group11.backend.controller;

import com.capgemini_sprint_petshop_group11.backend.dto.SupplierDTO;
import com.capgemini_sprint_petshop_group11.backend.service.SupplierService;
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
@RequestMapping("/suppliers")
@CrossOrigin("*")
@RequiredArgsConstructor
@Validated
public class SupplierController {

    private final SupplierService service;

    @GetMapping
    public ResponseEntity<List<SupplierDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SupplierDTO> getById(@PathVariable @Min(1) Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<SupplierDTO> create(@Valid @RequestBody SupplierDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SupplierDTO> update(@PathVariable @Min(1) Long id, @Valid @RequestBody SupplierDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<SupplierDTO> patch(@PathVariable @Min(1) Long id, @RequestBody Map<String, Object> fields) {
        return ResponseEntity.ok(service.patch(id, fields));
    }

    @GetMapping("/search/name")
    public ResponseEntity<List<SupplierDTO>> getByName(@RequestParam @NotBlank String name) {
        return ResponseEntity.ok(service.getByName(name));
    }

    @GetMapping("/search/contactPerson")
    public ResponseEntity<List<SupplierDTO>> getByContactPerson(@RequestParam @NotBlank String contactPerson) {
        return ResponseEntity.ok(service.getByContactPerson(contactPerson));
    }

    @GetMapping("/search/phone")
    public ResponseEntity<List<SupplierDTO>> getByPhoneNumber(@RequestParam("phoneNumber") @NotBlank String phoneNumber) {
        return ResponseEntity.ok(service.getByPhoneNumber(phoneNumber));
    }

    @GetMapping("/search/email")
    public ResponseEntity<List<SupplierDTO>> getByEmail(@RequestParam @NotBlank String email) {
        return ResponseEntity.ok(service.getByEmail(email));
    }
}
