package com.capgemini_sprint_petshop_group11.backend.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.capgemini_sprint_petshop_group11.backend.dto.PetCategoryDTO;
import com.capgemini_sprint_petshop_group11.backend.entity.PetCategory;
import com.capgemini_sprint_petshop_group11.backend.repository.PetCategoryRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class PetCategoryServiceImpl implements PetCategoryService {

    private final PetCategoryRepository repository;

    @Override
    public List<PetCategoryDTO> getAll() {
        return repository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public PetCategoryDTO getById(Long id) {
        PetCategory entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("PetCategory not found with id: " + id));
        return mapToDTO(entity);
    }

    @Override
    public PetCategoryDTO create(PetCategoryDTO dto) {
        PetCategory entity = new PetCategory();
        BeanUtils.copyProperties(dto, entity);
        return mapToDTO(repository.save(entity));
    }

    @Override
    public PetCategoryDTO update(Long id, PetCategoryDTO dto) {
        PetCategory entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("PetCategory not found with id: " + id));
        BeanUtils.copyProperties(dto, entity, "categoryId");
        return mapToDTO(repository.save(entity));
    }

    @Override
    public PetCategoryDTO patch(Long id, Map<String, Object> fields) {
        PetCategory entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("PetCategory not found with id: " + id));
        fields.forEach((key, value) -> {
            switch (key) {
                case "name":
                    entity.setName((String) value);
                    break;
            }
        });
        return mapToDTO(repository.save(entity));
    }

    @Override
    public Page<PetCategoryDTO> getPaginated(int page, int size, String sortField, String sortDir,
            String filterField, String filterOp, String filterValue) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortField).descending() : Sort.by(sortField).ascending();
        if (filterField != null && !filterField.isBlank() && filterValue != null && !filterValue.isBlank()) {
            org.springframework.data.jpa.domain.Specification<PetCategory> spec = new com.capgemini_sprint_petshop_group11.backend.repository.GenericSpecification<PetCategory>(
                    filterField, filterOp, filterValue);
            return repository.findAll(spec, PageRequest.of(page, size, sort)).map(this::mapToDTO);
        }
        return repository.findAll(PageRequest.of(page, size, sort)).map(this::mapToDTO);
    }

    private PetCategoryDTO mapToDTO(PetCategory entity) {
        PetCategoryDTO dto = new PetCategoryDTO();
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }
}
