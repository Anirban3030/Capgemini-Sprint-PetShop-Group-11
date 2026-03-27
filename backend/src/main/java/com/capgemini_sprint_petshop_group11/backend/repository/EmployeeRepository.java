package com.capgemini_sprint_petshop_group11.backend.repository;

import com.capgemini_sprint_petshop_group11.backend.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByFirstName(String firstName);

    List<Employee> findByLastName(String lastName);

    List<Employee> findByEmail(String email);

    List<Employee> findByPhoneNumber(String phoneNumber);

    List<Employee> findByAddressStreet(String street);

    List<Employee> findByAddressCity(String city);

    List<Employee> findByAddressState(String state);

    List<Employee> findByAddressZipCode(String zipCode);

}
