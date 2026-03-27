package com.capgemini_sprint_petshop_group11.backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "pet_food")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PetFood {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "food_id")
    private Long foodId;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(length = 100)
    private String brand;

    @Column(length = 50)
    private String type;

    private Integer quantity;
    private Double price;

    @ManyToMany(mappedBy = "petFoods")
    @JsonIgnore
    private List<Pet> pets;
}