package com.capgemini_sprint_petshop_group11.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class PetCategoryDTO {
    private Long categoryId;
    private String name;


}
