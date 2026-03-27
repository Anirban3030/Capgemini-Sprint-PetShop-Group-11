package com.capgemini_sprint_petshop_group11.backend.repository;

import com.capgemini_sprint_petshop_group11.backend.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    List<Customer> findByFirstName(String firstName);

    List<Customer> findByLastName(String lastName);

    List<Customer> findByEmail(String email);

    List<Customer> findByPhoneNumber(String phoneNumber);
}