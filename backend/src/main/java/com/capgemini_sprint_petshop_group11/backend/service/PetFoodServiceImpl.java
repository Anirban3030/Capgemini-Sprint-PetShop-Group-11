package com.capgemini_sprint_petshop_group11.backend.service;

import com.capgemini_sprint_petshop_group11.backend.dto.PetFoodDTO;
import com.capgemini_sprint_petshop_group11.backend.entity.PetFood;
import com.capgemini_sprint_petshop_group11.backend.repository.PetFoodRepository;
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
    public PetFoodDTO patch(Long id, Map<String, Object> fields) {
        PetFood entity = repository.findById(id).orElseThrow(() -> new RuntimeException("PetFood not found with id: " + id));
        fields.forEach((key, value) -> {
            switch (key) {
                case "name": entity.setName((String) value); break;
                case "brand": entity.setBrand((String) value); break;
                case "type": entity.setType((String) value); break;
                case "quantity": entity.setQuantity(value instanceof Integer ? (Integer) value : Integer.parseInt(value.toString())); break;
                case "price": entity.setPrice(value instanceof Double ? (Double) value : Double.parseDouble(value.toString())); break;
            }
        });
        return mapToDTO(repository.save(entity));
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

    @Override
    public Page<PetFoodDTO> getPaginated(int page, int size, String sortField, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortField).descending() : Sort.by(sortField).ascending();
        return repository.findAll(PageRequest.of(page, size, sort)).map(this::mapToDTO);
    }

    private PetFoodDTO mapToDTO(PetFood entity) {
        PetFoodDTO dto = new PetFoodDTO();
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }
}
