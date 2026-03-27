package com.capgemini_sprint_petshop_group11.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {
    private Long employeeId;
    private String firstName;
    private String lastName;
    private String position;
    private Date hireDate;
    private String phoneNumber;
    private String email;
    private AddressDTO address;

}
