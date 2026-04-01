package com.capgemini_sprint_petshop_group11.backend.entity;

import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "grooming_services")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GroomingService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "service_id")
    private Long serviceId;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    private Double price;

    @Column(nullable = false)
    private Boolean available = true;

    @ManyToMany(mappedBy = "groomingServices", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Pet> pets;

}
