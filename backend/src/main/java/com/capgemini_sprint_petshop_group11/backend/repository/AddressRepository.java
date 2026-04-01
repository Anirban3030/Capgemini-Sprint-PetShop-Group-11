package com.capgemini_sprint_petshop_group11.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.capgemini_sprint_petshop_group11.backend.entity.Address;

import java.util.List;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {
    @Query("SELECT a FROM Address a WHERE LOWER(a.street) LIKE LOWER(CONCAT('%', :street, '%'))")
    List<Address> findByStreet(@Param("street") String street);

    @Query("SELECT a FROM Address a WHERE LOWER(a.city) LIKE LOWER(CONCAT('%', :city, '%'))")
    List<Address> findByCity(@Param("city") String city);

    @Query("SELECT a FROM Address a WHERE LOWER(a.state) LIKE LOWER(CONCAT('%', :state, '%'))")
    List<Address> findByState(@Param("state") String state);

    @Query("SELECT a FROM Address a WHERE LOWER(a.zipCode) LIKE LOWER(CONCAT('%', :zipCode, '%'))")
    List<Address> findByZipCode(@Param("zipCode") String zipCode);
}
