package com.capgemini_sprint_petshop_group11.backend.repository;

import com.capgemini_sprint_petshop_group11.backend.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    @Query("SELECT e FROM Employee e WHERE LOWER(e.firstName) LIKE LOWER(CONCAT('%', :firstName, '%'))")
    List<Employee> findByFirstName(@Param("firstName") String firstName);

    @Query("SELECT e FROM Employee e WHERE LOWER(e.lastName) LIKE LOWER(CONCAT('%', :lastName, '%'))")
    List<Employee> findByLastName(@Param("lastName") String lastName);

    @Query("SELECT e FROM Employee e WHERE LOWER(e.email) LIKE LOWER(CONCAT('%', :email, '%'))")
    List<Employee> findByEmail(@Param("email") String email);

    @Query("SELECT e FROM Employee e WHERE LOWER(e.phoneNumber) LIKE LOWER(CONCAT('%', :phoneNumber, '%'))")
    List<Employee> findByPhoneNumber(@Param("phoneNumber") String phoneNumber);

    @Query("SELECT e FROM Employee e WHERE LOWER(e.address.street) LIKE LOWER(CONCAT('%', :street, '%'))")
    List<Employee> findByAddressStreet(@Param("street") String street);

    @Query("SELECT e FROM Employee e WHERE LOWER(e.address.city) LIKE LOWER(CONCAT('%', :city, '%'))")
    List<Employee> findByAddressCity(@Param("city") String city);

    @Query("SELECT e FROM Employee e WHERE LOWER(e.address.state) LIKE LOWER(CONCAT('%', :state, '%'))")
    List<Employee> findByAddressState(@Param("state") String state);

    @Query("SELECT e FROM Employee e WHERE LOWER(e.address.zipCode) LIKE LOWER(CONCAT('%', :zipCode, '%'))")
    List<Employee> findByAddressZipCode(@Param("zipCode") String zipCode);
}
