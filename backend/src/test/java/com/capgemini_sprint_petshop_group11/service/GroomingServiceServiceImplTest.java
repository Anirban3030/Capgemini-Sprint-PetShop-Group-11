package com.capgemini_sprint_petshop_group11.service;

import com.capgemini_sprint_petshop_group11.backend.dto.GroomingServiceDTO;
import com.capgemini_sprint_petshop_group11.backend.entity.GroomingService;
import com.capgemini_sprint_petshop_group11.backend.repository.GroomingServiceRepository;
import com.capgemini_sprint_petshop_group11.backend.service.GroomingServiceServiceImpl;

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
class GroomingServiceServiceImplTest {

    @Mock
    private GroomingServiceRepository repository;

    @InjectMocks
    private GroomingServiceServiceImpl service;

    private GroomingService groomingEntity;
    private GroomingServiceDTO groomingDTO;

    @BeforeEach
    void setUp() {
        groomingEntity = new GroomingService();
        groomingEntity.setServiceId(1L);
        groomingEntity.setName("Full Bath & Trim");
        groomingEntity.setDescription("Complete grooming session including bath and haircut");
        groomingEntity.setPrice(75.0);
        groomingEntity.setAvailable(true);

        groomingDTO = new GroomingServiceDTO();
        groomingDTO.setServiceId(1L);
        groomingDTO.setName("Full Bath & Trim");
        groomingDTO.setDescription("Complete grooming session including bath and haircut");
        groomingDTO.setPrice(75.0);
        groomingDTO.setAvailable(true);
    }

    @Test
    void getAll_ShouldReturnListOfGroomingServices() {
        when(repository.findAll()).thenReturn(List.of(groomingEntity));

        List<GroomingServiceDTO> result = service.getAll();

        assertThat(result).isNotNull().hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Full Bath & Trim");
        verify(repository, times(1)).findAll();
    }

    @Test
    void getById_ShouldReturnGroomingService_WhenFound() {
        when(repository.findById(1L)).thenReturn(Optional.of(groomingEntity));

        GroomingServiceDTO result = service.getById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getServiceId()).isEqualTo(1L);
        assertThat(result.getPrice()).isEqualTo(75.0);
    }

    @Test
    void getById_ShouldThrowException_WhenNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.getById(99L));
        assertThat(ex.getMessage()).contains("not found");
    }

    @Test
    void create_ShouldSaveAndReturnGroomingService() {
        when(repository.save(any(GroomingService.class))).thenReturn(groomingEntity);

        GroomingServiceDTO result = service.create(groomingDTO);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Full Bath & Trim");
        verify(repository).save(any(GroomingService.class));
    }

    @Test
    void update_ShouldUpdateAndReturnGroomingService() {
        GroomingServiceDTO updatedDTO = new GroomingServiceDTO();
        updatedDTO.setName("Nail Clipping");
        updatedDTO.setPrice(25.0);
        updatedDTO.setAvailable(true);

        GroomingService updatedEntity = new GroomingService();
        updatedEntity.setServiceId(1L);
        updatedEntity.setName("Nail Clipping");
        updatedEntity.setPrice(25.0);
        updatedEntity.setAvailable(true);

        when(repository.findById(1L)).thenReturn(Optional.of(groomingEntity));
        when(repository.save(any(GroomingService.class))).thenReturn(updatedEntity);

        GroomingServiceDTO result = service.update(1L, updatedDTO);

        assertThat(result.getName()).isEqualTo("Nail Clipping");
        assertThat(result.getAvailable()).isTrue();
        verify(repository).save(any(GroomingService.class));
    }

    @Test
    void getByAvailability_ShouldReturnAvailableServices() {
        when(repository.findByAvailable(true)).thenReturn(List.of(groomingEntity));

        List<GroomingServiceDTO> result = service.getByAvailability(true);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getAvailable()).isTrue();
    }

    @Test
    void getByName_ShouldReturnMatchingServices() {
        when(repository.findByName("Full Bath & Trim")).thenReturn(List.of(groomingEntity));

        List<GroomingServiceDTO> result = service.getByName("Full Bath & Trim");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Full Bath & Trim");
    }
}
