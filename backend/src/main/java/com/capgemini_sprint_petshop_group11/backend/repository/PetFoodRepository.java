package com.capgemini_sprint_petshop_group11.backend.repository;

import com.capgemini_sprint_petshop_group11.backend.entity.PetFood;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PetFoodRepository extends JpaRepository<PetFood, Long> {
    List<PetFood> findByName(String name);

    List<PetFood> findByBrand(String brand);

    List<PetFood> findByType(String type);

    List<PetFood> findByQuantity(Integer quantity);
}
