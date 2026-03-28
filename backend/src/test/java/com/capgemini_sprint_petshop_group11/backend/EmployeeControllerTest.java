package com.capgemini_sprint_petshop_group11.backend;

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
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    private EmployeeDTO sample() {
        EmployeeDTO e = new EmployeeDTO();
        e.setEmployeeId(1L);
        e.setFirstName("John");
        e.setLastName("Doe");
        e.setEmail("john@test.com");
        return e;
    }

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

    @SuppressWarnings("null")
    @Test
    void create() throws Exception {
        when(service.create(any())).thenReturn(sample());
        mockMvc.perform(post("/employees").contentType(MediaType.APPLICATION_JSON)
                .content("{\"firstName\":\"John\",\"lastName\":\"Doe\",\"email\":\"john@test.com\"}"))
                .andExpect(status().isCreated());
    }

    @SuppressWarnings("null")
    @Test
    void update() throws Exception {
        when(service.update(eq(1L), any())).thenReturn(sample());
        mockMvc.perform(put("/employees/1").contentType(MediaType.APPLICATION_JSON)
                .content("{\"firstName\":\"John\",\"lastName\":\"Doe\",\"email\":\"john@test.com\"}"))
                .andExpect(status().isOk());
    }

    @SuppressWarnings("null")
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
        mockMvc.perform(get("/employees/search/firstName").param("name", "John"))
                .andExpect(status().isOk());
    }

    @Test
    void searchLastName() throws Exception {
        when(service.getByLastName("Doe")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/employees/search/lastName").param("name", "Doe"))
                .andExpect(status().isOk());
    }

    @Test
    void searchEmail() throws Exception {
        when(service.getByEmail("john@test.com")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/employees/search/email").param("email", "john@test.com"))
                .andExpect(status().isOk());
    }
}
