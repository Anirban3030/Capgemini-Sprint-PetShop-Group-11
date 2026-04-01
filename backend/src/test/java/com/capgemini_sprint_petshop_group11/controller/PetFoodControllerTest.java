
package com.capgemini_sprint_petshop_group11.controller;

import com.capgemini_sprint_petshop_group11.backend.controller.PetFoodController;
import com.capgemini_sprint_petshop_group11.backend.dto.PetFoodDTO;
import com.capgemini_sprint_petshop_group11.backend.service.PetFoodService;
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
public class PetFoodControllerTest {

    private MockMvc mockMvc;
    @Mock
    private PetFoodService service;
    @InjectMocks
    private PetFoodController controller;

    // All @NotBlank / @NotNull fields: name, brand, type, quantity, price
    private static final String VALID_JSON = "{\"name\":\"Premium Kibble\"," +
            "\"brand\":\"PetCo\"," +
            "\"type\":\"Dry\"," +
            "\"quantity\":10," +
            "\"price\":29.99}";

    @BeforeEach
    void setUp() {
        LocalValidatorFactoryBean validator = new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();
        mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setValidator(validator)
                .build();
    }

    private PetFoodDTO sample() {
        PetFoodDTO f = new PetFoodDTO();
        f.setFoodId(1L);
        f.setName("Premium Kibble");
        f.setBrand("PetCo");
        f.setType("Dry"); // added: @NotBlank
        f.setQuantity(10); // added: @NotNull
        f.setPrice(29.99); // added: @NotNull
        return f;
    }

    @Test
    void getAll() throws Exception {
        when(service.getAll()).thenReturn(List.of(sample()));
        mockMvc.perform(get("/pet-food")).andExpect(status().isOk());
    }

    @Test
    void getById() throws Exception {
        when(service.getById(1L)).thenReturn(sample());
        mockMvc.perform(get("/pet-food/1")).andExpect(status().isOk());
    }

    @Test
    void create() throws Exception {
        when(service.create(any())).thenReturn(sample());
        mockMvc.perform(post("/pet-food")
                .contentType(MediaType.APPLICATION_JSON)
                .content(VALID_JSON))
                .andExpect(status().isCreated());
    }

    @Test
    void update() throws Exception {
        when(service.update(eq(1L), any())).thenReturn(sample());
        mockMvc.perform(put("/pet-food/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(VALID_JSON))
                .andExpect(status().isOk());
    }

    @Test
    void patchPetFood() throws Exception {
        when(service.patch(eq(1L), any())).thenReturn(sample());
        mockMvc.perform(patch("/pet-food/1").contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Organic Mix\"}"))
                .andExpect(status().isOk());
    }

    @Test
    void searchName() throws Exception {
        when(service.getByName("Premium Kibble")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/pet-food/search/name").param("name", "Premium Kibble"))
                .andExpect(status().isOk());
    }

    @Test
    void searchBrand() throws Exception {
        when(service.getByBrand("PetCo")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/pet-food/search/brand").param("brand", "PetCo"))
                .andExpect(status().isOk());
    }

    @Test
    void searchType() throws Exception {
        when(service.getByType("Dry")).thenReturn(List.of(sample()));
        mockMvc.perform(get("/pet-food/search/type").param("type", "Dry"))
                .andExpect(status().isOk());
    }

    @Test
    void searchQuantity() throws Exception {
        when(service.getByQuantity(10)).thenReturn(List.of(sample()));
        mockMvc.perform(get("/pet-food/search/quantity").param("quantity", "10"))
                .andExpect(status().isOk());
    }
}