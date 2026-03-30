package com.capgemini_sprint_petshop_group11.service;

import com.capgemini_sprint_petshop_group11.backend.dto.PetDTO;
import com.capgemini_sprint_petshop_group11.backend.entity.Pet;
import com.capgemini_sprint_petshop_group11.backend.entity.PetCategory;
import com.capgemini_sprint_petshop_group11.backend.repository.PetCategoryRepository;
import com.capgemini_sprint_petshop_group11.backend.repository.PetRepository;
import com.capgemini_sprint_petshop_group11.backend.service.PetServiceImpl;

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
class PetServiceImplTest {

    @Mock
    private PetRepository repository;

    @Mock
    private PetCategoryRepository categoryRepository;

    @InjectMocks
    private PetServiceImpl service;

    private Pet petEntity;
    private PetDTO petDTO;
    private PetCategory categoryEntity;

    @BeforeEach
    void setUp() {
        categoryEntity = new PetCategory();
        categoryEntity.setCategoryId(1L);
        categoryEntity.setName("Dogs");

        petEntity = new Pet();
        petEntity.setPetId(1L);
        petEntity.setName("Buddy");
        petEntity.setBreed("Labrador");
        petEntity.setAge(3);
        petEntity.setPrice(500.0);
        petEntity.setCategory(categoryEntity);

        petDTO = new PetDTO();
        petDTO.setPetId(1L);
        petDTO.setName("Buddy");
        petDTO.setBreed("Labrador");
        petDTO.setAge(3);
        petDTO.setPrice(500.0);
        petDTO.setCategoryId(1L);
    }

    @Test
    void getAll_ShouldReturnListOfPets() {
        when(repository.findAll()).thenReturn(List.of(petEntity));

        List<PetDTO> result = service.getAll();

        assertThat(result).isNotNull().hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Buddy");
        verify(repository, times(1)).findAll();
    }

    @Test
    void getById_ShouldReturnPet_WhenFound() {
        when(repository.findById(1L)).thenReturn(Optional.of(petEntity));

        PetDTO result = service.getById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getPetId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("Buddy");
    }

    @Test
    void getById_ShouldThrowException_WhenNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.getById(99L));
        assertThat(ex.getMessage()).contains("Pet not found");
    }

    @Test
    void create_ShouldSaveAndReturnPet() {
        when(repository.save(any(Pet.class))).thenReturn(petEntity);
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(categoryEntity));

        PetDTO result = service.create(petDTO);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Buddy");
        verify(repository).save(any(Pet.class));
    }

    @Test
    void update_ShouldUpdateAndReturnPet() {
        PetDTO updatedDTO = new PetDTO();
        updatedDTO.setName("Max");
        updatedDTO.setBreed("Poodle");
        updatedDTO.setAge(2);
        updatedDTO.setPrice(600.0);

        Pet updatedEntity = new Pet();
        updatedEntity.setPetId(1L);
        updatedEntity.setName("Max");
        updatedEntity.setBreed("Poodle");

        when(repository.findById(1L)).thenReturn(Optional.of(petEntity));
        when(repository.save(any(Pet.class))).thenReturn(updatedEntity);

        PetDTO result = service.update(1L, updatedDTO);

        assertThat(result.getName()).isEqualTo("Max");
        verify(repository).findById(1L);
        verify(repository).save(any(Pet.class));
    }

    @Test
    void getPetsByBreed_ShouldReturnMatchingPets() {
        when(repository.findByBreed("Labrador")).thenReturn(List.of(petEntity));

        List<PetDTO> result = service.getPetsByBreed("Labrador");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getBreed()).isEqualTo("Labrador");
    }

    @Test
    void getPetsByAge_ShouldReturnMatchingPets() {
        when(repository.findByAge(3)).thenReturn(List.of(petEntity));

        List<PetDTO> result = service.getPetsByAge(3);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getAge()).isEqualTo(3);
    }
}
