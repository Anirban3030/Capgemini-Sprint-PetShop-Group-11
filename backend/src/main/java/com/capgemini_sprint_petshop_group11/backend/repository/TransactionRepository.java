package com.capgemini_sprint_petshop_group11.backend.repository;

import com.capgemini_sprint_petshop_group11.backend.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long>, JpaSpecificationExecutor<Transaction> {
    List<Transaction> findByCustomerCustomerId(Long customerId);

    List<Transaction> findByTransactionStatus(String status);

    List<Transaction> findByPetPetId(Long petId);

    List<Transaction> findByTransactionDate(java.util.Date date);

    List<Transaction> findByPetNameContainingIgnoreCase(String petName);

    List<Transaction> findByCustomerFirstNameContainingIgnoreCaseOrCustomerLastNameContainingIgnoreCase(
            String firstName, String lastName);
}