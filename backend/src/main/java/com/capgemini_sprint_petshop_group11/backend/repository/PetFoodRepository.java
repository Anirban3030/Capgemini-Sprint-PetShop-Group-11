package com.capgemini_sprint_petshop_group11.backend.repository;

import com.capgemini_sprint_petshop_group11.backend.entity.PetFood;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PetFoodRepository extends JpaRepository<PetFood, Long> {
    @Query("SELECT p FROM PetFood p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<PetFood> findByName(@Param("name") String name);

    @Query("SELECT p FROM PetFood p WHERE LOWER(p.brand) LIKE LOWER(CONCAT('%', :brand, '%'))")
    List<PetFood> findByBrand(@Param("brand") String brand);

    @Query("SELECT p FROM PetFood p WHERE LOWER(p.type) LIKE LOWER(CONCAT('%', :type, '%'))")
    List<PetFood> findByType(@Param("type") String type);

    List<PetFood> findByQuantity(Integer quantity);
}
