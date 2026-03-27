package com.capgemini_sprint_petshop_group11.backend.service;

import com.capgemini_sprint_petshop_group11.backend.dto.EmployeeDTO;
import com.capgemini_sprint_petshop_group11.backend.entity.Employee;
import com.capgemini_sprint_petshop_group11.backend.repository.EmployeeRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import com.capgemini_sprint_petshop_group11.backend.repository.AddressRepository;
import com.capgemini_sprint_petshop_group11.backend.dto.AddressDTO;
import com.capgemini_sprint_petshop_group11.backend.entity.Address;

@Service
@Transactional
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;
    private final AddressRepository addressRepository;

    @Override
    public List<EmployeeDTO> getAll() {
        return repository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public EmployeeDTO getById(Long id) {
        Employee entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
        return mapToDTO(entity);
    }

    @Override
    public EmployeeDTO create(EmployeeDTO dto) {
        Employee entity = new Employee();
        BeanUtils.copyProperties(dto, entity);
        if (dto.getAddress() != null) {
            Address address = new Address();
            BeanUtils.copyProperties(dto.getAddress(), address);
            entity.setAddress(addressRepository.save(address));
        }
        return mapToDTO(repository.save(entity));
    }

    @Override
    public EmployeeDTO update(Long id, EmployeeDTO dto) {
        Employee entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
        BeanUtils.copyProperties(dto, entity, "employeeId");
        if (dto.getAddress() != null) {
            Address address = entity.getAddress();
            if (address == null) {
                address = new Address();
            }
            BeanUtils.copyProperties(dto.getAddress(), address, "addressId");
            entity.setAddress(addressRepository.save(address));
        } else {
            entity.setAddress(null);
        }
        return mapToDTO(repository.save(entity));
    }

    @Override
    public EmployeeDTO patch(Long id, Map<String, Object> fields) {
        Employee entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
        fields.forEach((key, value) -> {
            switch (key) {
                case "firstName":
                    entity.setFirstName((String) value);
                    break;
                case "lastName":
                    entity.setLastName((String) value);
                    break;
                case "email":
                    entity.setEmail((String) value);
                    break;
                case "phoneNumber":
                    entity.setPhoneNumber((String) value);
                    break;
                case "position":
                    entity.setPosition((String) value);
                    break;
            }
        });
        return mapToDTO(repository.save(entity));
    }

    @Override
    public List<EmployeeDTO> getByFirstName(String firstName) {

        List<Employee> employees = repository.findByFirstName(firstName);

        if (employees.isEmpty()) {
            throw new RuntimeException("No employees found with first name: " + firstName);
        }

        return employees.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<EmployeeDTO> getByLastName(String lastName) {

        List<Employee> employees = repository.findByLastName(lastName);

        if (employees.isEmpty()) {
            throw new RuntimeException("No employees found with last name: " + lastName);
        }

        return employees.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<EmployeeDTO> getByEmail(String email) {

        List<Employee> employees = repository.findByEmail(email);

        if (employees.isEmpty()) {
            throw new RuntimeException("No employees found with email: " + email);
        }

        return employees.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<EmployeeDTO> getByPhoneNumber(String phoneNumber) {

        List<Employee> employees = repository.findByPhoneNumber(phoneNumber);

        if (employees.isEmpty()) {
            throw new RuntimeException("No employees found with phone number: " + phoneNumber);
        }

        return employees.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<EmployeeDTO> getByAddressStreet(String street) {

        List<Employee> employees = repository.findByAddressStreet(street);

        if (employees.isEmpty()) {
            throw new RuntimeException("No employees found with street: " + street);
        }

        return employees.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<EmployeeDTO> getByAddressCity(String city) {

        List<Employee> employees = repository.findByAddressCity(city);

        if (employees.isEmpty()) {
            throw new RuntimeException("No employees found with city: " + city);
        }

        return employees.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<EmployeeDTO> getByAddressState(String state) {

        List<Employee> employees = repository.findByAddressState(state);

        if (employees.isEmpty()) {
            throw new RuntimeException("No employees found with state: " + state);
        }

        return employees.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<EmployeeDTO> getByAddressZipCode(String zipCode) {

        List<Employee> employees = repository.findByAddressZipCode(zipCode);

        if (employees.isEmpty()) {
            throw new RuntimeException("No employees found with zip code: " + zipCode);
        }

        return employees.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public Page<EmployeeDTO> getPaginated(int page, int size, String sortField, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortField).descending() : Sort.by(sortField).ascending();
        return repository.findAll(PageRequest.of(page, size, sort)).map(this::mapToDTO);
    }

    private EmployeeDTO mapToDTO(Employee entity) {
        EmployeeDTO dto = new EmployeeDTO();
        BeanUtils.copyProperties(entity, dto);
        if (entity.getAddress() != null) {
            AddressDTO addrDto = new AddressDTO();
            BeanUtils.copyProperties(entity.getAddress(), addrDto);
            dto.setAddress(addrDto);
        }
        return dto;
    }
}