package com.capgemini_sprint_petshop_group11.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.capgemini_sprint_petshop_group11.backend.entity.PetCategory;

@Repository
public interface PetCategoryRepository extends JpaRepository<PetCategory, Long> {
    @Query("SELECT pc FROM PetCategory pc WHERE LOWER(pc.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    PetCategory findByName(@Param("name") String name);
}


