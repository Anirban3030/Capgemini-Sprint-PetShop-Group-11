package com.capgemini_sprint_petshop_group11.backend.controller;

import com.capgemini_sprint_petshop_group11.backend.dto.AddressDTO;
import com.capgemini_sprint_petshop_group11.backend.service.AddressService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/addresses")
@CrossOrigin("*")
@RequiredArgsConstructor
@Validated
public class AddressController {

    private final AddressService service;

    @GetMapping
    public ResponseEntity<List<AddressDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AddressDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<AddressDTO> create(@Valid @RequestBody AddressDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AddressDTO> update(@PathVariable Long id, @Valid @RequestBody AddressDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<AddressDTO> patch(@PathVariable Long id, @RequestBody Map<String, Object> fields) {
        return ResponseEntity.ok(service.patch(id, fields));
    }

    @GetMapping("/search/street")
    public ResponseEntity<List<AddressDTO>> getByStreet(@RequestParam String street) {
        return ResponseEntity.ok(service.getByStreet(street));
    }

    @GetMapping("/search/city")
    public ResponseEntity<List<AddressDTO>> getByCity(@RequestParam String city) {
        return ResponseEntity.ok(service.getByCity(city));
    }

    @GetMapping("/search/state")
    public ResponseEntity<List<AddressDTO>> getByState(@RequestParam String state) {
        return ResponseEntity.ok(service.getByState(state));
    }

    @GetMapping("/search/zipcode")
    public ResponseEntity<List<AddressDTO>> getByZipCode(@RequestParam("zipCode") String zipCode) {
        return ResponseEntity.ok(service.getByZipCode(zipCode));
    }
}