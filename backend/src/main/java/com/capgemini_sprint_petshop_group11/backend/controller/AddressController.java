package com.capgemini_sprint_petshop_group11.backend.controller;

import com.capgemini_sprint_petshop_group11.backend.dto.AddressDTO;
import com.capgemini_sprint_petshop_group11.backend.service.AddressService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/addresses")
@CrossOrigin("*")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService service;

    @GetMapping
    public List<AddressDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public AddressDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<AddressDTO> create(@Valid @RequestBody AddressDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @PutMapping("/{id}")
    public AddressDTO update(@PathVariable Long id, @Valid @RequestBody AddressDTO dto) {
        return service.update(id, dto);
    }

    @PatchMapping("/{id}")
    public AddressDTO patch(@PathVariable Long id, @Valid @RequestBody Map<String, Object> fields) {
        return service.patch(id, fields);
    }

    @GetMapping("/search/street")
    public List<AddressDTO> getByStreet(@RequestParam String street) {
        return service.getByStreet(street);
    }

    @GetMapping("/search/city")
    public List<AddressDTO> getByCity(@RequestParam String city) {
        return service.getByCity(city);
    }

    @GetMapping("/search/state")
    public List<AddressDTO> getByState(@RequestParam String state) {
        return service.getByState(state);
    }

    @GetMapping("/search/zipcode")
    public List<AddressDTO> getByZipCode(@RequestParam String zipcode) {
        return service.getByZipCode(zipcode);
    }

    @GetMapping("/page")
    public Page<AddressDTO> getPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "addressId") String sortField,
            @RequestParam(defaultValue = "asc") String sortDir) {
        return service.getPaginated(page, size, sortField, sortDir);
    }
}