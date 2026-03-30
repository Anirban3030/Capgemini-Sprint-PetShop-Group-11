package com.capgemini_sprint_petshop_group11.controller;

import com.capgemini_sprint_petshop_group11.backend.controller.CategoryController;
import com.capgemini_sprint_petshop_group11.backend.dto.PetCategoryDTO;
import com.capgemini_sprint_petshop_group11.backend.service.PetCategoryService;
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
public class CategoryControllerTest {

    private MockMvc mockMvc;
    @Mock
    private PetCategoryService service;
    @InjectMocks
    private CategoryController controller;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    private PetCategoryDTO sample() {
        PetCategoryDTO c = new PetCategoryDTO();
        c.setCategoryId(1L);
        c.setName("Dogs");
        return c;
    }

    @Test
    void getAll() throws Exception {
        when(service.getAll()).thenReturn(List.of(sample()));
        mockMvc.perform(get("/categories")).andExpect(status().isOk());
    }

    @Test
    void getById() throws Exception {
        when(service.getById(1L)).thenReturn(sample());
        mockMvc.perform(get("/categories/1")).andExpect(status().isOk());
    }

    @Test
    void create() throws Exception {
        when(service.create(any())).thenReturn(sample());
        mockMvc.perform(post("/categories").contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Dogs\"}"))
                .andExpect(status().isCreated());
    }

    @Test
    void patchCategory() throws Exception {
        when(service.patch(eq(1L), any())).thenReturn(sample());
        mockMvc.perform(patch("/categories/1").contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Cats\"}"))
                .andExpect(status().isOk());
    }
}
