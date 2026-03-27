package com.capgemini_sprint_petshop_group11.backend.service;

import com.capgemini_sprint_petshop_group11.backend.dto.GroomingServiceDTO;

import java.util.List;

public interface GroomingServiceService {
    List<GroomingServiceDTO> getAll();

    GroomingServiceDTO getById(Long id);

    GroomingServiceDTO create(GroomingServiceDTO dto);

    GroomingServiceDTO update(Long id, GroomingServiceDTO dto);

    void delete(Long id);
}
