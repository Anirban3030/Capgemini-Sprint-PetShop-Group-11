package com.capgemini_sprint_petshop_group11.backend.service;

import com.capgemini_sprint_petshop_group11.backend.dto.CustomerDTO;
import com.capgemini_sprint_petshop_group11.backend.entity.Customer;
import com.capgemini_sprint_petshop_group11.backend.repository.CustomerRepository;
import com.capgemini_sprint_petshop_group11.backend.repository.TransactionRepository;
import com.capgemini_sprint_petshop_group11.backend.dto.TransactionDTO;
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
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repository;
    private final TransactionRepository transactionRepository;
    private final AddressRepository addressRepository;

    @Override
    public List<CustomerDTO> getAll() {
        return repository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public CustomerDTO getById(Long id) {
        Customer entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
        return mapToDTO(entity);
    }

    @Override
    public CustomerDTO create(CustomerDTO dto) {
        Customer entity = new Customer();
        BeanUtils.copyProperties(dto, entity);
        if (dto.getAddress() != null) {
            Address address = new Address();
            BeanUtils.copyProperties(dto.getAddress(), address);
            entity.setAddress(addressRepository.save(address));
        }
        return mapToDTO(repository.save(entity));
    }

    @Override
    public CustomerDTO update(Long id, CustomerDTO dto) {
        Customer entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
        BeanUtils.copyProperties(dto, entity, "customerId");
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
    public CustomerDTO patch(Long id, Map<String, Object> fields) {
        Customer entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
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
            }
        });
        return mapToDTO(repository.save(entity));
    }

    @Override
    public List<TransactionDTO> getCustomerTransactions(Long id) {
        getById(id);
        return transactionRepository.findByCustomerCustomerId(id).stream()
                .map(t -> {
                    TransactionDTO dto = new TransactionDTO();
                    BeanUtils.copyProperties(t, dto);
                    return dto;
                }).collect(Collectors.toList());
    }

    @Override
    public List<CustomerDTO> getByFirstName(String firstName) {
        return repository.findByFirstName(firstName).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<CustomerDTO> getByLastName(String lastName) {
        return repository.findByLastName(lastName).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<CustomerDTO> getByEmail(String email) {
        return repository.findByEmail(email).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<CustomerDTO> getByPhoneNumber(String phoneNumber) {
        return repository.findByPhoneNumber(phoneNumber).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public Page<CustomerDTO> getPaginated(int page, int size, String sortField, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortField).descending() : Sort.by(sortField).ascending();
        return repository.findAll(PageRequest.of(page, size, sort)).map(this::mapToDTO);
    }

    private CustomerDTO mapToDTO(Customer entity) {
        CustomerDTO dto = new CustomerDTO();
        BeanUtils.copyProperties(entity, dto);
        if (entity.getAddress() != null) {
            AddressDTO addrDto = new AddressDTO();
            BeanUtils.copyProperties(entity.getAddress(), addrDto);
            dto.setAddress(addrDto);
        }
        dto.setTransactions(transactionRepository.findByCustomerCustomerId(entity.getCustomerId()).stream()
                .map(t -> {
                    TransactionDTO tdto = new TransactionDTO();
                    BeanUtils.copyProperties(t, tdto);
                    return tdto;
                }).collect(Collectors.toList()));
        return dto;
    }
}