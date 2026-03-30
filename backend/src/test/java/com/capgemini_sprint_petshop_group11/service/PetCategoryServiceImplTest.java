package com.capgemini_sprint_petshop_group11.service;

import com.capgemini_sprint_petshop_group11.backend.dto.PetCategoryDTO;
import com.capgemini_sprint_petshop_group11.backend.entity.PetCategory;
import com.capgemini_sprint_petshop_group11.backend.repository.PetCategoryRepository;
import com.capgemini_sprint_petshop_group11.backend.service.PetCategoryServiceImpl;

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
class PetCategoryServiceImplTest {

    @Mock
    private PetCategoryRepository repository;

    @InjectMocks
    private PetCategoryServiceImpl service;

    private PetCategory categoryEntity;
    private PetCategoryDTO categoryDTO;

    @BeforeEach
    void setUp() {
        categoryEntity = new PetCategory();
        categoryEntity.setCategoryId(1L);
        categoryEntity.setName("Dogs");

        categoryDTO = new PetCategoryDTO();
        categoryDTO.setCategoryId(1L);
        categoryDTO.setName("Dogs");
    }

    @Test
    void getAll_ShouldReturnListOfCategories() {
        when(repository.findAll()).thenReturn(List.of(categoryEntity));

        List<PetCategoryDTO> result = service.getAll();

        assertThat(result).isNotNull().hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Dogs");
        verify(repository, times(1)).findAll();
    }

    @Test
    void getById_ShouldReturnCategory_WhenFound() {
        when(repository.findById(1L)).thenReturn(Optional.of(categoryEntity));

        PetCategoryDTO result = service.getById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getCategoryId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("Dogs");
        verify(repository).findById(1L);
    }

    @Test
    void getById_ShouldThrowException_WhenNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.getById(99L));
        assertThat(ex.getMessage()).contains("PetCategory not found");
    }

    @Test
    void create_ShouldSaveAndReturnCategory() {
        when(repository.save(any(PetCategory.class))).thenReturn(categoryEntity);

        PetCategoryDTO result = service.create(categoryDTO);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Dogs");
        verify(repository).save(any(PetCategory.class));
    }

    @Test
    void update_ShouldUpdateAndReturnCategory() {
        PetCategoryDTO updatedDTO = new PetCategoryDTO(1L, "Cats");
        PetCategory updatedEntity = new PetCategory();
        updatedEntity.setCategoryId(1L);
        updatedEntity.setName("Cats");

        when(repository.findById(1L)).thenReturn(Optional.of(categoryEntity));
        when(repository.save(any(PetCategory.class))).thenReturn(updatedEntity);

        PetCategoryDTO result = service.update(1L, updatedDTO);

        assertThat(result.getName()).isEqualTo("Cats");
        verify(repository).findById(1L);
        verify(repository).save(any(PetCategory.class));
    }

    @Test
    void patch_ShouldUpdateNameField() {
        when(repository.findById(1L)).thenReturn(Optional.of(categoryEntity));
        when(repository.save(any(PetCategory.class))).thenReturn(categoryEntity);

        PetCategoryDTO result = service.patch(1L, java.util.Map.of("name", "Birds"));

        verify(repository).findById(1L);
        verify(repository).save(any(PetCategory.class));
    }
}
