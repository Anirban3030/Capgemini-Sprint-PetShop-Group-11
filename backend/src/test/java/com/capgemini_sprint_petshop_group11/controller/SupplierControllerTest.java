package com.capgemini_sprint_petshop_group11.controller;

import com.capgemini_sprint_petshop_group11.backend.controller.SupplierController;
import com.capgemini_sprint_petshop_group11.backend.dto.SupplierDTO;
import com.capgemini_sprint_petshop_group11.backend.service.SupplierService;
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
public class SupplierControllerTest {

    private MockMvc mockMvc;
    @Mock
    private SupplierService service;
    @InjectMocks
    private SupplierController controller;

    // All @NotBlank fields: name, contactPerson, phoneNumber, email
    private static final String VALID_JSON = "{\"name\":\"Pet Supplies Inc\"," +
            "\"contactPerson\":\"Bob\"," +
            "\"phoneNumber\":\"1234567890\"," + // fixed: was missing @NotBlank phoneNumber
            "\"email\":\"bob@petsupplies.com\"}";

    @BeforeEach
    void setUp() {
        LocalValidatorFactoryBean validator = new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();
        mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setValidator(validator)
                .build();
    }

    private SupplierDTO sample() {
        SupplierDTO s = new SupplierDTO();
        s.setSupplierId(1L);
        s.setName("Pet Supplies Inc");
        s.setContactPerson("Bob");
        s.setPhoneNumber("1234567890"); // fixed: was missing
        s.setEmail("bob@petsupplies.com");
        return s;
    }

    @Test
    void getAll() throws Exception {
        when(service.getAll()).thenReturn(List.of(sample()));
        mockMvc.perform(get("/suppliers")).andExpect(status().isOk());
    }

    @Test
    void getById() throws Exception {
        when(service.getById(1L)).thenReturn(sample());
        mockMvc.perform(get("/suppliers/1")).andExpect(status().isOk());
    }

    @Test
    void create() throws Exception {
        when(service.create(any())).thenReturn(sample());
        mockMvc.perform(post("/suppliers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(VALID_JSON))
                .andExpect(status().isCreated());
    }

    @Test
    void update() throws Exception {
        when(service.update(eq(1L), any())).thenReturn(sample());
        mockMvc.perform(put("/suppliers/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(VALID_JSON))
                .andExpect(status().isOk());
    }

    @Test
    void patchSupplier() throws Exception {
        when(service.patch(eq(1L), any())).thenReturn(sample());
        mockMvc.perform(patch("/suppliers/1").contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"New Name\"}"))
                .andExpect(status().isOk());
    }

    @Test
    void searchName() throws Exception {
        when(service.getByName("Pet Supplies Inc")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/suppliers/search/name").param("name", "Pet Supplies Inc"))
                .andExpect(status().isOk());
    }

    @Test
    void searchContactPerson() throws Exception {
        when(service.getByContactPerson("Bob")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/suppliers/search/contactPerson").param("contactPerson", "Bob")) // matches @RequestParam
                                                                                              // contactPerson
                .andExpect(status().isOk());
    }

    @Test
    void searchPhoneNumber() throws Exception {
        when(service.getByPhoneNumber("1234567890")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/suppliers/search/phone").param("phoneNumber", "1234567890")) // matches
                                                                                           // @RequestParam("phoneNumber")
                .andExpect(status().isOk());
    }

    @Test
    void searchEmail() throws Exception {
        when(service.getByEmail("bob@petsupplies.com")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/suppliers/search/email").param("email", "bob@petsupplies.com"))
                .andExpect(status().isOk());
    }
}