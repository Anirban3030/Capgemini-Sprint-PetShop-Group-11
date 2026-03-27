package com.capgemini_sprint_petshop_group11.backend.service;

import com.capgemini_sprint_petshop_group11.backend.dto.VaccinationDTO;
import com.capgemini_sprint_petshop_group11.backend.entity.Vaccination;
import com.capgemini_sprint_petshop_group11.backend.repository.VaccinationRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;


@Service
@Transactional
@RequiredArgsConstructor
public class VaccinationServiceImpl implements VaccinationService {

    private final VaccinationRepository repository;

    @Override
    public List<VaccinationDTO> getAll() {
        return repository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public VaccinationDTO getById(Long id) {
        Vaccination entity = repository.findById(id).orElseThrow(() -> new RuntimeException("Vaccination not found with id: " + id));
        return mapToDTO(entity);
    }

    @Override
    public VaccinationDTO create(VaccinationDTO dto) {
        Vaccination entity = new Vaccination();
        BeanUtils.copyProperties(dto, entity);
        return mapToDTO(repository.save(entity));
    }

    @Override
    public VaccinationDTO update(Long id, VaccinationDTO dto) {
        Vaccination entity = repository.findById(id).orElseThrow(() -> new RuntimeException("Vaccination not found with id: " + id));
        BeanUtils.copyProperties(dto, entity, "vaccinationId");
        return mapToDTO(repository.save(entity));
    }

    @Override
    public VaccinationDTO patch(Long id, Map<String, Object> fields) {
        Vaccination entity = repository.findById(id).orElseThrow(() -> new RuntimeException("Vaccination not found with id: " + id));
        fields.forEach((key, value) -> {
            switch (key) {
                case "name": entity.setName((String) value); break;
                case "description": entity.setDescription((String) value); break;
                case "price": entity.setPrice(value instanceof Double ? (Double) value : Double.parseDouble(value.toString())); break;
                case "available": entity.setAvailable(value instanceof Boolean ? (Boolean) value : Boolean.parseBoolean(value.toString())); break;
            }
        });
        return mapToDTO(repository.save(entity));
    }

    @Override
    public List<VaccinationDTO> getByName(String name) {
        return repository.findByName(name).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<VaccinationDTO> getByAvailability(Boolean available) {
        return repository.findByAvailable(available).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public Page<VaccinationDTO> getPaginated(int page, int size, String sortField, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortField).descending() : Sort.by(sortField).ascending();
        return repository.findAll(PageRequest.of(page, size, sort)).map(this::mapToDTO);
    }

    private VaccinationDTO mapToDTO(Vaccination entity) {
        VaccinationDTO dto = new VaccinationDTO();
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }
}
