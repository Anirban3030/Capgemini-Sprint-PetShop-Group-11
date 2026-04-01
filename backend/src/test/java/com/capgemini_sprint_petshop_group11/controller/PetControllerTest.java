package com.capgemini_sprint_petshop_group11.controller;

import com.capgemini_sprint_petshop_group11.backend.controller.PetController;
import com.capgemini_sprint_petshop_group11.backend.dto.PetDTO;
import com.capgemini_sprint_petshop_group11.backend.service.PetService;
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
import java.util.Map;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
public class PetControllerTest {

    private MockMvc mockMvc;
    @Mock
    private PetService petService;
    @InjectMocks
    private PetController petController;

    // All @NotBlank / @NotNull fields: name, breed, price, categoryId
    // age is optional but must be 0-30 if provided
    private static final String VALID_JSON = "{\"name\":\"Buddy\"," +
            "\"breed\":\"Labrador\"," +
            "\"age\":3," +
            "\"price\":500.0," +
            "\"categoryId\":1}"; // fixed: added missing @NotNull categoryId

    @BeforeEach
    void setUp() {
        LocalValidatorFactoryBean validator = new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();
        mockMvc = MockMvcBuilders.standaloneSetup(petController)
                .setValidator(validator)
                .build();
    }

    private PetDTO sample() {
        PetDTO p = new PetDTO();
        p.setPetId(1L);
        p.setName("Buddy");
        p.setBreed("Labrador");
        p.setAge(3);
        p.setPrice(500.0);
        p.setCategoryId(1L); // fixed: added missing categoryId
        return p;
    }

    @Test
    void getAll() throws Exception {
        when(petService.getAll()).thenReturn(List.of(sample()));
        mockMvc.perform(get("/pets")).andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Buddy"));
    }

    @Test
    void getById() throws Exception {
        when(petService.getById(1L)).thenReturn(sample());
        mockMvc.perform(get("/pets/1")).andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Buddy"));
    }

    @Test
    void create() throws Exception {
        when(petService.create(any())).thenReturn(sample());
        mockMvc.perform(post("/pets")
                .contentType(MediaType.APPLICATION_JSON)
                .content(VALID_JSON))
                .andExpect(status().isCreated());
    }

    @Test
    void update() throws Exception {
        when(petService.update(eq(1L), any())).thenReturn(sample());
        mockMvc.perform(put("/pets/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(VALID_JSON))
                .andExpect(status().isOk());
    }

    @Test
    void patchPet() throws Exception {
        when(petService.patch(eq(1L), any())).thenReturn(sample());
        mockMvc.perform(patch("/pets/1").contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Max\"}"))
                .andExpect(status().isOk());
    }

    @Test
    void getPetsByCategory() throws Exception {
        when(petService.getPetsByCategory("Dog")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/pets/category/Dog")) // @PathVariable, not @RequestParam
                .andExpect(status().isOk());
    }

    @Test
    void searchByBreed() throws Exception {
        when(petService.getPetsByBreed("Labrador")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/pets/search/breed").param("breed", "Labrador"))
                .andExpect(status().isOk());
    }

    @Test
    void searchByAge() throws Exception {
        when(petService.getPetsByAge(3)).thenReturn(List.of(sample()));
        mockMvc.perform(get("/pets/search/age").param("age", "3"))
                .andExpect(status().isOk());
    }

    @Test
    void updatePetPrice() throws Exception {
        when(petService.updatePetPrice(eq(1L), eq(599.0))).thenReturn(sample());
        mockMvc.perform(patch("/pets/1/price").contentType(MediaType.APPLICATION_JSON)
                .content("{\"price\":599.0}")) // payload.get("price") in controller
                .andExpect(status().isOk());
    }

    @Test
    void getPetServices() throws Exception {
        when(petService.getPetGroomingServices(1L)).thenReturn(List.of());
        when(petService.getPetVaccinations(1L)).thenReturn(List.of());
        mockMvc.perform(get("/pets/1/services"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.grooming").exists()) // controller returns Map with "grooming" key
                .andExpect(jsonPath("$.vaccinations").exists()); // controller returns Map with "vaccinations" key
    }
}