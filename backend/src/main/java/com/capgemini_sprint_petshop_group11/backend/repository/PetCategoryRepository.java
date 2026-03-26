package com.capgemini_sprint_petshop_group11.backend.repository;

import com.capgemini_sprint_petshop_group11.backend.entity.PetCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PetCategoryRepository extends JpaRepository<PetCategory, Long> {
    PetCategory findByName(String name);
}
