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

import com.capgemini_sprint_petshop_group11.backend.dto.GroomingServiceDTO;
import com.capgemini_sprint_petshop_group11.backend.dto.PetDTO;
import com.capgemini_sprint_petshop_group11.backend.dto.VaccinationDTO;
import com.capgemini_sprint_petshop_group11.backend.entity.Pet;
import com.capgemini_sprint_petshop_group11.backend.entity.PetCategory;
import com.capgemini_sprint_petshop_group11.backend.repository.PetCategoryRepository;
import com.capgemini_sprint_petshop_group11.backend.repository.PetRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class PetServiceImpl implements PetService {

    private final PetRepository repository;
    private final PetCategoryRepository categoryRepository;

    @Override
    public List<PetDTO> getAll() {
        return repository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public PetDTO getById(Long id) {
        Pet entity = repository.findById(id).orElseThrow(() -> new RuntimeException("Pet not found with id: " + id));
        return mapToDTO(entity);
    }

    @Override
    public PetDTO create(PetDTO dto) {
        Pet entity = new Pet();
        BeanUtils.copyProperties(dto, entity);
        if (dto.getCategoryId() != null) {
            PetCategory category = categoryRepository.findById(dto.getCategoryId()).orElse(null);
            entity.setCategory(category);
        }
        return mapToDTO(repository.save(entity));
    }

    @Override
    public PetDTO update(Long id, PetDTO dto) {
        Pet entity = repository.findById(id).orElseThrow(() -> new RuntimeException("Pet not found with id: " + id));
        BeanUtils.copyProperties(dto, entity, "petId");
        if (dto.getCategoryId() != null) {
            PetCategory category = categoryRepository.findById(dto.getCategoryId()).orElse(null);
            entity.setCategory(category);
        } else {
            entity.setCategory(null);
        }
        return mapToDTO(repository.save(entity));
    }

    @Override
    public PetDTO patch(Long id, Map<String, Object> fields) {
        Pet entity = repository.findById(id).orElseThrow(() -> new RuntimeException("Pet not found with id: " + id));
        fields.forEach((key, value) -> {
            switch (key) {
                case "name":
                    entity.setName((String) value);
                    break;
                case "breed":
                    entity.setBreed((String) value);
                    break;
                case "age":
                    entity.setAge(value instanceof Integer ? (Integer) value : Integer.parseInt(value.toString()));
                    break;
                case "price":
                    entity.setPrice(value instanceof Double ? (Double) value : Double.parseDouble(value.toString()));
                    break;
                case "description":
                    entity.setDescription((String) value);
                    break;
                case "imageUrl":
                    entity.setImageUrl((String) value);
                    break;
            }
        });
        return mapToDTO(repository.save(entity));
    }

    @Override
    public PetDTO updatePetPrice(Long id, Double price) {
        Pet entity = repository.findById(id).orElseThrow(() -> new RuntimeException("Pet not found with id: " + id));
        entity.setPrice(price);
        return mapToDTO(repository.save(entity));
    }

    @Override
    public List<PetDTO> getPetsByCategory(String categoryName) {
        return repository.findByCategoryName(categoryName).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<PetDTO> getPetsByBreed(String breed) {
        return repository.findByBreed(breed).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<PetDTO> getPetsByAge(Integer age) {
        return repository.findByAge(age).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<GroomingServiceDTO> getPetGroomingServices(Long id) {
        Pet entity = repository.findById(id).orElseThrow(() -> new RuntimeException("Pet not found with id: " + id));
        return entity.getGroomingServices().stream().map(s -> {
            GroomingServiceDTO dto = new GroomingServiceDTO();
            BeanUtils.copyProperties(s, dto);
            return dto;
        }).collect(Collectors.toList());
    }

    @Override
    public List<VaccinationDTO> getPetVaccinations(Long id) {
        Pet entity = repository.findById(id).orElseThrow(() -> new RuntimeException("Pet not found with id: " + id));
        return entity.getVaccinations().stream().map(v -> {
            VaccinationDTO dto = new VaccinationDTO();
            BeanUtils.copyProperties(v, dto);
            return dto;
        }).collect(Collectors.toList());
    }

    @Override
    public Page<PetDTO> getPaginated(int page, int size, String sortField, String sortDir,
            String filterField, String filterOp, String filterValue) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortField).descending() : Sort.by(sortField).ascending();
        if (filterField != null && !filterField.isBlank() && filterValue != null && !filterValue.isBlank()) {
            org.springframework.data.jpa.domain.Specification<Pet> spec = new com.capgemini_sprint_petshop_group11.backend.repository.GenericSpecification<Pet>(
                    filterField, filterOp, filterValue);
            return repository.findAll(spec, PageRequest.of(page, size, sort)).map(this::mapToDTO);
        }
        return repository.findAll(PageRequest.of(page, size, sort)).map(this::mapToDTO);
    }

    private PetDTO mapToDTO(Pet entity) {
        PetDTO dto = new PetDTO();
        BeanUtils.copyProperties(entity, dto);
        if (entity.getCategory() != null) {
            dto.setCategoryId(entity.getCategory().getCategoryId());
        }
        return dto;
    }
}
