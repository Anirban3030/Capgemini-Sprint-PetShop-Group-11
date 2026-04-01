package com.capgemini_sprint_petshop_group11.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.capgemini_sprint_petshop_group11.backend.entity.GroomingService;

@Repository
public interface GroomingServiceRepository
        extends JpaRepository<GroomingService, Long>, JpaSpecificationExecutor<GroomingService> {
    @Query("SELECT g FROM GroomingService g WHERE LOWER(g.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<GroomingService> findByName(@Param("name") String name);

    List<GroomingService> findByPrice(Double price);

    List<GroomingService> findByAvailable(Boolean available);
}
