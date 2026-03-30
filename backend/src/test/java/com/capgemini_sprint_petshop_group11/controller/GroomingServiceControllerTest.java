package com.capgemini_sprint_petshop_group11.controller;

import com.capgemini_sprint_petshop_group11.backend.controller.GroomingServiceController;
import com.capgemini_sprint_petshop_group11.backend.dto.GroomingServiceDTO;
import com.capgemini_sprint_petshop_group11.backend.service.GroomingServiceService;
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
public class GroomingServiceControllerTest {

    private MockMvc mockMvc;
    @Mock
    private GroomingServiceService service;
    @InjectMocks
    private GroomingServiceController controller;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    private GroomingServiceDTO sample() {
        GroomingServiceDTO g = new GroomingServiceDTO();
        g.setServiceId(1L);
        g.setName("Bath");
        g.setPrice(30.0);
        g.setAvailable(true);
        return g;
    }

    @Test
    void getAll() throws Exception {
        when(service.getAll()).thenReturn(List.of(sample()));
        mockMvc.perform(get("/grooming-services")).andExpect(status().isOk());
    }

    @Test
    void create() throws Exception {
        when(service.create(any())).thenReturn(sample());
        mockMvc.perform(post("/grooming-services").contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Bath\",\"price\":30.0,\"available\":true}"))
                .andExpect(status().isCreated());
    }

    @Test
    void patchGrooming() throws Exception {
        when(service.patch(eq(1L), any())).thenReturn(sample());
        mockMvc.perform(patch("/grooming-services/1").contentType(MediaType.APPLICATION_JSON)
                .content("{\"price\":35.0}"))
                .andExpect(status().isOk());
    }

    @Test
    void searchName() throws Exception {
        when(service.getByName("Bath")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/grooming-services/search/name").param("name", "Bath"))
                .andExpect(status().isOk());
    }

    @Test
    void searchAvailability() throws Exception {
        when(service.getByAvailability(true)).thenReturn(List.of(sample()));
        mockMvc.perform(get("/grooming-services/search/availability").param("available", "true"))
                .andExpect(status().isOk());
    }
}
