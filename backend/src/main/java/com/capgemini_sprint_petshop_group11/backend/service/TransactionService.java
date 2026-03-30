package com.capgemini_sprint_petshop_group11.backend.service;

import com.capgemini_sprint_petshop_group11.backend.dto.TransactionDTO;
import java.util.List;
import java.util.Map;
import org.springframework.data.domain.Page;

public interface TransactionService {
    List<TransactionDTO> getAll();

    TransactionDTO getById(Long id);

    TransactionDTO create(TransactionDTO dto);

    TransactionDTO update(Long id, TransactionDTO dto);

    TransactionDTO patch(Long id, Map<String, Object> fields);

    List<TransactionDTO> getByStatus(String status);

    List<TransactionDTO> getByPetId(Long petId);

    List<TransactionDTO> getByDate(java.util.Date date);

    List<Map<String, Object>> getCustomersByProductName(String productName);

    List<Map<String, Object>> getProductsByCustomerName(String customerName);

    Page<TransactionDTO> getPaginated(int page, int size, String sortField, String sortDir,
            String filterField, String filterOp, String filterValue);
}