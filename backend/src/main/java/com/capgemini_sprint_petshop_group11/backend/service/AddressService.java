package com.capgemini_sprint_petshop_group11.backend.service;

import com.capgemini_sprint_petshop_group11.backend.dto.AddressDTO;

import java.util.List;

public interface AddressService {
    List<AddressDTO> getAll();

    AddressDTO getById(Long id);

    AddressDTO create(AddressDTO dto);

    AddressDTO update(Long id, AddressDTO dto);

    void delete(Long id);
}
