package com.capgemini_sprint_petshop_group11.controller;

import com.capgemini_sprint_petshop_group11.backend.controller.VaccinationController;
import com.capgemini_sprint_petshop_group11.backend.dto.VaccinationDTO;
import com.capgemini_sprint_petshop_group11.backend.service.VaccinationService;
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
public class VaccinationControllerTest {

    private MockMvc mockMvc;
    @Mock
    private VaccinationService service;
    @InjectMocks
    private VaccinationController controller;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    private VaccinationDTO sample() {
        VaccinationDTO v = new VaccinationDTO();
        v.setVaccinationId(1L);
        v.setName("Rabies");
        v.setAvailable(true);
        return v;
    }

    @Test
    void getAll() throws Exception {
        when(service.getAll()).thenReturn(List.of(sample()));
        mockMvc.perform(get("/vaccinations")).andExpect(status().isOk());
    }

    @Test
    void create() throws Exception {
        when(service.create(any())).thenReturn(sample());
        mockMvc.perform(post("/vaccinations").contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Rabies\",\"available\":true}"))
                .andExpect(status().isCreated());
    }

    @Test
    void patchVaccination() throws Exception {
        when(service.patch(eq(1L), any())).thenReturn(sample());
        mockMvc.perform(patch("/vaccinations/1").contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Parvovirus\"}"))
                .andExpect(status().isOk());
    }

    @Test
    void searchName() throws Exception {
        when(service.getByName("Rabies")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/vaccinations/search/name").param("name", "Rabies"))
                .andExpect(status().isOk());
    }

    @Test
    void searchAvailability() throws Exception {
        when(service.getByAvailability(true)).thenReturn(List.of(sample()));
        mockMvc.perform(get("/vaccinations/search/availability").param("available", "true"))
                .andExpect(status().isOk());
    }
}
