package com.capgemini_sprint_petshop_group11.service;

import com.capgemini_sprint_petshop_group11.backend.dto.PetFoodDTO;
import com.capgemini_sprint_petshop_group11.backend.entity.PetFood;
import com.capgemini_sprint_petshop_group11.backend.repository.PetFoodRepository;
import com.capgemini_sprint_petshop_group11.backend.service.PetFoodServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PetFoodServiceImplTest {

    @Mock
    private PetFoodRepository repository;

    @InjectMocks
    private PetFoodServiceImpl service;

    private PetFood petFoodEntity;
    private PetFoodDTO petFoodDTO;

    @BeforeEach
    void setUp() {
        petFoodEntity = new PetFood();
        petFoodEntity.setFoodId(1L);
        petFoodEntity.setName("Premium Kibble");
        petFoodEntity.setBrand("PupChow");
        petFoodEntity.setType("Dry");
        petFoodEntity.setQuantity(5);
        petFoodEntity.setPrice(29.99);

        petFoodDTO = new PetFoodDTO();
        petFoodDTO.setFoodId(1L);
        petFoodDTO.setName("Premium Kibble");
        petFoodDTO.setBrand("PupChow");
        petFoodDTO.setType("Dry");
        petFoodDTO.setQuantity(5);
        petFoodDTO.setPrice(29.99);
    }

    @Test
    void getAll_ShouldReturnListOfPetFoods() {
        when(repository.findAll()).thenReturn(List.of(petFoodEntity));

        List<PetFoodDTO> result = service.getAll();

        assertThat(result).isNotNull().hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Premium Kibble");
        verify(repository, times(1)).findAll();
    }

    @Test
    void getById_ShouldReturnPetFood_WhenFound() {
        when(repository.findById(1L)).thenReturn(Optional.of(petFoodEntity));

        PetFoodDTO result = service.getById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getFoodId()).isEqualTo(1L);
        assertThat(result.getBrand()).isEqualTo("PupChow");
    }

    @Test
    void getById_ShouldThrowException_WhenNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.getById(99L));
        assertThat(ex.getMessage()).contains("PetFood not found");
    }

    @Test
    void create_ShouldSaveAndReturnPetFood() {
        when(repository.save(any(PetFood.class))).thenReturn(petFoodEntity);

        PetFoodDTO result = service.create(petFoodDTO);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Premium Kibble");
        verify(repository).save(any(PetFood.class));
    }

    @Test
    void update_ShouldUpdateAndReturnPetFood() {
        PetFoodDTO updatedDTO = new PetFoodDTO();
        updatedDTO.setName("Organic Bites");
        updatedDTO.setBrand("NaturePet");
        updatedDTO.setType("Wet");
        updatedDTO.setQuantity(10);
        updatedDTO.setPrice(39.99);

        PetFood updatedEntity = new PetFood();
        updatedEntity.setFoodId(1L);
        updatedEntity.setName("Organic Bites");
        updatedEntity.setBrand("NaturePet");

        when(repository.findById(1L)).thenReturn(Optional.of(petFoodEntity));
        when(repository.save(any(PetFood.class))).thenReturn(updatedEntity);

        PetFoodDTO result = service.update(1L, updatedDTO);

        assertThat(result.getName()).isEqualTo("Organic Bites");
        verify(repository).save(any(PetFood.class));
    }

    @Test
    void getByBrand_ShouldReturnMatchingPetFoods() {
        when(repository.findByBrand("PupChow")).thenReturn(List.of(petFoodEntity));

        List<PetFoodDTO> result = service.getByBrand("PupChow");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getBrand()).isEqualTo("PupChow");
    }

    @Test
    void getByType_ShouldReturnMatchingPetFoods() {
        when(repository.findByType("Dry")).thenReturn(List.of(petFoodEntity));

        List<PetFoodDTO> result = service.getByType("Dry");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getType()).isEqualTo("Dry");
    }
}
