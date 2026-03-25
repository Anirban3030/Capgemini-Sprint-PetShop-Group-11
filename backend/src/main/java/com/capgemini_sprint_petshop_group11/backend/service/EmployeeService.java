package com.capgemini_sprint_petshop_group11.backend.service;

import java.util.List;

import com.capgemini_sprint_petshop_group11.backend.dto.EmployeeDTO;

public interface EmployeeService {
    List<EmployeeDTO> getAll();

    EmployeeDTO getById(Long id);

    EmployeeDTO create(EmployeeDTO dto);

    EmployeeDTO update(Long id, EmployeeDTO dto);

    void delete(Long id);
}
