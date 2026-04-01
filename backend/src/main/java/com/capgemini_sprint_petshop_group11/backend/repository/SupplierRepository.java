package com.capgemini_sprint_petshop_group11.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.capgemini_sprint_petshop_group11.backend.entity.Supplier;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long> {
    @Query("SELECT s FROM Supplier s WHERE LOWER(s.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Supplier> findByName(@Param("name") String name);

    @Query("SELECT s FROM Supplier s WHERE LOWER(s.contactPerson) LIKE LOWER(CONCAT('%', :contactPerson, '%'))")
    List<Supplier> findByContactPerson(@Param("contactPerson") String contactPerson);

    @Query("SELECT s FROM Supplier s WHERE LOWER(s.phoneNumber) LIKE LOWER(CONCAT('%', :phoneNumber, '%'))")
    List<Supplier> findByPhoneNumber(@Param("phoneNumber") String phoneNumber);

    @Query("SELECT s FROM Supplier s WHERE LOWER(s.email) LIKE LOWER(CONCAT('%', :email, '%'))")
    List<Supplier> findByEmail(@Param("email") String email);
}
