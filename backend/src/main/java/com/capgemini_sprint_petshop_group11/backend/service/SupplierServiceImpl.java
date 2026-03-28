package com.capgemini_sprint_petshop_group11.backend.service;

import com.capgemini_sprint_petshop_group11.backend.exception.ResourceNotFoundException;

import com.capgemini_sprint_petshop_group11.backend.dto.SupplierDTO;
import com.capgemini_sprint_petshop_group11.backend.entity.Supplier;
import com.capgemini_sprint_petshop_group11.backend.repository.SupplierRepository;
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
public class SupplierServiceImpl implements SupplierService {

    private final SupplierRepository repository;
    private final AddressRepository addressRepository;

    @Override
    public List<SupplierDTO> getAll() {
        return repository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public SupplierDTO getById(Long id) {
        Supplier entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier not found with id: " + id));
        return mapToDTO(entity);
    }

    @Override
    public SupplierDTO create(SupplierDTO dto) {
        Supplier entity = new Supplier();
        BeanUtils.copyProperties(dto, entity);
        if (dto.getAddress() != null) {
            Address address = new Address();
            BeanUtils.copyProperties(dto.getAddress(), address);
            entity.setAddress(addressRepository.save(address));
        }
        return mapToDTO(repository.save(entity));
    }

    @Override
    public SupplierDTO update(Long id, SupplierDTO dto) {
        Supplier entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier not found with id: " + id));
        BeanUtils.copyProperties(dto, entity, "supplierId");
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
    public SupplierDTO patch(Long id, Map<String, Object> fields) {
        Supplier entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier not found with id: " + id));
        fields.forEach((key, value) -> {
            switch (key) {
                case "name":
                    entity.setName((String) value);
                    break;
                case "contactPerson":
                    entity.setContactPerson((String) value);
                    break;
                case "phoneNumber":
                    entity.setPhoneNumber((String) value);
                    break;
                case "email":
                    entity.setEmail((String) value);
                    break;
            }
        });
        return mapToDTO(repository.save(entity));
    }

    @Override
    public List<SupplierDTO> getByName(String name) {
        return repository.findByName(name).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<SupplierDTO> getByContactPerson(String contactPerson) {
        return repository.findByContactPerson(contactPerson).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<SupplierDTO> getByPhoneNumber(String phoneNumber) {
        return repository.findByPhoneNumber(phoneNumber).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<SupplierDTO> getByEmail(String email) {
        return repository.findByEmail(email).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public Page<SupplierDTO> getPaginated(int page, int size, String sortField, String sortDir, String filterField,
            String filterOp, String filterValue) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortField).descending() : Sort.by(sortField).ascending();
        if (filterField != null && !filterField.isBlank() && filterValue != null && !filterValue.isBlank()) {
            org.springframework.data.jpa.domain.Specification<Supplier> spec = new com.capgemini_sprint_petshop_group11.backend.repository.GenericSpecification<Supplier>(
                    filterField, filterOp, filterValue);
            return repository.findAll(spec, PageRequest.of(page, size, sort)).map(this::mapToDTO);
        }
        return repository.findAll(PageRequest.of(page, size, sort)).map(this::mapToDTO);
    }

    private SupplierDTO mapToDTO(Supplier entity) {
        SupplierDTO dto = new SupplierDTO();
        BeanUtils.copyProperties(entity, dto);
        if (entity.getAddress() != null) {
            AddressDTO addrDto = new AddressDTO();
            BeanUtils.copyProperties(entity.getAddress(), addrDto);
            dto.setAddress(addrDto);
        }
        return dto;
    }
}
