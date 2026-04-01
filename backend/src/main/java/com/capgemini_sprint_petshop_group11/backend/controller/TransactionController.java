package com.capgemini_sprint_petshop_group11.backend.controller;

import com.capgemini_sprint_petshop_group11.backend.dto.TransactionDTO;
import com.capgemini_sprint_petshop_group11.backend.service.TransactionService;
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
@RequestMapping("/transactions")
@CrossOrigin("*")
@RequiredArgsConstructor
@Validated
public class TransactionController {

    private final TransactionService service;

    @GetMapping
    public ResponseEntity<List<TransactionDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransactionDTO> getById(@PathVariable @Min(1) Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<TransactionDTO> create(@Valid @RequestBody TransactionDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TransactionDTO> update(@PathVariable @Min(1) Long id, @Valid @RequestBody TransactionDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TransactionDTO> patch(@PathVariable @Min(1) Long id, @RequestBody Map<String, Object> fields) {
        return ResponseEntity.ok(service.patch(id, fields));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<TransactionDTO>> getCustomerTransactions(@PathVariable("customerId") @Min(1) Long customerId) {
        return ResponseEntity.ok(service.getByCustomerId(customerId));
    }

    @GetMapping("/search/status")
    public ResponseEntity<List<TransactionDTO>> getByStatus(@RequestParam @NotBlank String status) {
        return ResponseEntity.ok(service.getByStatus(status));
    }

    @GetMapping("/search/by-product")
    public ResponseEntity<List<Map<String, Object>>> getCustomersByProduct(@RequestParam("name") @NotBlank String productName) {
        return ResponseEntity.ok(service.getCustomersByProductName(productName));
    }

    @GetMapping("/search/by-customer")
    public ResponseEntity<List<Map<String, Object>>> getProductsByCustomer(@RequestParam("name") @NotBlank String customerName) {
        return ResponseEntity.ok(service.getProductsByCustomerName(customerName));
    }
}
