package com.capgemini_sprint_petshop.backend.service;

import com.capgemini_sprint_petshop.backend.dto.TransactionDTO;
import com.capgemini_sprint_petshop.backend.entity.Transaction;
import com.capgemini_sprint_petshop.backend.exception.TransactionNotFoundException;
import com.capgemini_sprint_petshop.backend.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionServiceImp implements TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private PetRepository petRepository;

    @Override
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    @Override
    public Transaction getTransactionById(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new TransactionNotFoundException(
                        "Transaction not found with ID: " + id));
    }

    @Override
    public Transaction addTransaction(TransactionDTO transactionDto) {
        Customer customer = customerRepository.findById(transactionDto.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException(
                        "Customer not found with ID: " + transactionDto.getCustomerId()));

        Pet pet = petRepository.findById(transactionDto.getPetId())
                .orElseThrow(() -> new PetNotFoundException(
                        "Pet not found with ID: " + transactionDto.getPetId()));

        Transaction transaction = Transaction.builder()
                .customer(customer)
                .pet(pet)
                .transactionDate(transactionDto.getTransactionDate())
                .amount(transactionDto.getAmount())
                .transactionStatus(transactionDto.getTransactionStatus())
                .build();

        return transactionRepository.save(transaction);
    }

    @Override
    public Transaction updateTransaction(Long id, TransactionDTO transactionDto) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new TransactionNotFoundException(
                        "Transaction not found with ID: " + id));

        Customer customer = customerRepository.findById(transactionDto.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException(
                        "Customer not found with ID: " + transactionDto.getCustomerId()));

        Pet pet = petRepository.findById(transactionDto.getPetId())
                .orElseThrow(() -> new PetNotFoundException(
                        "Pet not found with ID: " + transactionDto.getPetId()));

        transaction.setCustomer(customer);
        transaction.setPet(pet);
        transaction.setTransactionDate(transactionDto.getTransactionDate());
        transaction.setAmount(transactionDto.getAmount());
        transaction.setTransactionStatus(transactionDto.getTransactionStatus());

        return transactionRepository.save(transaction);
    }

    @Override
    public String deleteTransaction(Long id) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new TransactionNotFoundException(
                        "Transaction not found with ID: " + id));

        transactionRepository.delete(transaction);
        return "Transaction deleted successfully with ID: " + id;
    }
}