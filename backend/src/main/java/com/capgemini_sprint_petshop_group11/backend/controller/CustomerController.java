package com.capgemini_sprint_petshop_group11.backend.controller;

import com.capgemini_sprint_petshop_group11.backend.dto.CustomerDTO;
import com.capgemini_sprint_petshop_group11.backend.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/customers")
@CrossOrigin("*")
@RequiredArgsConstructor
@Validated
public class CustomerController {

    private final CustomerService service;

    @GetMapping
    public ResponseEntity<List<CustomerDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<CustomerDTO> create(@Valid @RequestBody CustomerDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerDTO> update(@PathVariable Long id, @Valid @RequestBody CustomerDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<CustomerDTO> patch(@PathVariable Long id, @RequestBody Map<String, Object> fields) {
        return ResponseEntity.ok(service.patch(id, fields));
    }

    @GetMapping("/search/firstName")
    public ResponseEntity<List<CustomerDTO>> getByFirstName(@RequestParam("firstName") String firstName) {
        return ResponseEntity.ok(service.getByFirstName(firstName));
    }

    @GetMapping("/search/lastName")
    public ResponseEntity<List<CustomerDTO>> getByLastName(@RequestParam("lastName") String lastName) {
        return ResponseEntity.ok(service.getByLastName(lastName));
    }

    @GetMapping("/search/email")
    public ResponseEntity<List<CustomerDTO>> getByEmail(@RequestParam String email) {
        return ResponseEntity.ok(service.getByEmail(email));
    }

    @GetMapping("/search/phone")
    public ResponseEntity<List<CustomerDTO>> getByPhoneNumber(@RequestParam("phoneNumber") String phoneNumber) {
        return ResponseEntity.ok(service.getByPhoneNumber(phoneNumber));
    }
}