package com.capgemini_sprint_petshop_group11.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.capgemini_sprint_petshop_group11.backend.entity.Pet;

@Repository
public interface PetRepository extends JpaRepository<Pet, Long> {
    @Query("SELECT p FROM Pet p WHERE LOWER(p.category.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Pet> findByCategoryName(@Param("name") String name);

    @Query("SELECT p FROM Pet p WHERE LOWER(p.breed) LIKE LOWER(CONCAT('%', :breed, '%'))")
    List<Pet> findByBreed(@Param("breed") String breed);

    List<Pet> findByAge(Integer age);
}


