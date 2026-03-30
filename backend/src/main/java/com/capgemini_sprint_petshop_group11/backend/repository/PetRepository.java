package com.capgemini_sprint_petshop_group11.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.capgemini_sprint_petshop_group11.backend.entity.Pet;

@Repository
public interface PetRepository extends JpaRepository<Pet, Long>, JpaSpecificationExecutor<Pet> {
    List<Pet> findByCategoryName(String name);
    List<Pet> findByBreed(String breed);
    List<Pet> findByAge(Integer age);
}
