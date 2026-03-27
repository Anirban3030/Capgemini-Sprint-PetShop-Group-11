package com.capgemini_sprint_petshop_group11.backend.service;

import com.capgemini_sprint_petshop_group11.backend.dto.AddressDTO;
import java.util.List;
import java.util.Map;
import org.springframework.data.domain.Page;

public interface AddressService {
    List<AddressDTO> getAll();

    AddressDTO getById(Long id);

    AddressDTO create(AddressDTO dto);

    AddressDTO update(Long id, AddressDTO dto);

    AddressDTO patch(Long id, Map<String, Object> fields);

    List<AddressDTO> getByStreet(String street);

    List<AddressDTO> getByCity(String city);

    List<AddressDTO> getByState(String state);

    List<AddressDTO> getByZipCode(String zipCode);

    Page<AddressDTO> getPaginated(int page, int size, String sortField, String sortDir);
}