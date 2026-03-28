package com.capgemini_sprint_petshop_group11.backend;

import com.capgemini_sprint_petshop_group11.backend.controller.TransactionController;
import com.capgemini_sprint_petshop_group11.backend.dto.TransactionDTO;
import com.capgemini_sprint_petshop_group11.backend.service.TransactionService;
import com.capgemini_sprint_petshop_group11.backend.service.CustomerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.*;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
public class TransactionControllerTest {

    private MockMvc mockMvc;
    @Mock private TransactionService transactionService;
    @Mock private CustomerService customerService;
    @InjectMocks private TransactionController controller;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    private TransactionDTO sample() {
        TransactionDTO t = new TransactionDTO();
        t.setTransactionId(1L);
        t.setCustomerId(1L);
        t.setPetId(1L);
        t.setTransactionStatus("COMPLETED");
        return t;
    }

    @Test
    void getAll() throws Exception {
        when(transactionService.getAll()).thenReturn(List.of(sample()));
        mockMvc.perform(get("/transactions")).andExpect(status().isOk());
    }

    @Test
    void getById() throws Exception {
        when(transactionService.getById(1L)).thenReturn(sample());
        mockMvc.perform(get("/transactions/1")).andExpect(status().isOk());
    }

    @Test
    void create() throws Exception {
        when(transactionService.create(any())).thenReturn(sample());
        mockMvc.perform(post("/transactions").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"customerId\":1,\"petId\":1,\"transactionStatus\":\"COMPLETED\"}"))
                .andExpect(status().isCreated());
    }

    @Test
    void patchTransaction() throws Exception {
        when(transactionService.patch(eq(1L), any())).thenReturn(sample());
        mockMvc.perform(patch("/transactions/1").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"transactionStatus\":\"CANCELLED\"}"))
                .andExpect(status().isOk());
    }

    @Test
    void searchByStatus() throws Exception {
        when(transactionService.getByStatus("COMPLETED")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/transactions/search/status").param("status", "COMPLETED"))
                .andExpect(status().isOk());
    }

    @Test
    void searchByProduct() throws Exception {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("productName", "Buddy");
        when(transactionService.getCustomersByProductName("Buddy")).thenReturn(List.of(result));
        mockMvc.perform(get("/transactions/search/by-product").param("name", "Buddy"))
                .andExpect(status().isOk());
    }

    @Test
    void searchByCustomer() throws Exception {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("customerName", "Alice");
        when(transactionService.getProductsByCustomerName("Alice")).thenReturn(List.of(result));
        mockMvc.perform(get("/transactions/search/by-customer").param("name", "Alice"))
                .andExpect(status().isOk());
    }
}

