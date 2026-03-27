package com.capgemini_sprint_petshop_group11.backend.service;

import com.capgemini_sprint_petshop_group11.backend.dto.PetCategoryDTO;

import java.util.List;

public interface PetCategoryService {
    List<PetCategoryDTO> getAll();

    PetCategoryDTO getById(Long id);

    PetCategoryDTO create(PetCategoryDTO dto);

    PetCategoryDTO update(Long id, PetCategoryDTO dto);

    void delete(Long id);
}
