package com.capgemini_sprint_petshop_group11.backend.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PetDTO {

    private Long petId;

    @NotBlank(message = "Pet name is mandatory")
    @Size(max = 50, message = "Name must be under 50 characters")
    private String name;

    @NotBlank(message = "Breed is mandatory")
    @Size(max = 50, message = "Breed must be under 50 characters")
    private String breed;

    @Min(value = 0, message = "Age cannot be negative")
    @Max(value = 30, message = "Please provide a realistic age")
    private Integer age;

    @NotNull(message = "Price is mandatory")
    @DecimalMin(value = "0.01", message = "Price must be greater than zero")
    @Digits(integer = 8, fraction = 2, message = "Price must have up to 8 integer digits and 2 decimals")
    private Double price;

    @Size(max = 500, message = "Description is too long")
    private String description;

    @Size(max = 255, message = "Image URL must be under 255 characters")
    @Pattern(regexp = "^(https?://).+", message = "Image URL must start with http:// or https://")
    private String imageUrl;

    @NotNull(message = "Category ID is required to link the pet")
    private Long categoryId;
}