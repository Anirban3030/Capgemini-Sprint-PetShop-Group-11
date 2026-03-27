package com.capgemini_sprint_petshop_group11.backend.service;

import com.capgemini_sprint_petshop_group11.backend.dto.VaccinationDTO;

import java.util.List;

public interface VaccinationService {
    List<VaccinationDTO> getAll();

    VaccinationDTO getById(Long id);

    VaccinationDTO create(VaccinationDTO dto);

    VaccinationDTO update(Long id, VaccinationDTO dto);

    void delete(Long id);
}
