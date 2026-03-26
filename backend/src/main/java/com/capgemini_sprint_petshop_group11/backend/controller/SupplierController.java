package com.capgemini_sprint_petshop_group11.backend.controller;

import com.capgemini_sprint_petshop_group11.backend.dto.SupplierDTO;
import com.capgemini_sprint_petshop_group11.backend.service.SupplierService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;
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
    public SupplierDTO create(@Valid @RequestBody SupplierDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public SupplierDTO update(@PathVariable Long id, @Valid @RequestBody SupplierDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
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

}
