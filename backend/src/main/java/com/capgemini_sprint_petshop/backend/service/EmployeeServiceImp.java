package com.capgemini_sprint_petshop.backend.service;

import com.capgemini_sprint_petshop.backend.dto.EmployeeDto;
import com.capgemini_sprint_petshop.backend.entity.Address;
import com.capgemini_sprint_petshop.backend.entity.Employee;
import com.capgemini_sprint_petshop.backend.exception.EmployeeNotFoundException;
import com.capgemini_sprint_petshop.backend.repository.AddressRepository;
import com.capgemini_sprint_petshop.backend.repository.EmployeeRepository;
import com.petshop.backend.entity.Pet;
import com.petshop.backend.exception.PetNotFoundException;
import com.petshop.backend.repository.PetRepository;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class EmployeeServiceImp implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private PetRepository petRepository;

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with ID: " + id));
    }

    @Override
    public Employee addEmployee(EmployeeDto employeeDto) {
        // Build and save Address
        Address address = null;
        if (employeeDto.getAddressDto() != null) {
            address = Address.builder()
                    .street(employeeDto.getAddressDto().getStreet())
                    .city(employeeDto.getAddressDto().getCity())
                    .state(employeeDto.getAddressDto().getState())
                    .zipCode(employeeDto.getAddressDto().getZipCode())
                    .build();
            address = addressRepository.save(address);
        }

        // Build and save Employee
        Employee employee = Employee.builder()
                .firstName(employeeDto.getFirstName())
                .lastName(employeeDto.getLastName())
                .email(employeeDto.getEmail())
                .phoneNumber(employeeDto.getPhoneNumber())
                .position(employeeDto.getPosition())
                .hireDate(employeeDto.getHireDate())
                .address(address)
                .build();
        employee = employeeRepository.save(employee);

        // ManyToMany: Assign Pets (Pet is the owning side)
        if (employeeDto.getPetIds() != null && !employeeDto.getPetIds().isEmpty()) {
            List<Pet> assignedPets = new ArrayList<>();
            for (Long petId : employeeDto.getPetIds()) {
                Pet pet = petRepository.findById(petId)
                        .orElseThrow(() -> new PetNotFoundException("Pet not found with ID: " + petId));
                if (pet.getEmployees() == null)
                    pet.setEmployees(new ArrayList<>());
                pet.getEmployees().add(employee);
                petRepository.save(pet);
                assignedPets.add(pet);
            }
            employee.setPets(assignedPets);
            employeeRepository.save(employee);
        }

        return employee;
    }

    @Override
    public Employee updateEmployee(Long id, EmployeeDto employeeDto) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with ID: " + id));

        if (employeeDto.getAddressDto() != null) {
            Address address = employee.getAddress() != null ? employee.getAddress() : new Address();
            address.setStreet(employeeDto.getAddressDto().getStreet());
            address.setCity(employeeDto.getAddressDto().getCity());
            address.setState(employeeDto.getAddressDto().getState());
            address.setZipCode(employeeDto.getAddressDto().getZipCode());
            employee.setAddress(addressRepository.save(address));
        }

        employee.setFirstName(employeeDto.getFirstName());
        employee.setLastName(employeeDto.getLastName());
        employee.setEmail(employeeDto.getEmail());
        employee.setPhoneNumber(employeeDto.getPhoneNumber());
        employee.setPosition(employeeDto.getPosition());
        employee.setHireDate(employeeDto.getHireDate());

        return employeeRepository.save(employee);
    }
}