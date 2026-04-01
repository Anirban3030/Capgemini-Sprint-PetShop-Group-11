package com.capgemini_sprint_petshop_group11.controller;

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
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
public class CustomerControllerTest {

    private MockMvc mockMvc;
    @Mock
    private CustomerService service;
    @InjectMocks
    private CustomerController controller;

    @BeforeEach
    void setUp() {
        LocalValidatorFactoryBean validator = new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();
        mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setValidator(validator)
                .build();
    }

    private CustomerDTO sample() {
        CustomerDTO c = new CustomerDTO();
        c.setCustomerId(1L);
        c.setFirstName("Alice");
        c.setLastName("Smith");
        c.setEmail("alice@test.com");
        c.setPhoneNumber("1234567890");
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
                .content(
                        "{\"firstName\":\"Alice\",\"lastName\":\"Smith\",\"email\":\"alice@test.com\",\"phoneNumber\":\"1234567890\"}"))
                .andExpect(status().isCreated());
    }

    @Test
    void update() throws Exception {
        when(service.update(eq(1L), any())).thenReturn(sample());
        mockMvc.perform(put("/customers/1").contentType(MediaType.APPLICATION_JSON)
                .content(
                        "{\"firstName\":\"Alice\",\"lastName\":\"Smith\",\"email\":\"alice@test.com\",\"phoneNumber\":\"1234567890\"}"))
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
        mockMvc.perform(get("/customers/search/firstName").param("firstName", "Alice"))
                .andExpect(status().isOk());
    }

    @Test
    void searchLastName() throws Exception {
        when(service.getByLastName("Smith")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/customers/search/lastName").param("lastName", "Smith"))
                .andExpect(status().isOk());
    }

    @Test
    void searchEmail() throws Exception {
        when(service.getByEmail("alice@test.com")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/customers/search/email").param("email", "alice@test.com"))
                .andExpect(status().isOk());
    }

    @Test
    void searchPhoneNumber() throws Exception {
        when(service.getByPhoneNumber("1234567890")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/customers/search/phone").param("phoneNumber", "1234567890"))
                .andExpect(status().isOk());
    }
}