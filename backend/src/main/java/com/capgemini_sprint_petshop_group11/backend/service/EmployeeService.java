package com.capgemini_sprint_petshop_group11.backend.service;

import com.capgemini_sprint_petshop_group11.backend.dto.EmployeeDTO;
import java.util.List;
import java.util.Map;
import org.springframework.data.domain.Page;

public interface EmployeeService {
    List<EmployeeDTO> getAll();

    EmployeeDTO getById(Long id);

    EmployeeDTO create(EmployeeDTO dto);

    EmployeeDTO update(Long id, EmployeeDTO dto);

    EmployeeDTO patch(Long id, Map<String, Object> fields);

    List<EmployeeDTO> getByFirstName(String firstName);

    List<EmployeeDTO> getByLastName(String lastName);

    List<EmployeeDTO> getByEmail(String email);

    List<EmployeeDTO> getByPhoneNumber(String phoneNumber);

    List<EmployeeDTO> getByAddressStreet(String street);

    List<EmployeeDTO> getByAddressCity(String city);

    List<EmployeeDTO> getByAddressState(String state);

    List<EmployeeDTO> getByAddressZipCode(String zipCode);

    Page<EmployeeDTO> getPaginated(int page, int size, String sortField, String sortDir);
}