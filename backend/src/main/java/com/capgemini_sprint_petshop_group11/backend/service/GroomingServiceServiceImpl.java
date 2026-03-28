package com.capgemini_sprint_petshop_group11.backend.service;

import com.capgemini_sprint_petshop_group11.backend.exception.ResourceNotFoundException;

import com.capgemini_sprint_petshop_group11.backend.dto.GroomingServiceDTO;
import com.capgemini_sprint_petshop_group11.backend.entity.GroomingService;
import com.capgemini_sprint_petshop_group11.backend.repository.GroomingServiceRepository;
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
public class GroomingServiceServiceImpl implements GroomingServiceService {

    private final GroomingServiceRepository repository;

    @Override
    public List<GroomingServiceDTO> getAll() {
        return repository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public GroomingServiceDTO getById(Long id) {
        GroomingService entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("GroomingService not found with id: " + id));
        return mapToDTO(entity);
    }

    @Override
    public GroomingServiceDTO create(GroomingServiceDTO dto) {
        GroomingService entity = new GroomingService();
        BeanUtils.copyProperties(dto, entity);
        return mapToDTO(repository.save(entity));
    }

    @Override
    public GroomingServiceDTO update(Long id, GroomingServiceDTO dto) {
        GroomingService entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("GroomingService not found with id: " + id));
        BeanUtils.copyProperties(dto, entity, "serviceId");
        return mapToDTO(repository.save(entity));
    }

    @Override
    public GroomingServiceDTO patch(Long id, Map<String, Object> fields) {
        GroomingService entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("GroomingService not found with id: " + id));
        fields.forEach((key, value) -> {
            switch (key) {
                case "name":
                    entity.setName((String) value);
                    break;
                case "description":
                    entity.setDescription((String) value);
                    break;
                case "price":
                    entity.setPrice(value instanceof Double ? (Double) value : Double.parseDouble(value.toString()));
                    break;
                case "available":
                    entity.setAvailable(
                            value instanceof Boolean ? (Boolean) value : Boolean.parseBoolean(value.toString()));
                    break;
            }
        });
        return mapToDTO(repository.save(entity));
    }

    @Override
    public List<GroomingServiceDTO> getByName(String name) {
        return repository.findByName(name).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<GroomingServiceDTO> getByPrice(Double price) {
        return repository.findByPrice(price).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<GroomingServiceDTO> getByAvailability(Boolean available) {
        return repository.findByAvailable(available).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public Page<GroomingServiceDTO> getPaginated(int page, int size, String sortField, String sortDir,
            String filterField, String filterOp, String filterValue) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortField).descending() : Sort.by(sortField).ascending();
        if (filterField != null && !filterField.isBlank() && filterValue != null && !filterValue.isBlank()) {
            org.springframework.data.jpa.domain.Specification<GroomingService> spec = new com.capgemini_sprint_petshop_group11.backend.repository.GenericSpecification<GroomingService>(
                    filterField, filterOp, filterValue);
            return repository.findAll(spec, PageRequest.of(page, size, sort)).map(this::mapToDTO);
        }
        return repository.findAll(PageRequest.of(page, size, sort)).map(this::mapToDTO);
    }

    private GroomingServiceDTO mapToDTO(GroomingService entity) {
        GroomingServiceDTO dto = new GroomingServiceDTO();
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }
}
