package com.capgemini_sprint_petshop_group11.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class PetDTO {
    private Long petId;
    private String name;
    private String breed;
    private Integer age;
    private Double price;
    private String description;
    private String imageUrl;
    private Long categoryId; // simplified relationship


}
