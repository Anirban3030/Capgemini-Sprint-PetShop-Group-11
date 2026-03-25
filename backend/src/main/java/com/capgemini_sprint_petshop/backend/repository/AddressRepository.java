package com.capgemini_sprint_petshop.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.capgemini_sprint_petshop.backend.entity.Address;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {
}