package com.capgemini_sprint_petshop_group11.controller;

import com.capgemini_sprint_petshop_group11.backend.controller.EmployeeController;
import com.capgemini_sprint_petshop_group11.backend.dto.EmployeeDTO;
import com.capgemini_sprint_petshop_group11.backend.service.EmployeeService;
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
public class EmployeeControllerTest {

    private MockMvc mockMvc;
    @Mock
    private EmployeeService service;
    @InjectMocks
    private EmployeeController controller;

    @BeforeEach
    void setUp() {
        LocalValidatorFactoryBean validator = new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();
        mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setValidator(validator)
                .build();
    }

    private EmployeeDTO sample() {
        EmployeeDTO e = new EmployeeDTO();
        e.setEmployeeId(1L);
        e.setFirstName("John");
        e.setLastName("Doe");
        e.setPosition("Manager");
        e.setEmail("john@test.com");
        e.setPhoneNumber("1234567890");
        return e;
    }

    // Reusable valid JSON body matching all @NotBlank constraints:
    // firstName, lastName, position, email are mandatory
    // phoneNumber is optional but must match pattern if provided
    private static final String VALID_JSON = "{\"firstName\":\"John\"," +
            "\"lastName\":\"Doe\"," +
            "\"position\":\"Manager\"," +
            "\"email\":\"john@test.com\"," +
            "\"phoneNumber\":\"1234567890\"}";

    @Test
    void getAll() throws Exception {
        when(service.getAll()).thenReturn(List.of(sample()));
        mockMvc.perform(get("/employees")).andExpect(status().isOk())
                .andExpect(jsonPath("$[0].firstName").value("John"));
    }

    @Test
    void getById() throws Exception {
        when(service.getById(1L)).thenReturn(sample());
        mockMvc.perform(get("/employees/1")).andExpect(status().isOk());
    }

    @Test
    void create() throws Exception {
        when(service.create(any())).thenReturn(sample());
        mockMvc.perform(post("/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content(VALID_JSON))
                .andExpect(status().isCreated());
    }

    @Test
    void update() throws Exception {
        when(service.update(eq(1L), any())).thenReturn(sample());
        mockMvc.perform(put("/employees/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(VALID_JSON))
                .andExpect(status().isOk());
    }

    @Test
    void patchEmployee() throws Exception {
        when(service.patch(eq(1L), any())).thenReturn(sample());
        mockMvc.perform(patch("/employees/1").contentType(MediaType.APPLICATION_JSON)
                .content("{\"firstName\":\"Jane\"}"))
                .andExpect(status().isOk());
    }

    @Test
    void searchFirstName() throws Exception {
        when(service.getByFirstName("John")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/employees/search/firstName").param("firstName", "John"))
                .andExpect(status().isOk());
    }

    @Test
    void searchLastName() throws Exception {
        when(service.getByLastName("Doe")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/employees/search/lastName").param("lastName", "Doe"))
                .andExpect(status().isOk());
    }

    @Test
    void searchEmail() throws Exception {
        when(service.getByEmail("john@test.com")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/employees/search/email").param("email", "john@test.com"))
                .andExpect(status().isOk());
    }

    @Test
    void searchPhoneNumber() throws Exception {
        when(service.getByPhoneNumber("1234567890")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/employees/search/phone").param("phoneNumber", "1234567890"))
                .andExpect(status().isOk());
    }

    @Test
    void searchByAddressStreet() throws Exception {
        when(service.getByAddressStreet("Main St")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/employees/search/address/street").param("street", "Main St"))
                .andExpect(status().isOk());
    }

    @Test
    void searchByAddressCity() throws Exception {
        when(service.getByAddressCity("Springfield")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/employees/search/address/city").param("city", "Springfield"))
                .andExpect(status().isOk());
    }

    @Test
    void searchByAddressState() throws Exception {
        when(service.getByAddressState("IL")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/employees/search/address/state").param("state", "IL"))
                .andExpect(status().isOk());
    }

    @Test
    void searchByAddressZipCode() throws Exception {
        when(service.getByAddressZipCode("62704")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/employees/search/address/zipcode").param("zipCode", "62704"))
                .andExpect(status().isOk());
    }
}