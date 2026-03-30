package com.capgemini_sprint_petshop_group11.service;

import com.capgemini_sprint_petshop_group11.backend.dto.TransactionDTO;
import com.capgemini_sprint_petshop_group11.backend.entity.Customer;
import com.capgemini_sprint_petshop_group11.backend.entity.Pet;
import com.capgemini_sprint_petshop_group11.backend.entity.Transaction;
import com.capgemini_sprint_petshop_group11.backend.repository.CustomerRepository;
import com.capgemini_sprint_petshop_group11.backend.repository.PetRepository;
import com.capgemini_sprint_petshop_group11.backend.repository.TransactionRepository;
import com.capgemini_sprint_petshop_group11.backend.service.TransactionServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransactionServiceImplTest {

    @Mock
    private TransactionRepository repository;

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private PetRepository petRepository;

    @InjectMocks
    private TransactionServiceImpl service;

    private Transaction transactionEntity;
    private TransactionDTO transactionDTO;
    private Customer customerEntity;
    private Pet petEntity;

    @BeforeEach
    void setUp() {
        customerEntity = new Customer();
        customerEntity.setCustomerId(1L);
        customerEntity.setFirstName("Alice");

        petEntity = new Pet();
        petEntity.setPetId(1L);
        petEntity.setName("Buddy");

        transactionEntity = new Transaction();
        transactionEntity.setTransactionId(1L);
        transactionEntity.setCustomer(customerEntity);
        transactionEntity.setPet(petEntity);
        transactionEntity.setAmount(500.0);
        transactionEntity.setTransactionStatus("COMPLETED");

        transactionDTO = new TransactionDTO();
        transactionDTO.setTransactionId(1L);
        transactionDTO.setCustomerId(1L);
        transactionDTO.setPetId(1L);
        transactionDTO.setAmount(500.0);
        transactionDTO.setTransactionStatus("COMPLETED");
    }

    @Test
    void getAll_ShouldReturnListOfTransactions() {
        when(repository.findAll()).thenReturn(List.of(transactionEntity));

        List<TransactionDTO> result = service.getAll();

        assertThat(result).isNotNull().hasSize(1);
        assertThat(result.get(0).getTransactionStatus()).isEqualTo("COMPLETED");
        verify(repository, times(1)).findAll();
    }

    @Test
    void getById_ShouldReturnTransaction_WhenFound() {
        when(repository.findById(1L)).thenReturn(Optional.of(transactionEntity));

        TransactionDTO result = service.getById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getTransactionId()).isEqualTo(1L);
        assertThat(result.getAmount()).isEqualTo(500.0);
    }

    @Test
    void getById_ShouldThrowException_WhenNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.getById(99L));
        assertThat(ex.getMessage()).contains("Transaction not found");
    }

    @Test
    void create_ShouldSaveAndReturnTransaction() {
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customerEntity));
        when(petRepository.findById(1L)).thenReturn(Optional.of(petEntity));
        when(repository.save(any(Transaction.class))).thenReturn(transactionEntity);

        TransactionDTO result = service.create(transactionDTO);

        assertThat(result).isNotNull();
        assertThat(result.getTransactionStatus()).isEqualTo("COMPLETED");
        verify(repository).save(any(Transaction.class));
    }

    @Test
    void update_ShouldUpdateAndReturnTransaction() {
        TransactionDTO updatedDTO = new TransactionDTO();
        updatedDTO.setAmount(750.0);
        updatedDTO.setTransactionStatus("REFUNDED");
        updatedDTO.setCustomerId(1L);
        updatedDTO.setPetId(1L);

        Transaction updatedEntity = new Transaction();
        updatedEntity.setTransactionId(1L);
        updatedEntity.setAmount(750.0);
        updatedEntity.setTransactionStatus("REFUNDED");
        updatedEntity.setCustomer(customerEntity);
        updatedEntity.setPet(petEntity);

        when(repository.findById(1L)).thenReturn(Optional.of(transactionEntity));
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customerEntity));
        when(petRepository.findById(1L)).thenReturn(Optional.of(petEntity));
        when(repository.save(any(Transaction.class))).thenReturn(updatedEntity);

        TransactionDTO result = service.update(1L, updatedDTO);

        assertThat(result.getTransactionStatus()).isEqualTo("REFUNDED");
        verify(repository).save(any(Transaction.class));
    }

    @Test
    void getByStatus_ShouldReturnMatchingTransactions() {
        when(repository.findByTransactionStatus("COMPLETED")).thenReturn(List.of(transactionEntity));

        List<TransactionDTO> result = service.getByStatus("COMPLETED");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getTransactionStatus()).isEqualTo("COMPLETED");
    }
}
