package com.capgemini_sprint_petshop.backend.repository;

import com.capgemini_sprint_petshop.backend.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
