package com.capgemini_sprint_petshop_group11.backend.service;

import com.capgemini_sprint_petshop_group11.backend.dto.GroomingServiceDTO;
import com.capgemini_sprint_petshop_group11.backend.dto.PetDTO;
import com.capgemini_sprint_petshop_group11.backend.dto.VaccinationDTO;

import java.util.List;

public interface PetService {
    List<PetDTO> getAll();

    PetDTO getById(Long id);

    PetDTO create(PetDTO dto);

    PetDTO update(Long id, PetDTO dto);

    void delete(Long id);

    PetDTO updatePetPrice(Long id, Double price);

    List<PetDTO> getPetsByCategory(String categoryName);

    List<PetDTO> getPetsByBreed(String breed);

    List<PetDTO> getPetsByAge(Integer age);

    List<GroomingServiceDTO> getPetGroomingServices(Long id);

    List<VaccinationDTO> getPetVaccinations(Long id);
}
