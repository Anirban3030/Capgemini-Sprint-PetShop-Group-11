package com.capgemini_sprint_petshop_group11.backend.repository;

import com.capgemini_sprint_petshop_group11.backend.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long> {
    List<Supplier> findByName(String name);

    List<Supplier> findByContactPerson(String contactPerson);

    List<Supplier> findByPhoneNumber(String phoneNumber);

    List<Supplier> findByEmail(String email);
}
