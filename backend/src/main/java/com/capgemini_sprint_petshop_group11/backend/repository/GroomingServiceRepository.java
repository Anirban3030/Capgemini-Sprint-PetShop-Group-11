package com.capgemini_sprint_petshop_group11.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.capgemini_sprint_petshop_group11.backend.entity.GroomingService;

@Repository
public interface GroomingServiceRepository extends JpaRepository<GroomingService, Long> {
}
