package com.capgemini_sprint_petshop_group11.backend.service;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;

import com.capgemini_sprint_petshop_group11.backend.dto.SupplierDTO;

public interface SupplierService {
    List<SupplierDTO> getAll();

    SupplierDTO getById(Long id);

    SupplierDTO create(SupplierDTO dto);

    SupplierDTO update(Long id, SupplierDTO dto);

    SupplierDTO patch(Long id, Map<String, Object> fields);

    List<SupplierDTO> getByName(String name);

    List<SupplierDTO> getByContactPerson(String contactPerson);

    List<SupplierDTO> getByPhoneNumber(String phoneNumber);

    List<SupplierDTO> getByEmail(String email);

    Page<SupplierDTO> getPaginated(int page, int size, String sortField, String sortDir, String filterField,
            String filterOp, String filterValue);
}
