package com.capgemini_sprint_petshop_group11.backend.service;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;

import com.capgemini_sprint_petshop_group11.backend.dto.GroomingServiceDTO;

public interface GroomingServiceService {
    List<GroomingServiceDTO> getAll();

    GroomingServiceDTO getById(Long id);

    GroomingServiceDTO create(GroomingServiceDTO dto);

    GroomingServiceDTO update(Long id, GroomingServiceDTO dto);

    GroomingServiceDTO patch(Long id, Map<String, Object> fields);

    List<GroomingServiceDTO> getByName(String name);

    List<GroomingServiceDTO> getByPrice(Double price);

    List<GroomingServiceDTO> getByAvailability(Boolean available);

    Page<GroomingServiceDTO> getPaginated(int page, int size, String sortField, String sortDir, String filterField,
            String filterOp, String filterValue);
}
