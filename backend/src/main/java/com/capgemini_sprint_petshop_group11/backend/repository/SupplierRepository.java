package com.capgemini_sprint_petshop_group11.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.capgemini_sprint_petshop_group11.backend.entity.Supplier;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long>, JpaSpecificationExecutor<Supplier> {
    List<Supplier> findByName(String name);

    List<Supplier> findByContactPerson(String contactPerson);

    List<Supplier> findByPhoneNumber(String phoneNumber);

    List<Supplier> findByEmail(String email);
}
