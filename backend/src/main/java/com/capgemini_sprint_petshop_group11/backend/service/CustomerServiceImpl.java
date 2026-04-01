package com.capgemini_sprint_petshop_group11.backend.service;

import com.capgemini_sprint_petshop_group11.backend.dto.AddressDTO;
import com.capgemini_sprint_petshop_group11.backend.dto.CustomerDTO;
import com.capgemini_sprint_petshop_group11.backend.dto.TransactionDTO;
import com.capgemini_sprint_petshop_group11.backend.entity.Customer;
import com.capgemini_sprint_petshop_group11.backend.entity.Address;
import com.capgemini_sprint_petshop_group11.backend.exception.CustomerNotFoundException;
import com.capgemini_sprint_petshop_group11.backend.repository.AddressRepository;
import com.capgemini_sprint_petshop_group11.backend.repository.CustomerRepository;
import com.capgemini_sprint_petshop_group11.backend.repository.TransactionRepository;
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
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repository;
    private final TransactionRepository transactionRepository;
    private final AddressRepository addressRepository;

    @Override
    @Transactional(readOnly = true)
    public List<CustomerDTO> getAll() {
        return repository.findAll().stream().map(entity -> mapToDTO(entity, false)).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public CustomerDTO getById(Long id) {
        return mapToDTO(findCustomerOrThrow(id), true);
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
        return mapToDTO(repository.save(entity), false);
    }

    @Override
    public CustomerDTO update(Long id, CustomerDTO dto) {
        Customer entity = findCustomerOrThrow(id);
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
        return mapToDTO(repository.save(entity), false);
    }

    @Override
    public CustomerDTO patch(Long id, Map<String, Object> fields) {
        Customer entity = findCustomerOrThrow(id);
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
        return mapToDTO(repository.save(entity), false);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TransactionDTO> getCustomerTransactions(Long id) {
        findCustomerOrThrow(id);
        return transactionRepository.findByCustomerCustomerId(id).stream()
                .map(this::mapToTransactionDTO)
                .collect(Collectors.toList());
    }

     @Override
     @Transactional(readOnly = true)
     public List<CustomerDTO> getByFirstName(String firstName) {
         return repository.findByFirstName(firstName.trim()).stream().map(entity -> mapToDTO(entity, false)).collect(Collectors.toList());
     }

     @Override
     @Transactional(readOnly = true)
     public List<CustomerDTO> getByLastName(String lastName) {
         return repository.findByLastName(lastName.trim()).stream().map(entity -> mapToDTO(entity, false)).collect(Collectors.toList());
     }

     @Override
     @Transactional(readOnly = true)
     public List<CustomerDTO> getByEmail(String email) {
         return repository.findByEmail(email.trim()).stream().map(entity -> mapToDTO(entity, false)).collect(Collectors.toList());
     }

     @Override
     @Transactional(readOnly = true)
     public List<CustomerDTO> getByPhoneNumber(String phoneNumber) {
         return repository.findByPhoneNumber(phoneNumber.trim()).stream().map(entity -> mapToDTO(entity, false)).collect(Collectors.toList());
     }


    private CustomerDTO mapToDTO(Customer entity, boolean includeTransactions) {
        CustomerDTO dto = new CustomerDTO();
        BeanUtils.copyProperties(entity, dto);
        if (entity.getAddress() != null) {
            AddressDTO addrDto = new AddressDTO();
            BeanUtils.copyProperties(entity.getAddress(), addrDto);
            dto.setAddress(addrDto);
        }
        if (includeTransactions) {
            dto.setTransactions(transactionRepository.findByCustomerCustomerId(entity.getCustomerId()).stream()
                    .map(this::mapToTransactionDTO)
                    .collect(Collectors.toList()));
        }
        return dto;
    }

    private TransactionDTO mapToTransactionDTO(com.capgemini_sprint_petshop_group11.backend.entity.Transaction transaction) {
        TransactionDTO dto = new TransactionDTO();
        BeanUtils.copyProperties(transaction, dto);
        return dto;
    }

    private Customer findCustomerOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found with id: " + id));
    }
}