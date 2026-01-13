package com.dev.employeemanagement.service;

import com.dev.employeemanagement.model.Employee;
import com.dev.employeemanagement.dto.EmployeeRequestDto;

import java.util.List;

public interface EmployeeService {

    Employee createEmployee(EmployeeRequestDto dto);

    List<Employee> getAllEmployees();

    Employee getEmployeeById(Long id);

    Employee updateEmployee(Long id, EmployeeRequestDto dto);

    void deleteEmployee(Long id);
}
