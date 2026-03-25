package com.capgemini_sprint_petshop_group11.backend.dto;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;



@Data
@NoArgsConstructor
@AllArgsConstructor
public class GroomingServiceDTO {
    private Long serviceId;
    private String name;
    private String description;
    private Double price;
    private Boolean available;



}
