package com.capgemini_sprint_petshop_group11.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.capgemini_sprint_petshop_group11.backend.entity.PetCategory;

@Repository
public interface PetCategoryRepository extends JpaRepository<PetCategory, Long>, JpaSpecificationExecutor<PetCategory> {
    PetCategory findByName(String name);
}
