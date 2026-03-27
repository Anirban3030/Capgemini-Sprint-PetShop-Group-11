package com.capgemini_sprint_petshop_group11.backend.service;

import com.capgemini_sprint_petshop_group11.backend.dto.VaccinationDTO;
import java.util.List;
import java.util.Map;
import org.springframework.data.domain.Page;

public interface VaccinationService {
    List<VaccinationDTO> getAll();
    VaccinationDTO getById(Long id);
    VaccinationDTO create(VaccinationDTO dto);
    VaccinationDTO update(Long id, VaccinationDTO dto);
    VaccinationDTO patch(Long id, Map<String, Object> fields);
    List<VaccinationDTO> getByName(String name);
    List<VaccinationDTO> getByAvailability(Boolean available);
    Page<VaccinationDTO> getPaginated(int page, int size, String sortField, String sortDir);
}
