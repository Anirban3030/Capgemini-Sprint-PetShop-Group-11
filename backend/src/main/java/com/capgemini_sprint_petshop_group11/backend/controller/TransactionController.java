package com.capgemini_sprint_petshop_group11.backend.controller;

import com.capgemini_sprint_petshop_group11.backend.dto.TransactionDTO;
import com.capgemini_sprint_petshop_group11.backend.service.CustomerService;
import com.capgemini_sprint_petshop_group11.backend.service.TransactionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/transactions")
@CrossOrigin("*")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService service;
    private final CustomerService customerService;

    @GetMapping
    public List<TransactionDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public TransactionDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<TransactionDTO> create(@RequestBody TransactionDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @PutMapping("/{id}")
    public TransactionDTO update(@PathVariable Long id, @RequestBody TransactionDTO dto) {
        return service.update(id, dto);
    }

    @PatchMapping("/{id}")
    public TransactionDTO patch(@PathVariable Long id, @RequestBody Map<String, Object> fields) {
        return service.patch(id, fields);
    }

    @GetMapping("/customer/{customerId}")
    public List<TransactionDTO> getCustomerTransactions(@PathVariable Long customerId) {
        return customerService.getCustomerTransactions(customerId);
    }

    @GetMapping("/search/status")
    public List<TransactionDTO> getByStatus(@RequestParam String status) {
        return service.getByStatus(status);
    }

    @GetMapping("/search/by-product")
    public List<Map<String, Object>> getCustomersByProduct(@RequestParam String name) {
        return service.getCustomersByProductName(name);
    }

    @GetMapping("/search/by-customer")
    public List<Map<String, Object>> getProductsByCustomer(@RequestParam String name) {
        return service.getProductsByCustomerName(name);
    }

    @GetMapping("/page")
    public Page<TransactionDTO> getPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "transactionId") String sortField,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(required = false) String filterField,
            @RequestParam(required = false, defaultValue = "eq") String filterOp,
            @RequestParam(required = false) String filterValue) {
        return service.getPaginated(page, size, sortField, sortDir, filterField, filterOp, filterValue);
    }
}
