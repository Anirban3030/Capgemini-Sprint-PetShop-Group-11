package com.capgemini_sprint_petshop_group11.service;

import com.capgemini_sprint_petshop_group11.backend.dto.CustomerDTO;
import com.capgemini_sprint_petshop_group11.backend.entity.Customer;
import com.capgemini_sprint_petshop_group11.backend.repository.AddressRepository;
import com.capgemini_sprint_petshop_group11.backend.repository.CustomerRepository;
import com.capgemini_sprint_petshop_group11.backend.repository.TransactionRepository;
import com.capgemini_sprint_petshop_group11.backend.service.CustomerServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceImplTest {

    @Mock
    private CustomerRepository repository;

    @Mock
    private TransactionRepository transactionRepository;

    @Mock
    private AddressRepository addressRepository;

    @InjectMocks
    private CustomerServiceImpl service;

    private Customer customerEntity;
    private CustomerDTO customerDTO;

    @BeforeEach
    void setUp() {
        customerEntity = new Customer();
        customerEntity.setCustomerId(1L);
        customerEntity.setFirstName("Alice");
        customerEntity.setLastName("Johnson");
        customerEntity.setEmail("alice@example.com");
        customerEntity.setPhoneNumber("555-9876");

        customerDTO = new CustomerDTO();
        customerDTO.setCustomerId(1L);
        customerDTO.setFirstName("Alice");
        customerDTO.setLastName("Johnson");
        customerDTO.setEmail("alice@example.com");
        customerDTO.setPhoneNumber("555-9876");
    }

    @Test
    void getAll_ShouldReturnListOfCustomers() {
        when(repository.findAll()).thenReturn(List.of(customerEntity));
        // removed: transactionRepository stub — getAll uses includeTransactions=false,
        // never calls it

        List<CustomerDTO> result = service.getAll();

        assertThat(result).isNotNull().hasSize(1);
        assertThat(result.get(0).getFirstName()).isEqualTo("Alice");
        verify(repository, times(1)).findAll();
        verifyNoInteractions(transactionRepository); // confirms no transaction calls in getAll
    }

    @Test
    void getById_ShouldReturnCustomer_WhenFound() {
        when(repository.findById(1L)).thenReturn(Optional.of(customerEntity));
        // getById uses includeTransactions=true, so this stub IS needed
        when(transactionRepository.findByCustomerCustomerId(1L)).thenReturn(Collections.emptyList());

        CustomerDTO result = service.getById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getCustomerId()).isEqualTo(1L);
        assertThat(result.getEmail()).isEqualTo("alice@example.com");
        verify(transactionRepository).findByCustomerCustomerId(1L);
    }

    @Test
    void getById_ShouldThrowException_WhenNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.getById(99L));
        assertThat(ex.getMessage()).contains("Customer not found");
    }

    @Test
    void create_ShouldSaveAndReturnCustomer() {
        when(repository.save(any(Customer.class))).thenReturn(customerEntity);
        // removed: transactionRepository stub — create uses includeTransactions=false,
        // never calls it

        CustomerDTO result = service.create(customerDTO);

        assertThat(result).isNotNull();
        assertThat(result.getFirstName()).isEqualTo("Alice");
        verify(repository).save(any(Customer.class));
        verifyNoInteractions(transactionRepository);
    }

    @Test
    void update_ShouldUpdateAndReturnCustomer() {
        CustomerDTO updatedDTO = new CustomerDTO();
        updatedDTO.setFirstName("Bob");
        updatedDTO.setLastName("Smith");
        updatedDTO.setEmail("bob@example.com");

        Customer updatedEntity = new Customer();
        updatedEntity.setCustomerId(1L);
        updatedEntity.setFirstName("Bob");
        updatedEntity.setLastName("Smith");
        updatedEntity.setEmail("bob@example.com");

        when(repository.findById(1L)).thenReturn(Optional.of(customerEntity));
        when(repository.save(any(Customer.class))).thenReturn(updatedEntity);
        // removed: transactionRepository stub — update uses includeTransactions=false,
        // never calls it

        CustomerDTO result = service.update(1L, updatedDTO);

        assertThat(result.getFirstName()).isEqualTo("Bob");
        verify(repository).findById(1L);
        verify(repository).save(any(Customer.class));
        verifyNoInteractions(transactionRepository);
    }

    @Test
    void getByFirstName_ShouldReturnMatchingCustomers() {
        when(repository.findByFirstName("Alice")).thenReturn(List.of(customerEntity));
        // removed: transactionRepository stub — uses includeTransactions=false

        List<CustomerDTO> result = service.getByFirstName("Alice");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getFirstName()).isEqualTo("Alice");
        verifyNoInteractions(transactionRepository);
    }

    @Test
    void getByEmail_ShouldReturnMatchingCustomers() {
        when(repository.findByEmail("alice@example.com")).thenReturn(List.of(customerEntity));
        // removed: transactionRepository stub — uses includeTransactions=false

        List<CustomerDTO> result = service.getByEmail("alice@example.com");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getEmail()).isEqualTo("alice@example.com");
        verifyNoInteractions(transactionRepository);
    }

    @Test
    void getCustomerTransactions_ShouldReturnTransactions() {
        when(repository.findById(1L)).thenReturn(Optional.of(customerEntity));
        when(transactionRepository.findByCustomerCustomerId(1L)).thenReturn(Collections.emptyList());

        List<?> result = service.getCustomerTransactions(1L);

        assertThat(result).isNotNull().isEmpty();
        verify(transactionRepository).findByCustomerCustomerId(1L);
    }

    @Test
    void getByLastName_ShouldReturnMatchingCustomers() {
        when(repository.findByLastName("Johnson")).thenReturn(List.of(customerEntity));

        List<CustomerDTO> result = service.getByLastName("Johnson");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getLastName()).isEqualTo("Johnson");
        verifyNoInteractions(transactionRepository);
    }

    @Test
    void getByPhoneNumber_ShouldReturnMatchingCustomers() {
        when(repository.findByPhoneNumber("555-9876")).thenReturn(List.of(customerEntity));

        List<CustomerDTO> result = service.getByPhoneNumber("555-9876");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getPhoneNumber()).isEqualTo("555-9876");
        verifyNoInteractions(transactionRepository);
    }
}