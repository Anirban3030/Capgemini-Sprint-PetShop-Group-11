package com.capgemini_sprint_petshop_group11.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VaccinationDTO {
    private Long vaccinationId;
    private String name;
    private String description;
    private Double price;
    private Boolean available;

}
