package com.capgemini_sprint_petshop_group11.backend.service;

import com.capgemini_sprint_petshop_group11.backend.dto.TransactionDTO;
import java.util.List;
import java.util.Map;

public interface TransactionService {
    List<TransactionDTO> getAll();

    TransactionDTO getById(Long id);

    TransactionDTO create(TransactionDTO dto);

    TransactionDTO update(Long id, TransactionDTO dto);

    TransactionDTO patch(Long id, Map<String, Object> fields);

    List<TransactionDTO> getByStatus(String status);

    List<TransactionDTO> getByCustomerId(Long customerId);

    List<TransactionDTO> getByPetId(Long petId);

    List<TransactionDTO> getByDate(java.util.Date date);

    List<Map<String, Object>> getCustomersByProductName(String productName);

    List<Map<String, Object>> getProductsByCustomerName(String customerName);

}