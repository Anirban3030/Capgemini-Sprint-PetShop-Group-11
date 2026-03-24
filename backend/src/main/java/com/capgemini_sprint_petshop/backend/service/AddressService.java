package com.capgemini_sprint_petshop.backend.service;

import java.util.List;

import com.capgemini_sprint_petshop.backend.dto.AddressDto;
import com.capgemini_sprint_petshop.backend.entity.Address;

public interface AddressService {

    List<Address> getAllAddresses();

    Address getAddressById(Long id);

    Address addAddress(AddressDto addressDto);

    Address updateAddress(Long id, AddressDto addressDto);

    String deleteAddress(Long id);
}