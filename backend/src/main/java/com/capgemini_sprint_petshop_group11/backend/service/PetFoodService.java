package com.capgemini_sprint_petshop_group11.backend.service;

import com.capgemini_sprint_petshop_group11.backend.dto.PetFoodDTO;
import java.util.List;
import java.util.Map;
import org.springframework.data.domain.Page;

public interface PetFoodService {
    List<PetFoodDTO> getAll();
    PetFoodDTO getById(Long id);
    PetFoodDTO create(PetFoodDTO dto);
    PetFoodDTO update(Long id, PetFoodDTO dto);
    PetFoodDTO patch(Long id, Map<String, Object> fields);
    List<PetFoodDTO> getByName(String name);
    List<PetFoodDTO> getByBrand(String brand);
    List<PetFoodDTO> getByType(String type);
    List<PetFoodDTO> getByQuantity(Integer quantity);
    Page<PetFoodDTO> getPaginated(int page, int size, String sortField, String sortDir);
}
