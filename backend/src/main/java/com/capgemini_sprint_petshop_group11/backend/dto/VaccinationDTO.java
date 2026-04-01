package com.capgemini_sprint_petshop_group11.backend.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VaccinationDTO {

    private Long vaccinationId;

    @NotBlank(message = "Vaccination name is mandatory")
    @Size(max = 100, message = "Name must be under 100 characters")
    private String name;

    @NotBlank(message = "Description is mandatory")
    @Size(max = 500, message = "Description must be under 500 characters")
    private String description;

    @NotNull(message = "Price is mandatory")
    @DecimalMin(value = "0.0", message = "Price cannot be negative")
    @Digits(integer = 8, fraction = 2, message = "Price must have up to 8 integer digits and 2 decimals")
    private Double price;

    @NotNull(message = "Availability status is mandatory")
    private Boolean available;
}