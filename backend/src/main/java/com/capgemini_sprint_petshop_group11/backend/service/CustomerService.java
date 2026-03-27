package com.capgemini_sprint_petshop_group11.backend.service;

import com.capgemini_sprint_petshop_group11.backend.dto.CustomerDTO;
import com.capgemini_sprint_petshop_group11.backend.dto.TransactionDTO;

import java.util.List;

public interface CustomerService {
    List<CustomerDTO> getAll();

    CustomerDTO getById(Long id);

    CustomerDTO create(CustomerDTO dto);

    CustomerDTO update(Long id, CustomerDTO dto);

    void delete(Long id);

    List<TransactionDTO> getCustomerTransactions(Long id);
}
