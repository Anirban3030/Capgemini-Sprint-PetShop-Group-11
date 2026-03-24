package com.capgemini_sprint_petshop.backend.service;

import com.capgemini_sprint_petshop.backend.dto.AddressDto;
import com.capgemini_sprint_petshop.backend.entity.Address;
import com.capgemini_sprint_petshop.backend.exception.AddressNotFoundException;
import com.capgemini_sprint_petshop.backend.repository.AddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressServiceImp implements AddressService {

    @Autowired
    private AddressRepository addressRepository;

    @Override
    public List<Address> getAllAddresses() {
        return addressRepository.findAll();
    }

    @Override
    public Address getAddressById(Long id) {
        return addressRepository.findById(id)
                .orElseThrow(() -> new AddressNotFoundException("Address not found with ID: " + id));
    }

    @Override
    public Address addAddress(AddressDto addressDto) {
        Address address = Address.builder()
                .street(addressDto.getStreet())
                .city(addressDto.getCity())
                .state(addressDto.getState())
                .zipCode(addressDto.getZipCode())
                .build();
        return addressRepository.save(address);
    }

    @Override
    public Address updateAddress(Long id, AddressDto addressDto) {
        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new AddressNotFoundException("Address not found with ID: " + id));
        address.setStreet(addressDto.getStreet());
        address.setCity(addressDto.getCity());
        address.setState(addressDto.getState());
        address.setZipCode(addressDto.getZipCode());
        return addressRepository.save(address);
    }

    @Override
    public String deleteAddress(Long id) {
        addressRepository.findById(id)
                .orElseThrow(() -> new AddressNotFoundException("Address not found with ID: " + id));
        addressRepository.deleteById(id);
        return "Address deleted successfully with ID: " + id;
    }
}