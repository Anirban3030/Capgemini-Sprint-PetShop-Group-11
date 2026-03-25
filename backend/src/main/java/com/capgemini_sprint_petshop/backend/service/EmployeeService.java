package com.capgemini_sprint_petshop.backend.service;

import java.util.List;

import com.capgemini_sprint_petshop.backend.dto.EmployeeDto;
import com.capgemini_sprint_petshop.backend.entity.Employee;

public interface EmployeeService {

    List<Employee> getAllEmployees();

    Employee getEmployeeById(Long id);

    Employee addEmployee(EmployeeDto employeeDto);

    Employee updateEmployee(Long id, EmployeeDto employeeDto);

}