package com.capgemini_sprint_petshop_group11.backend.repository;

import com.capgemini_sprint_petshop_group11.backend.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByCustomerCustomerId(Long customerId);
}
