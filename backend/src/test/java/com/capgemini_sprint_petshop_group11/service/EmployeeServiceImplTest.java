package com.capgemini_sprint_petshop_group11.service;

import com.capgemini_sprint_petshop_group11.backend.dto.AddressDTO;
import com.capgemini_sprint_petshop_group11.backend.dto.EmployeeDTO;
import com.capgemini_sprint_petshop_group11.backend.entity.Address;
import com.capgemini_sprint_petshop_group11.backend.entity.Employee;
import com.capgemini_sprint_petshop_group11.backend.repository.AddressRepository;
import com.capgemini_sprint_petshop_group11.backend.repository.EmployeeRepository;
import com.capgemini_sprint_petshop_group11.backend.service.EmployeeServiceImpl;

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
class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository repository;

    @Mock
    private AddressRepository addressRepository;

    @InjectMocks
    private EmployeeServiceImpl service;

    private Employee employeeEntity;
    private EmployeeDTO employeeDTO;

    @BeforeEach
    void setUp() {
        Address address = new Address();
        address.setAddressId(1L);
        address.setStreet("123 Main St");
        address.setCity("Springfield");

        employeeEntity = new Employee();
        employeeEntity.setEmployeeId(1L);
        employeeEntity.setFirstName("John");
        employeeEntity.setLastName("Doe");
        employeeEntity.setPosition("Manager");
        employeeEntity.setPhoneNumber("555-1234");
        employeeEntity.setEmail("john.doe@example.com");
        employeeEntity.setAddress(address);

        AddressDTO addressDTO = new AddressDTO();
        addressDTO.setStreet("123 Main St");
        addressDTO.setCity("Springfield");

        employeeDTO = new EmployeeDTO();
        employeeDTO.setEmployeeId(1L);
        employeeDTO.setFirstName("John");
        employeeDTO.setLastName("Doe");
        employeeDTO.setPosition("Manager");
        employeeDTO.setPhoneNumber("555-1234");
        employeeDTO.setEmail("john.doe@example.com");
        employeeDTO.setAddress(addressDTO);
    }

    @Test
    void getAll_ShouldReturnListOfEmployees() {
        when(repository.findAll()).thenReturn(List.of(employeeEntity));

        List<EmployeeDTO> result = service.getAll();

        assertThat(result).isNotNull().hasSize(1);
        assertThat(result.get(0).getFirstName()).isEqualTo("John");
        verify(repository, times(1)).findAll();
    }

    @Test
    void getById_ShouldReturnEmployee_WhenFound() {
        when(repository.findById(1L)).thenReturn(Optional.of(employeeEntity));

        EmployeeDTO result = service.getById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getEmployeeId()).isEqualTo(1L);
        assertThat(result.getLastName()).isEqualTo("Doe");
    }

    @Test
    void getById_ShouldThrowException_WhenNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.getById(99L));
        assertThat(ex.getMessage()).contains("Employee not found");
    }

    @Test
    void create_ShouldSaveAndReturnEmployee() {
        when(addressRepository.save(any(Address.class))).thenReturn(employeeEntity.getAddress());
        when(repository.save(any(Employee.class))).thenReturn(employeeEntity);

        EmployeeDTO result = service.create(employeeDTO);

        assertThat(result).isNotNull();
        assertThat(result.getFirstName()).isEqualTo("John");
        verify(repository).save(any(Employee.class));
    }

    @Test
    void update_ShouldUpdateAndReturnEmployee() {
        EmployeeDTO updatedDTO = new EmployeeDTO();
        updatedDTO.setFirstName("Jane");
        updatedDTO.setLastName("Smith");
        updatedDTO.setPosition("Director");

        Employee updatedEntity = new Employee();
        updatedEntity.setEmployeeId(1L);
        updatedEntity.setFirstName("Jane");
        updatedEntity.setLastName("Smith");

        when(repository.findById(1L)).thenReturn(Optional.of(employeeEntity));
        when(repository.save(any(Employee.class))).thenReturn(updatedEntity);

        EmployeeDTO result = service.update(1L, updatedDTO);

        assertThat(result.getFirstName()).isEqualTo("Jane");
        verify(repository).findById(1L);
        verify(repository).save(any(Employee.class));
    }

    @Test
    void getByFirstName_ShouldReturnMatchingEmployees() {
        when(repository.findByFirstName("John")).thenReturn(List.of(employeeEntity));

        List<EmployeeDTO> result = service.getByFirstName("John");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getFirstName()).isEqualTo("John");
    }

    @Test
    void getByEmail_ShouldReturnMatchingEmployees() {
        when(repository.findByEmail("john.doe@example.com")).thenReturn(List.of(employeeEntity));

        List<EmployeeDTO> result = service.getByEmail("john.doe@example.com");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getEmail()).isEqualTo("john.doe@example.com");
    }
}
