package com.capgemini_sprint_petshop_group11.backend.dto;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.validation.constraints.*;



@Data
@NoArgsConstructor
@AllArgsConstructor
public class PetFoodDTO {
    private Long foodId;

    @NotBlank(message = "Name is mandatory")
    @Size(max = 255, message = "Name must be under 255 characters")
    private String name;

    @NotBlank(message = "Brand is mandatory")
    @Size(max = 100, message = "Brand must be under 100 characters")
    private String brand;

    @NotBlank(message = "Type is mandatory")
    @Size(max = 50, message = "Type must be under 50 characters")
    private String type;

    @NotNull(message = "Quantity is mandatory")
    @Min(value = 0, message = "Quantity must be non-negative")
    private Integer quantity;

    @NotNull(message = "Price is mandatory")
    @DecimalMin(value = "0.0", message = "Price must be positive")
    @Digits(integer = 8, fraction = 2, message = "Price must have up to 8 integer digits and 2 decimal places")
    private Double price;
}
