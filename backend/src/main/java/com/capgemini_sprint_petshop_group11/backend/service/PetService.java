package com.capgemini_sprint_petshop_group11.backend.service;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;

import com.capgemini_sprint_petshop_group11.backend.dto.GroomingServiceDTO;
import com.capgemini_sprint_petshop_group11.backend.dto.PetDTO;
import com.capgemini_sprint_petshop_group11.backend.dto.VaccinationDTO;

public interface PetService {
    List<PetDTO> getAll();
    PetDTO getById(Long id);
    PetDTO create(PetDTO dto);
    PetDTO update(Long id, PetDTO dto);
    PetDTO patch(Long id, Map<String, Object> fields);
    PetDTO updatePetPrice(Long id, Double price);
    List<PetDTO> getPetsByCategory(String categoryName);
    List<PetDTO> getPetsByBreed(String breed);
    List<PetDTO> getPetsByAge(Integer age);
    List<GroomingServiceDTO> getPetGroomingServices(Long id);
    List<VaccinationDTO> getPetVaccinations(Long id);
    Page<PetDTO> getPaginated(int page, int size, String sortField, String sortDir,
            String filterField, String filterOp, String filterValue);
}
