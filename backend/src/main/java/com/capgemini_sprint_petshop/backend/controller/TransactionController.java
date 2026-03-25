package com.capgemini_sprint_petshop.backend.controller;

import com.capgemini_sprint_petshop.backend.dto.TransactionDTO;
import com.petshop.backend.dto.TransactionDto;
import com.petshop.backend.entity.Transaction;
import com.petshop.backend.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @GetMapping("/all-trans")
    public List<Transaction> getAllTransactions() {
        return transactionService.getAllTransactions();
    }

    @GetMapping("/get-trans/{id}")
    public Transaction getTransactionById(@PathVariable Long id) {
        return transactionService.getTransactionById(id);
    }

    @PostMapping("/add-trans")
    @ResponseStatus(HttpStatus.CREATED)
    public Transaction addTransaction(@Valid @RequestBody TransactionDTO transactionDto) {
        return transactionService.addTransaction(transactionDto);
    }

    @PutMapping("/update-trans/{id}")
    public Transaction updateTransaction(@PathVariable Long id, @Valid @RequestBody TransactionDTO transactionDto) {
        return transactionService.updateTransaction(id, transactionDto);
    }

    @DeleteMapping("/delete-trans/{id}")
    public String deleteTransaction(@PathVariable Long id) {
        return transactionService.deleteTransaction(id);
    }
}
