package com.capgemini_sprint_petshop_group11.service;

import com.capgemini_sprint_petshop_group11.backend.dto.VaccinationDTO;
import com.capgemini_sprint_petshop_group11.backend.entity.Vaccination;
import com.capgemini_sprint_petshop_group11.backend.repository.VaccinationRepository;
import com.capgemini_sprint_petshop_group11.backend.service.VaccinationServiceImpl;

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
class VaccinationServiceImplTest {

    @Mock
    private VaccinationRepository repository;

    @InjectMocks
    private VaccinationServiceImpl service;

    private Vaccination vaccinationEntity;
    private VaccinationDTO vaccinationDTO;

    @BeforeEach
    void setUp() {
        vaccinationEntity = new Vaccination();
        vaccinationEntity.setVaccinationId(1L);
        vaccinationEntity.setName("Rabies");
        vaccinationEntity.setDescription("Annual rabies vaccine");
        vaccinationEntity.setPrice(45.00);
        vaccinationEntity.setAvailable(true);

        vaccinationDTO = new VaccinationDTO();
        vaccinationDTO.setVaccinationId(1L);
        vaccinationDTO.setName("Rabies");
        vaccinationDTO.setDescription("Annual rabies vaccine");
        vaccinationDTO.setPrice(45.00);
        vaccinationDTO.setAvailable(true);
    }

    @Test
    void getAll_ShouldReturnListOfVaccinations() {
        when(repository.findAll()).thenReturn(List.of(vaccinationEntity));

        List<VaccinationDTO> result = service.getAll();

        assertThat(result).isNotNull().hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Rabies");
        verify(repository, times(1)).findAll();
    }

    @Test
    void getById_ShouldReturnVaccination_WhenFound() {
        when(repository.findById(1L)).thenReturn(Optional.of(vaccinationEntity));

        VaccinationDTO result = service.getById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getVaccinationId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("Rabies");
    }

    @Test
    void getById_ShouldThrowException_WhenNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.getById(99L));
        assertThat(ex.getMessage()).contains("Vaccination not found");
    }

    @Test
    void create_ShouldSaveAndReturnVaccination() {
        when(repository.save(any(Vaccination.class))).thenReturn(vaccinationEntity);

        VaccinationDTO result = service.create(vaccinationDTO);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Rabies");
        verify(repository).save(any(Vaccination.class));
    }

    @Test
    void update_ShouldUpdateAndReturnVaccination() {
        VaccinationDTO updatedDTO = new VaccinationDTO();
        updatedDTO.setName("Distemper");
        updatedDTO.setPrice(60.0);
        updatedDTO.setAvailable(false);

        Vaccination updatedEntity = new Vaccination();
        updatedEntity.setVaccinationId(1L);
        updatedEntity.setName("Distemper");
        updatedEntity.setPrice(60.0);
        updatedEntity.setAvailable(false);

        when(repository.findById(1L)).thenReturn(Optional.of(vaccinationEntity));
        when(repository.save(any(Vaccination.class))).thenReturn(updatedEntity);

        VaccinationDTO result = service.update(1L, updatedDTO);

        assertThat(result.getName()).isEqualTo("Distemper");
        assertThat(result.getAvailable()).isFalse();
        verify(repository).save(any(Vaccination.class));
    }

    @Test
    void getByAvailability_ShouldReturnAvailableVaccinations() {
        when(repository.findByAvailable(true)).thenReturn(List.of(vaccinationEntity));

        List<VaccinationDTO> result = service.getByAvailability(true);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getAvailable()).isTrue();
    }
}
