package com.capgemini_sprint_petshop_group11.backend.controller;

import com.capgemini_sprint_petshop_group11.backend.dto.EmployeeDTO;
import com.capgemini_sprint_petshop_group11.backend.service.EmployeeService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/employees")
@CrossOrigin("*")
@RequiredArgsConstructor
@Validated
public class EmployeeController {

    private final EmployeeService service;

    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDTO> getById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<EmployeeDTO> create(@Valid @RequestBody EmployeeDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDTO> update(@PathVariable("id") Long id, @Valid @RequestBody EmployeeDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<EmployeeDTO> patch(@PathVariable("id") Long id, @RequestBody Map<String, Object> fields) {
        return ResponseEntity.ok(service.patch(id, fields));
    }

    @GetMapping("/search/firstName")
    public ResponseEntity<List<EmployeeDTO>> getByFirstName(@RequestParam("firstName") String firstName) {
        return ResponseEntity.ok(service.getByFirstName(firstName));
    }

    @GetMapping("/search/lastName")
    public ResponseEntity<List<EmployeeDTO>> getByLastName(@RequestParam("lastName") String lastName) {
        return ResponseEntity.ok(service.getByLastName(lastName));
    }

    @GetMapping("/search/email")
    public ResponseEntity<List<EmployeeDTO>> getByEmail(@RequestParam String email) {
        return ResponseEntity.ok(service.getByEmail(email));
    }

    @GetMapping("/search/phone")
    public ResponseEntity<List<EmployeeDTO>> getByPhoneNumber(@RequestParam("phoneNumber") String phoneNumber) {
        return ResponseEntity.ok(service.getByPhoneNumber(phoneNumber));
    }

    @GetMapping("/search/address/street")
    public ResponseEntity<List<EmployeeDTO>> getByAddressStreet(@RequestParam String street) {
        return ResponseEntity.ok(service.getByAddressStreet(street));
    }

    @GetMapping("/search/address/city")
    public ResponseEntity<List<EmployeeDTO>> getByAddressCity(@RequestParam String city) {
        return ResponseEntity.ok(service.getByAddressCity(city));
    }

    @GetMapping("/search/address/state")
    public ResponseEntity<List<EmployeeDTO>> getByAddressState(@RequestParam String state) {
        return ResponseEntity.ok(service.getByAddressState(state));
    }

    @GetMapping("/search/address/zipcode")
    public ResponseEntity<List<EmployeeDTO>> getByAddressZipCode(@RequestParam("zipCode") String zipCode) {
        return ResponseEntity.ok(service.getByAddressZipCode(zipCode));
    }
}