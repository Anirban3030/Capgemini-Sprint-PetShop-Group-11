package com.capgemini_sprint_petshop.backend.service;

import com.capgemini_sprint_petshop.backend.dto.TransactionDTO;
import com.capgemini_sprint_petshop.backend.entity.Transaction;

import java.util.List;

public interface TransactionService {

    List<Transaction> getAllTransactions();

    Transaction getTransactionById(Long id);

    Transaction addTransaction(TransactionDTO transactionDto);

    Transaction updateTransaction(Long id, TransactionDTO transactionDto);

    String deleteTransaction(Long id);
}
