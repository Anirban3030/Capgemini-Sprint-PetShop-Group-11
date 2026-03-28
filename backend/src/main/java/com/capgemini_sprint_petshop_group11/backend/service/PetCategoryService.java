package com.capgemini_sprint_petshop_group11.backend.service;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;

import com.capgemini_sprint_petshop_group11.backend.dto.PetCategoryDTO;

public interface PetCategoryService {
    List<PetCategoryDTO> getAll();

    PetCategoryDTO getById(Long id);

    PetCategoryDTO create(PetCategoryDTO dto);

    PetCategoryDTO update(Long id, PetCategoryDTO dto);

    PetCategoryDTO patch(Long id, Map<String, Object> fields);

    Page<PetCategoryDTO> getPaginated(int page, int size, String sortField, String sortDir,
                                       String filterField, String filterOp, String filterValue);
}
