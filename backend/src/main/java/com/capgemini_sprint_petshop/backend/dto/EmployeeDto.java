package com.capgemini_sprint_petshop.backend.dto;

import java.util.Date;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@Valid
public class EmployeeDto {

    @NotEmpty(message = "First name cannot be empty")
    private String firstName;

    @NotEmpty(message = "Last name cannot be empty")
    private String lastName;

    @NotEmpty(message = "Email cannot be empty")
    private String email;

    @NotEmpty(message = "Phone number cannot be empty")
    private String phoneNumber;

    @NotEmpty(message = "Position cannot be empty")
    private String position;

    @NotNull(message = "Hire date cannot be null")
    private Date hireDate;

    @Valid
    private AddressDto addressDto;

    // Used to assign pets via the ManyToMany join table
    private List<Long> petIds;
}