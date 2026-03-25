package com.capgemini_sprint_petshop_group11.backend.dto;
import com.capgemini_sprint_petshop_group11.backend.dto.AddressDTO;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;



@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDTO {
    private Long customerId;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private AddressDTO address;



}
