package com.capgemini_sprint_petshop_group11.backend.service;

import com.capgemini_sprint_petshop_group11.backend.dto.TransactionDTO;
import com.capgemini_sprint_petshop_group11.backend.entity.Transaction;
import com.capgemini_sprint_petshop_group11.backend.repository.TransactionRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import com.capgemini_sprint_petshop_group11.backend.repository.CustomerRepository;
import com.capgemini_sprint_petshop_group11.backend.repository.PetRepository;

@Service
@Transactional
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository repository;
    private final CustomerRepository customerRepository;
    private final PetRepository petRepository;

    @Override
    public List<TransactionDTO> getAll() {
        return repository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public TransactionDTO getById(Long id) {
        Transaction entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found with id: " + id));
        return mapToDTO(entity);
    }

    @Override
    public TransactionDTO create(TransactionDTO dto) {
        Transaction entity = new Transaction();
        BeanUtils.copyProperties(dto, entity);
        if (dto.getCustomerId() != null) {
            entity.setCustomer(customerRepository.findById(dto.getCustomerId()).orElse(null));
        }
        if (dto.getPetId() != null) {
            entity.setPet(petRepository.findById(dto.getPetId()).orElse(null));
        }
        return mapToDTO(repository.save(entity));
    }

    @Override
    public TransactionDTO update(Long id, TransactionDTO dto) {
        Transaction entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found with id: " + id));
        BeanUtils.copyProperties(dto, entity, "transactionId");
        if (dto.getCustomerId() != null) {
            entity.setCustomer(customerRepository.findById(dto.getCustomerId()).orElse(null));
        } else {
            entity.setCustomer(null);
        }
        if (dto.getPetId() != null) {
            entity.setPet(petRepository.findById(dto.getPetId()).orElse(null));
        } else {
            entity.setPet(null);
        }
        return mapToDTO(repository.save(entity));
    }

    @Override
    public TransactionDTO patch(Long id, Map<String, Object> fields) {
        Transaction entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found with id: " + id));
        fields.forEach((key, value) -> {
            switch (key) {
                case "transactionStatus":
                    entity.setTransactionStatus((String) value);
                    break;
                case "amount":
                    entity.setAmount(value instanceof Double ? (Double) value : Double.parseDouble(value.toString()));
                    break;
            }
        });
        return mapToDTO(repository.save(entity));
    }

    @Override
    public List<TransactionDTO> getByStatus(String status) {
        return repository.findByTransactionStatus(status).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<TransactionDTO> getByPetId(Long petId) {
        return repository.findByPetPetId(petId).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<TransactionDTO> getByDate(java.util.Date date) {
        return repository.findByTransactionDate(date).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<Map<String, Object>> getCustomersByProductName(String productName) {
        return repository.findByPetNameContainingIgnoreCase(productName).stream().map(t -> {
            Map<String, Object> result = new LinkedHashMap<>();
            if (t.getCustomer() != null) {
                result.put("customerId", t.getCustomer().getCustomerId());
                result.put("customerFirstName", t.getCustomer().getFirstName());
                result.put("customerLastName", t.getCustomer().getLastName());
                result.put("customerEmail", t.getCustomer().getEmail());
            }
            if (t.getPet() != null) {
                result.put("productName", t.getPet().getName());
                result.put("productBreed", t.getPet().getBreed());
                result.put("productPrice", t.getPet().getPrice());
            }
            result.put("transactionId", t.getTransactionId());
            result.put("transactionDate", t.getTransactionDate());
            result.put("amount", t.getAmount());
            result.put("status", t.getTransactionStatus());
            return result;
        }).collect(Collectors.toList());
    }

    @Override
    public List<Map<String, Object>> getProductsByCustomerName(String customerName) {
        return repository
                .findByCustomerFirstNameContainingIgnoreCaseOrCustomerLastNameContainingIgnoreCase(customerName,
                        customerName)
                .stream().map(t -> {
                    Map<String, Object> result = new LinkedHashMap<>();
                    if (t.getPet() != null) {
                        result.put("productId", t.getPet().getPetId());
                        result.put("productName", t.getPet().getName());
                        result.put("productBreed", t.getPet().getBreed());
                        result.put("productPrice", t.getPet().getPrice());
                    }
                    if (t.getCustomer() != null) {
                        result.put("customerName",
                                t.getCustomer().getFirstName() + " " + t.getCustomer().getLastName());
                    }
                    result.put("transactionId", t.getTransactionId());
                    result.put("transactionDate", t.getTransactionDate());
                    result.put("amount", t.getAmount());
                    result.put("status", t.getTransactionStatus());
                    return result;
                }).collect(Collectors.toList());
    }

    @Override
    public Page<TransactionDTO> getPaginated(int page, int size, String sortField, String sortDir,
            String filterField, String filterOp, String filterValue) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortField).descending() : Sort.by(sortField).ascending();
        if (filterField != null && !filterField.isBlank() && filterValue != null && !filterValue.isBlank()) {
            org.springframework.data.jpa.domain.Specification<Transaction> spec = new com.capgemini_sprint_petshop_group11.backend.repository.GenericSpecification<Transaction>(
                    filterField, filterOp, filterValue);
            return repository.findAll(spec, PageRequest.of(page, size, sort)).map(this::mapToDTO);
        }
        return repository.findAll(PageRequest.of(page, size, sort)).map(this::mapToDTO);
    }

    private TransactionDTO mapToDTO(Transaction entity) {
        TransactionDTO dto = new TransactionDTO();
        BeanUtils.copyProperties(entity, dto);
        if (entity.getCustomer() != null) {
            dto.setCustomerId(entity.getCustomer().getCustomerId());
        }
        if (entity.getPet() != null) {
            dto.setPetId(entity.getPet().getPetId());
        }
        return dto;
    }
}