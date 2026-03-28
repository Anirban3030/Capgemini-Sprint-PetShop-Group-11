package com.capgemini_sprint_petshop_group11.backend;

import com.capgemini_sprint_petshop_group11.backend.controller.CustomerController;
import com.capgemini_sprint_petshop_group11.backend.dto.CustomerDTO;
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

import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
public class CustomerControllerTest {

    private MockMvc mockMvc;
    @Mock private CustomerService service;
    @InjectMocks private CustomerController controller;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    private CustomerDTO sample() {
        CustomerDTO c = new CustomerDTO();
        c.setCustomerId(1L);
        c.setFirstName("Alice");
        c.setLastName("Smith");
        c.setEmail("alice@test.com");
        return c;
    }

    @Test
    void getAll() throws Exception {
        when(service.getAll()).thenReturn(List.of(sample()));
        mockMvc.perform(get("/customers")).andExpect(status().isOk())
                .andExpect(jsonPath("$[0].firstName").value("Alice"));
    }

    @Test
    void getById() throws Exception {
        when(service.getById(1L)).thenReturn(sample());
        mockMvc.perform(get("/customers/1")).andExpect(status().isOk());
    }

    @Test
    void create() throws Exception {
        when(service.create(any())).thenReturn(sample());
        mockMvc.perform(post("/customers").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"firstName\":\"Alice\",\"lastName\":\"Smith\",\"email\":\"alice@test.com\"}"))
                .andExpect(status().isCreated());
    }

    @Test
    void update() throws Exception {
        when(service.update(eq(1L), any())).thenReturn(sample());
        mockMvc.perform(put("/customers/1").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"firstName\":\"Alice\",\"lastName\":\"Smith\",\"email\":\"alice@test.com\"}"))
                .andExpect(status().isOk());
    }

    @Test
    void patchCustomer() throws Exception {
        when(service.patch(eq(1L), any())).thenReturn(sample());
        mockMvc.perform(patch("/customers/1").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"firstName\":\"Bob\"}"))
                .andExpect(status().isOk());
    }

    @Test
    void searchFirstName() throws Exception {
        when(service.getByFirstName("Alice")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/customers/search/firstName").param("name", "Alice"))
                .andExpect(status().isOk());
    }
}

