package com.capgemini_sprint_petshop_group11.service;

import com.capgemini_sprint_petshop_group11.backend.dto.SupplierDTO;
import com.capgemini_sprint_petshop_group11.backend.entity.Address;
import com.capgemini_sprint_petshop_group11.backend.entity.Supplier;
import com.capgemini_sprint_petshop_group11.backend.repository.AddressRepository;
import com.capgemini_sprint_petshop_group11.backend.repository.SupplierRepository;
import com.capgemini_sprint_petshop_group11.backend.service.SupplierServiceImpl;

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
class SupplierServiceImplTest {

    @Mock
    private SupplierRepository repository;

    @Mock
    private AddressRepository addressRepository;

    @InjectMocks
    private SupplierServiceImpl service;

    private Supplier supplierEntity;
    private SupplierDTO supplierDTO;

    @BeforeEach
    void setUp() {
        Address address = new Address();
        address.setAddressId(1L);
        address.setStreet("5 Commerce Lane");
        address.setCity("Mumbai");
        address.setState("Maharashtra");
        address.setZipCode("400001");

        supplierEntity = new Supplier();
        supplierEntity.setSupplierId(1L);
        supplierEntity.setName("PetBest Wholesale");
        supplierEntity.setContactPerson("Raj Kumar");
        supplierEntity.setPhoneNumber("022-55554444");
        supplierEntity.setEmail("raj@petbest.com");
        supplierEntity.setAddress(address);

        supplierDTO = new SupplierDTO();
        supplierDTO.setSupplierId(1L);
        supplierDTO.setName("PetBest Wholesale");
        supplierDTO.setContactPerson("Raj Kumar");
        supplierDTO.setPhoneNumber("022-55554444");
        supplierDTO.setEmail("raj@petbest.com");
    }

    @Test
    void getAll_ShouldReturnListOfSuppliers() {
        when(repository.findAll()).thenReturn(List.of(supplierEntity));

        List<SupplierDTO> result = service.getAll();

        assertThat(result).isNotNull().hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("PetBest Wholesale");
        verify(repository, times(1)).findAll();
    }

    @Test
    void getById_ShouldReturnSupplier_WhenFound() {
        when(repository.findById(1L)).thenReturn(Optional.of(supplierEntity));

        SupplierDTO result = service.getById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getSupplierId()).isEqualTo(1L);
        assertThat(result.getContactPerson()).isEqualTo("Raj Kumar");
    }

    @Test
    void getById_ShouldThrowException_WhenNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.getById(99L));
        assertThat(ex.getMessage()).contains("Supplier not found");
    }

    @Test
    void create_ShouldSaveAndReturnSupplier() {
        when(repository.save(any(Supplier.class))).thenReturn(supplierEntity);

        SupplierDTO result = service.create(supplierDTO);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("PetBest Wholesale");
        verify(repository).save(any(Supplier.class));
    }

    @Test
    void update_ShouldUpdateAndReturnSupplier() {
        SupplierDTO updatedDTO = new SupplierDTO();
        updatedDTO.setName("FurFresh Supply Co.");
        updatedDTO.setContactPerson("Priya Singh");
        updatedDTO.setEmail("priya@furfresh.com");

        Supplier updatedEntity = new Supplier();
        updatedEntity.setSupplierId(1L);
        updatedEntity.setName("FurFresh Supply Co.");
        updatedEntity.setContactPerson("Priya Singh");
        updatedEntity.setEmail("priya@furfresh.com");

        when(repository.findById(1L)).thenReturn(Optional.of(supplierEntity));
        when(repository.save(any(Supplier.class))).thenReturn(updatedEntity);

        SupplierDTO result = service.update(1L, updatedDTO);

        assertThat(result.getName()).isEqualTo("FurFresh Supply Co.");
        verify(repository).save(any(Supplier.class));
    }

    @Test
    void getByName_ShouldReturnMatchingSuppliers() {
        when(repository.findByName("PetBest Wholesale")).thenReturn(List.of(supplierEntity));

        List<SupplierDTO> result = service.getByName("PetBest Wholesale");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("PetBest Wholesale");
    }

    @Test
    void getByContactPerson_ShouldReturnMatchingSuppliers() {
        when(repository.findByContactPerson("Raj Kumar")).thenReturn(List.of(supplierEntity));

        List<SupplierDTO> result = service.getByContactPerson("Raj Kumar");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getContactPerson()).isEqualTo("Raj Kumar");
    }
}
