package com.capgemini_sprint_petshop_group11.backend.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.Date;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {
    private Long employeeId;

    @NotBlank(message = "First name is mandatory")
    @Size(max = 50, message = "First name must be under 50 characters")
    private String firstName;

    @NotBlank(message = "Last name is mandatory")
    @Size(max = 50, message = "Last name must be under 50 characters")
    private String lastName;

    @NotBlank(message = "Position is mandatory")
    @Size(max = 50, message = "Position must be under 50 characters")
    private String position;

    @PastOrPresent(message = "Hire date cannot be in the future")
    private Date hireDate;

    @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Phone number must be valid (10-15 digits)")
    @Size(max = 10, message = "Phone number must be under 10 characters")
    private String phoneNumber;

    @Email(regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$", message = "Please provide a valid email address")
    @NotBlank(message = "Email is mandatory")
    @Size(max = 100, message = "Email must be under 100 characters")
    private String email;

    @Valid // Triggers validation on AddressDTO fields
    private AddressDTO address;
}