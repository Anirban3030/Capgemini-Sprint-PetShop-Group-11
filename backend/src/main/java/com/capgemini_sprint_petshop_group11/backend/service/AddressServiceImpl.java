package com.capgemini_sprint_petshop_group11.backend.service;

import com.capgemini_sprint_petshop_group11.backend.dto.AddressDTO;
import com.capgemini_sprint_petshop_group11.backend.entity.Address;
import com.capgemini_sprint_petshop_group11.backend.repository.AddressRepository;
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
public class AddressServiceImpl implements AddressService {

    private final AddressRepository repository;

    @Override
    public List<AddressDTO> getAll() {
        return repository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public AddressDTO getById(Long id) {
        Address entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Address not found with id: " + id));
        return mapToDTO(entity);
    }

    @Override
    public AddressDTO create(AddressDTO dto) {
        Address entity = new Address();
        BeanUtils.copyProperties(dto, entity);
        return mapToDTO(repository.save(entity));
    }

    @Override
    public AddressDTO update(Long id, AddressDTO dto) {
        Address entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Address not found with id: " + id));
        BeanUtils.copyProperties(dto, entity, "addressId");
        return mapToDTO(repository.save(entity));
    }

    @Override
    public AddressDTO patch(Long id, Map<String, Object> fields) {
        Address entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Address not found with id: " + id));
        fields.forEach((key, value) -> {
            switch (key) {
                case "street":
                    entity.setStreet((String) value);
                    break;
                case "city":
                    entity.setCity((String) value);
                    break;
                case "state":
                    entity.setState((String) value);
                    break;
                case "zipCode":
                    entity.setZipCode((String) value);
                    break;
            }
        });
        return mapToDTO(repository.save(entity));
    }

    @Override
    public List<AddressDTO> getByStreet(String street) {

        List<Address> addresses = repository.findByStreet(street);

        if (addresses.isEmpty()) {
            throw new RuntimeException("No addresses found with street: " + street);
        }

        return addresses.stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<AddressDTO> getByCity(String city) {

        List<Address> addresses = repository.findByCity(city);

        if (addresses.isEmpty()) {
            throw new RuntimeException("No addresses found with city: " + city);
        }

        return addresses.stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<AddressDTO> getByState(String state) {

        List<Address> addresses = repository.findByState(state);

        if (addresses.isEmpty()) {
            throw new RuntimeException("No addresses found with state: " + state);
        }

        return addresses.stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<AddressDTO> getByZipCode(String zipCode) {

        List<Address> addresses = repository.findByZipCode(zipCode);

        if (addresses.isEmpty()) {
            throw new RuntimeException("No addresses found with zip code: " + zipCode);
        }

        return addresses.stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Page<AddressDTO> getPaginated(int page, int size, String sortField, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortField).descending() : Sort.by(sortField).ascending();
        return repository.findAll(PageRequest.of(page, size, sort)).map(this::mapToDTO);
    }

    private AddressDTO mapToDTO(Address entity) {
        AddressDTO dto = new AddressDTO();
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }
}