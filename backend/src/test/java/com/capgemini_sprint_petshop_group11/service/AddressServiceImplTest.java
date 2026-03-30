package com.capgemini_sprint_petshop_group11.service;

import com.capgemini_sprint_petshop_group11.backend.dto.AddressDTO;
import com.capgemini_sprint_petshop_group11.backend.entity.Address;
import com.capgemini_sprint_petshop_group11.backend.repository.AddressRepository;
import com.capgemini_sprint_petshop_group11.backend.service.AddressServiceImpl;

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
class AddressServiceImplTest {

    @Mock
    private AddressRepository repository;

    @InjectMocks
    private AddressServiceImpl service;

    private Address addressEntity;
    private AddressDTO addressDTO;

    @BeforeEach
    void setUp() {
        addressEntity = new Address();
        addressEntity.setAddressId(1L);
        addressEntity.setStreet("10 Downing St");
        addressEntity.setCity("London");
        addressEntity.setState("England");
        addressEntity.setZipCode("SW1A 2AA");

        addressDTO = new AddressDTO();
        addressDTO.setAddressId(1L);
        addressDTO.setStreet("10 Downing St");
        addressDTO.setCity("London");
        addressDTO.setState("England");
        addressDTO.setZipCode("SW1A 2AA");
    }

    @Test
    void getAll_ShouldReturnListOfAddresses() {
        when(repository.findAll()).thenReturn(List.of(addressEntity));

        List<AddressDTO> result = service.getAll();

        assertThat(result).isNotNull().hasSize(1);
        assertThat(result.get(0).getCity()).isEqualTo("London");
        verify(repository, times(1)).findAll();
    }

    @Test
    void getById_ShouldReturnAddress_WhenFound() {
        when(repository.findById(1L)).thenReturn(Optional.of(addressEntity));

        AddressDTO result = service.getById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getAddressId()).isEqualTo(1L);
        assertThat(result.getStreet()).isEqualTo("10 Downing St");
    }

    @Test
    void getById_ShouldThrowException_WhenNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.getById(99L));
        assertThat(ex.getMessage()).contains("Address not found");
    }

    @Test
    void create_ShouldSaveAndReturnAddress() {
        when(repository.save(any(Address.class))).thenReturn(addressEntity);

        AddressDTO result = service.create(addressDTO);

        assertThat(result).isNotNull();
        assertThat(result.getCity()).isEqualTo("London");
        verify(repository).save(any(Address.class));
    }

    @Test
    void update_ShouldUpdateAndReturnAddress() {
        AddressDTO updatedDTO = new AddressDTO();
        updatedDTO.setStreet("221B Baker St");
        updatedDTO.setCity("London");
        updatedDTO.setState("England");
        updatedDTO.setZipCode("NW1 6XE");

        Address updatedEntity = new Address();
        updatedEntity.setAddressId(1L);
        updatedEntity.setStreet("221B Baker St");
        updatedEntity.setCity("London");

        when(repository.findById(1L)).thenReturn(Optional.of(addressEntity));
        when(repository.save(any(Address.class))).thenReturn(updatedEntity);

        AddressDTO result = service.update(1L, updatedDTO);

        assertThat(result.getStreet()).isEqualTo("221B Baker St");
        verify(repository).findById(1L);
        verify(repository).save(any(Address.class));
    }

    @Test
    void getByCity_ShouldReturnMatchingAddresses() {
        when(repository.findByCity("London")).thenReturn(List.of(addressEntity));

        List<AddressDTO> result = service.getByCity("London");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getCity()).isEqualTo("London");
    }
}
