package com.capgemini_sprint_petshop_group11.backend.service;

import com.capgemini_sprint_petshop_group11.backend.dto.AddressDTO;
import com.capgemini_sprint_petshop_group11.backend.dto.EmployeeDTO;
import com.capgemini_sprint_petshop_group11.backend.entity.Address;
import com.capgemini_sprint_petshop_group11.backend.entity.Employee;
import com.capgemini_sprint_petshop_group11.backend.exception.EmployeeNotFoundException;
import com.capgemini_sprint_petshop_group11.backend.repository.AddressRepository;
import com.capgemini_sprint_petshop_group11.backend.repository.EmployeeRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import lombok.RequiredArgsConstructor;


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
    @Transactional(readOnly = true)
    public EmployeeDTO getById(Long id) {
        Employee entity = repository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));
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
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));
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
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));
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
     @Transactional(readOnly = true)
     public List<EmployeeDTO> getByFirstName(String firstName) {
         return repository.findByFirstName(firstName.trim()).stream().map(this::mapToDTO).collect(Collectors.toList());
     }

     @Override
     @Transactional(readOnly = true)
     public List<EmployeeDTO> getByLastName(String lastName) {
         return repository.findByLastName(lastName.trim()).stream().map(this::mapToDTO).collect(Collectors.toList());
     }

     @Override
     @Transactional(readOnly = true)
     public List<EmployeeDTO> getByEmail(String email) {
         return repository.findByEmail(email.trim()).stream().map(this::mapToDTO).collect(Collectors.toList());
     }

     @Override
     @Transactional(readOnly = true)
     public List<EmployeeDTO> getByPhoneNumber(String phoneNumber) {
         return repository.findByPhoneNumber(phoneNumber.trim()).stream().map(this::mapToDTO).collect(Collectors.toList());
     }

     @Override
     @Transactional(readOnly = true)
     public List<EmployeeDTO> getByAddressStreet(String street) {
         return repository.findByAddressStreet(street.trim()).stream().map(this::mapToDTO).collect(Collectors.toList());
     }

     @Override
     @Transactional(readOnly = true)
     public List<EmployeeDTO> getByAddressCity(String city) {
         return repository.findByAddressCity(city.trim()).stream().map(this::mapToDTO).collect(Collectors.toList());
     }

     @Override
     @Transactional(readOnly = true)
     public List<EmployeeDTO> getByAddressState(String state) {
         return repository.findByAddressState(state.trim()).stream().map(this::mapToDTO).collect(Collectors.toList());
     }

     @Override
     @Transactional(readOnly = true)
     public List<EmployeeDTO> getByAddressZipCode(String zipCode) {
         return repository.findByAddressZipCode(zipCode.trim()).stream().map(this::mapToDTO).collect(Collectors.toList());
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