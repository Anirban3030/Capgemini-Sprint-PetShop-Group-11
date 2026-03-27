package com.capgemini_sprint_petshop_group11.backend.controller;

import com.capgemini_sprint_petshop_group11.backend.dto.SupplierDTO;
import com.capgemini_sprint_petshop_group11.backend.service.SupplierService;
import org.springframework.data.domain.Page;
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
    public List<SupplierDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public SupplierDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public SupplierDTO create(@RequestBody SupplierDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public SupplierDTO update(@PathVariable Long id, @RequestBody SupplierDTO dto) {
        return service.update(id, dto);
    }

    @PatchMapping("/{id}")
    public SupplierDTO patch(@PathVariable Long id, @RequestBody Map<String, Object> fields) {
        return service.patch(id, fields);
    }

    @GetMapping("/search/name")
    public List<SupplierDTO> getByName(@RequestParam String name) {
        return service.getByName(name);
    }

    @GetMapping("/search/contactPerson")
    public List<SupplierDTO> getByContactPerson(@RequestParam String contactPerson) {
        return service.getByContactPerson(contactPerson);
    }

    @GetMapping("/search/phone")
    public List<SupplierDTO> getByPhoneNumber(@RequestParam String phone) {
        return service.getByPhoneNumber(phone);
    }

    @GetMapping("/search/email")
    public List<SupplierDTO> getByEmail(@RequestParam String email) {
        return service.getByEmail(email);
    }

    @GetMapping("/page")
    public Page<SupplierDTO> getPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "supplierId") String sortField,
            @RequestParam(defaultValue = "asc") String sortDir) {
        return service.getPaginated(page, size, sortField, sortDir);
    }
}
