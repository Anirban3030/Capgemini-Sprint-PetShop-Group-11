package com.capgemini_sprint_petshop_group11.backend.service;

import com.capgemini_sprint_petshop_group11.backend.dto.CustomerDTO;
import com.capgemini_sprint_petshop_group11.backend.dto.TransactionDTO;
import java.util.List;
import java.util.Map;
import org.springframework.data.domain.Page;

public interface CustomerService {
    List<CustomerDTO> getAll();

    CustomerDTO getById(Long id);

    CustomerDTO create(CustomerDTO dto);

    CustomerDTO update(Long id, CustomerDTO dto);

    CustomerDTO patch(Long id, Map<String, Object> fields);

    List<TransactionDTO> getCustomerTransactions(Long id);

    List<CustomerDTO> getByFirstName(String firstName);

    List<CustomerDTO> getByLastName(String lastName);

    List<CustomerDTO> getByEmail(String email);

    List<CustomerDTO> getByPhoneNumber(String phoneNumber);

    Page<CustomerDTO> getPaginated(int page, int size, String sortField, String sortDir);
}