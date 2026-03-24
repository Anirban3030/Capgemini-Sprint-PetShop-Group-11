package com.capgemini_sprint_petshop.backend.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.capgemini_sprint_petshop.backend.entity.Address;
import com.capgemini_sprint_petshop.backend.service.AddressService;

import java.util.List;

@RestController
@RequestMapping("/api/addresses")
public class AddressController {

    @Autowired
    private AddressService addressService;

    @GetMapping("/all-addr")
    public List<Address> getAllAddresses() {
        return Address.getAllAddresses();
    }

    @GetMapping("/get-addr/{id}")
    public Address getAddressById(@PathVariable Long id) {
        return addressService.getAddressById(id);
    }

    @PostMapping("/add-addr")
    @ResponseStatus(HttpStatus.CREATED) // Returns 201 instead of 200
    public Address addAddress(@Valid @RequestBody AddressDto addressDto) {
        return addressService.addAddress(addressDto);
    }

    @PutMapping("/update-addr/{id}")
    public Address updateAddress(@PathVariable Long id, @Valid @RequestBody AddressDto addressDto) {
        return addressService.updateAddress(id, addressDto);
    }

    @DeleteMapping("/delete-addr/{id}")
    public String deleteAddress(@PathVariable Long id) {
        return addressService.deleteAddress(id);
    }
}