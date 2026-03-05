package com.Eruventy.modalviewcontroller.service;

import com.Eruventy.modalviewcontroller.dto.EmployeeDto;

import java.util.List;

public interface EmployeeService {
    EmployeeDto createEmployee(EmployeeDto employeeDto);
    EmployeeDto updateEmployee(EmployeeDto employeeDto);
    void deleteEmployee(Long id);
    List<EmployeeDto> findAllEmployees();
    EmployeeDto findEmployeeById(Long id);
    EmployeeDto findEmployeeByName(String name);
    List<EmployeeDto> findAllEmployeeByName(String name);

}