package com.capgemini_sprint_petshop_group11.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.capgemini_sprint_petshop_group11.backend.entity.Address;

import java.util.List;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {
    List<Address> findByStreet(String street);

    List<Address> findByCity(String city);

    List<Address> findByState(String state);

    List<Address> findByZipCode(String zipCode);
}
