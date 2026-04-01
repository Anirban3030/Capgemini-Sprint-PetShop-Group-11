package com.capgemini_sprint_petshop_group11.backend.dto;

import jakarta.validation.Valid;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDTO {
    private Long customerId;

    @Size(max = 50)
    @NotBlank(message = "First name is mandatory")
    private String firstName;

    @Size(max = 50)
    @NotBlank(message = "Last name is mandatory")
    private String lastName;

    @Size(max = 20)
    @NotBlank(message = "Email is mandatory")
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(message = "Phone number is mandatory")
    private String phoneNumber;

    @Valid
    private AddressDTO address;

    private java.util.List<TransactionDTO> transactions;

}