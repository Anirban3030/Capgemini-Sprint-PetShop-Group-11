package com.capgemini_sprint_petshop_group11.backend.repository;

import com.capgemini_sprint_petshop_group11.backend.entity.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PetRepository extends JpaRepository<Pet, Long> {
    List<Pet> findByCategoryName(String name);

    List<Pet> findByBreed(String breed);

    List<Pet> findByAge(Integer age);
}
