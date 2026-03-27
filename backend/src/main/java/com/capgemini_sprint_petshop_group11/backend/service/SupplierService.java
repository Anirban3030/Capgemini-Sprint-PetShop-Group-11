package com.capgemini_sprint_petshop_group11.backend.service;

import com.capgemini_sprint_petshop_group11.backend.dto.SupplierDTO;

import java.util.List;

public interface SupplierService {
    List<SupplierDTO> getAll();

    SupplierDTO getById(Long id);

    SupplierDTO create(SupplierDTO dto);

    SupplierDTO update(Long id, SupplierDTO dto);

    void delete(Long id);

    List<SupplierDTO> getByName(String name);

    List<SupplierDTO> getByContactPerson(String contactPerson);

    List<SupplierDTO> getByPhoneNumber(String phoneNumber);

    List<SupplierDTO> getByEmail(String email);
}
