package com.capgemini_sprint_petshop_group11.backend;

import com.capgemini_sprint_petshop_group11.backend.controller.AddressController;
import com.capgemini_sprint_petshop_group11.backend.dto.AddressDTO;
import com.capgemini_sprint_petshop_group11.backend.service.AddressService;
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
public class AddressControllerTest {

    private MockMvc mockMvc;
    @Mock
    private AddressService service;
    @InjectMocks
    private AddressController controller;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    private AddressDTO sample() {
        AddressDTO a = new AddressDTO();
        a.setAddressId(1L);
        a.setStreet("123 Main St");
        a.setCity("Springfield");
        a.setState("IL");
        a.setZipCode("62704");
        return a;
    }

    @Test
    void getAll() throws Exception {
        when(service.getAll()).thenReturn(List.of(sample()));
        mockMvc.perform(get("/addresses")).andExpect(status().isOk())
                .andExpect(jsonPath("$[0].street").value("123 Main St"));
    }

    @Test
    void getById() throws Exception {
        when(service.getById(1L)).thenReturn(sample());
        mockMvc.perform(get("/addresses/1")).andExpect(status().isOk());
    }

    @SuppressWarnings("null")
    @Test
    void create() throws Exception {
        when(service.create(any())).thenReturn(sample());
        mockMvc.perform(post("/addresses").contentType(MediaType.APPLICATION_JSON)
                .content(
                        "{\"street\":\"123 Main St\",\"city\":\"Springfield\",\"state\":\"IL\",\"zipCode\":\"62704\"}"))
                .andExpect(status().isCreated());
    }

    @SuppressWarnings("null")
    @Test
    void update() throws Exception {
        when(service.update(eq(1L), any())).thenReturn(sample());
        mockMvc.perform(put("/addresses/1").contentType(MediaType.APPLICATION_JSON)
                .content("{\"street\":\"456 Oak Ave\",\"city\":\"Chicago\",\"state\":\"IL\",\"zipCode\":\"60601\"}"))
                .andExpect(status().isOk());
    }

    @SuppressWarnings("null")
    @Test
    void patchAddress() throws Exception {
        when(service.patch(eq(1L), any())).thenReturn(sample());
        mockMvc.perform(patch("/addresses/1").contentType(MediaType.APPLICATION_JSON)
                .content("{\"city\":\"Chicago\"}"))
                .andExpect(status().isOk());
    }

    @Test
    void searchStreet() throws Exception {
        when(service.getByStreet("Main")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/addresses/search/street").param("street", "Main"))
                .andExpect(status().isOk());
    }

    @Test
    void searchCity() throws Exception {
        when(service.getByCity("Springfield")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/addresses/search/city").param("city", "Springfield"))
                .andExpect(status().isOk());
    }

    @Test
    void searchState() throws Exception {
        when(service.getByState("IL")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/addresses/search/state").param("state", "IL"))
                .andExpect(status().isOk());
    }

    @Test
    void searchZipcode() throws Exception {
        when(service.getByZipCode("62704")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/addresses/search/zipcode").param("zipcode", "62704"))
                .andExpect(status().isOk());
    }
}
