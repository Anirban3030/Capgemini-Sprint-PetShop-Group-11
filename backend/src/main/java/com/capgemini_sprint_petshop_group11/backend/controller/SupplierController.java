package com.capgemini_sprint_petshop_group11.backend.controller;

import com.capgemini_sprint_petshop_group11.backend.dto.SupplierDTO;
import com.capgemini_sprint_petshop_group11.backend.service.SupplierService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/suppliers")
@CrossOrigin("*")
@RequiredArgsConstructor
public class SupplierController {

    private final SupplierService service;

    @GetMapping
    public ResponseEntity<List<SupplierDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SupplierDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<SupplierDTO> create(@RequestBody SupplierDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SupplierDTO> update(@PathVariable Long id, @RequestBody SupplierDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<SupplierDTO> patch(@PathVariable Long id, @RequestBody Map<String, Object> fields) {
        return ResponseEntity.ok(service.patch(id, fields));
    }

    @GetMapping("/search/name")
    public ResponseEntity<List<SupplierDTO>> getByName(@RequestParam String name) {
        return ResponseEntity.ok(service.getByName(name));
    }

    @GetMapping("/search/contactPerson")
    public ResponseEntity<List<SupplierDTO>> getByContactPerson(@RequestParam String contactPerson) {
        return ResponseEntity.ok(service.getByContactPerson(contactPerson));
    }

    @GetMapping("/search/phone")
    public ResponseEntity<List<SupplierDTO>> getByPhoneNumber(@RequestParam String phone) {
        return ResponseEntity.ok(service.getByPhoneNumber(phone));
    }

    @GetMapping("/search/email")
    public ResponseEntity<List<SupplierDTO>> getByEmail(@RequestParam String email) {
        return ResponseEntity.ok(service.getByEmail(email));
    }

    @GetMapping("/page")
    public ResponseEntity<Page<SupplierDTO>> getPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "supplierId") String sortField,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(required = false) String filterField,
            @RequestParam(required = false, defaultValue = "eq") String filterOp,
            @RequestParam(required = false) String filterValue) {
        return ResponseEntity
                .ok(service.getPaginated(page, size, sortField, sortDir, filterField, filterOp, filterValue));
    }
}
