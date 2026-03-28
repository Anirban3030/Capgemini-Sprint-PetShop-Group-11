package com.capgemini_sprint_petshop_group11.backend.controller;

import com.capgemini_sprint_petshop_group11.backend.dto.EmployeeDTO;
import com.capgemini_sprint_petshop_group11.backend.service.EmployeeService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/employees")
@CrossOrigin("*")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService service;

    @GetMapping
    public List<EmployeeDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public EmployeeDTO getById(@PathVariable("id") Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<EmployeeDTO> create(@Valid @RequestBody EmployeeDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @PutMapping("/{id}")
    public EmployeeDTO update(@PathVariable("id") Long id, @Valid @RequestBody EmployeeDTO dto) {
        return service.update(id, dto);
    }

    @PatchMapping("/{id}")
    public EmployeeDTO patch(@PathVariable("id") Long id, @Valid @RequestBody Map<String, Object> fields) {
        return service.patch(id, fields);
    }

    @GetMapping("/search/firstName")
    public List<EmployeeDTO> getByFirstName(@RequestParam String name) {
        return service.getByFirstName(name);
    }

    @GetMapping("/search/lastName")
    public List<EmployeeDTO> getByLastName(@RequestParam String name) {
        return service.getByLastName(name);
    }

    @GetMapping("/search/email")
    public List<EmployeeDTO> getByEmail(@RequestParam String email) {
        return service.getByEmail(email);
    }

    @GetMapping("/search/phone")
    public List<EmployeeDTO> getByPhoneNumber(@RequestParam String phone) {
        return service.getByPhoneNumber(phone);
    }

    @GetMapping("/search/address/street")
    public List<EmployeeDTO> getByAddressStreet(@RequestParam String street) {
        return service.getByAddressStreet(street);
    }

    @GetMapping("/search/address/city")
    public List<EmployeeDTO> getByAddressCity(@RequestParam String city) {
        return service.getByAddressCity(city);
    }

    @GetMapping("/search/address/state")
    public List<EmployeeDTO> getByAddressState(@RequestParam String state) {
        return service.getByAddressState(state);
    }

    @GetMapping("/search/address/zipcode")
    public List<EmployeeDTO> getByAddressZipCode(@RequestParam String zipcode) {
        return service.getByAddressZipCode(zipcode);
    }

    @GetMapping("/page")
    public Page<EmployeeDTO> getPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "employeeId") String sortField,
            @RequestParam(defaultValue = "asc") String sortDir) {
        return service.getPaginated(page, size, sortField, sortDir);
    }
}