package com.capgemini_sprint_petshop_group11.backend.service;

import com.capgemini_sprint_petshop_group11.backend.dto.PetFoodDTO;
import com.capgemini_sprint_petshop_group11.backend.entity.PetFood;
import com.capgemini_sprint_petshop_group11.backend.repository.PetFoodRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;


@Service
@Transactional
@RequiredArgsConstructor
public class PetFoodServiceImpl implements PetFoodService {

    private final PetFoodRepository repository;

    @Override
    public List<PetFoodDTO> getAll() {
        return repository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public PetFoodDTO getById(Long id) {
        PetFood entity = repository.findById(id).orElseThrow(() -> new RuntimeException("PetFood not found with id: " + id));
        return mapToDTO(entity);
    }

    @Override
    public PetFoodDTO create(PetFoodDTO dto) {
        PetFood entity = new PetFood();
        BeanUtils.copyProperties(dto, entity);
        return mapToDTO(repository.save(entity));
    }

    @Override
    public PetFoodDTO update(Long id, PetFoodDTO dto) {
        PetFood entity = repository.findById(id).orElseThrow(() -> new RuntimeException("PetFood not found with id: " + id));
        BeanUtils.copyProperties(dto, entity, "foodId");
        return mapToDTO(repository.save(entity));
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<PetFoodDTO> getByName(String name) {
        return repository.findByName(name).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<PetFoodDTO> getByBrand(String brand) {
        return repository.findByBrand(brand).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<PetFoodDTO> getByType(String type) {
        return repository.findByType(type).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<PetFoodDTO> getByQuantity(Integer quantity) {
        return repository.findByQuantity(quantity).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    private PetFoodDTO mapToDTO(PetFood entity) {
        PetFoodDTO dto = new PetFoodDTO();
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }
}
