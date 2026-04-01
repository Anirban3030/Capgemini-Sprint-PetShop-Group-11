package com.capgemini_sprint_petshop_group11.backend.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SupplierDTO {
    private Long supplierId;

    @NotBlank(message = "Name is mandatory")
    @Size(max = 100, message = "Name must be under 100 characters")
    private String name;

    @NotBlank(message = "Contact person is mandatory")
    @Size(max = 50, message = "Contact person must be under 50 characters")
    private String contactPerson;

    @NotBlank(message = "Phone number is mandatory")
    @Size(max = 20, message = "Phone number must be under 20 characters")
    private String phoneNumber;

    @NotBlank(message = "Email is mandatory")
    @Email(message = "Email should be valid")
    @Size(max = 100, message = "Email must be under 100 characters")
    private String email;

    @Valid
    private AddressDTO address;

}
