package com.Eruventy.modalviewcontroller.service.impl;

import com.Eruventy.modalviewcontroller.dto.EmployeeDto;
import com.Eruventy.modalviewcontroller.entity.EmployeeEntity;
import com.Eruventy.modalviewcontroller.repositories.EmployeeRepository;
import com.Eruventy.modalviewcontroller.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {

        // Step 1: DTO → Entity
        EmployeeEntity entity = EmployeeEntity.builder()
                .name(employeeDto.getName())
                .email(employeeDto.getEmail())
                .age(employeeDto.getAge())
                .dateOfJoining(employeeDto.getDateOfJoining())
                .isActive(employeeDto.getIsActive())
                .build();

        // Step 2: Save to DB
        EmployeeEntity savedEmployee = employeeRepository.save(entity);

        // Step 3: Entity → DTO
        return EmployeeDto.builder()
                .id(savedEmployee.getId())
                .name(savedEmployee.getName())
                .email(savedEmployee.getEmail())
                .age(savedEmployee.getAge())
                .dateOfJoining(savedEmployee.getDateOfJoining())
                .isActive(savedEmployee.getIsActive())
                .build();
    }

    @Override
    public EmployeeDto updateEmployee(EmployeeDto employeeDto) {
        // Step 1: DTO → Entity (with ID!)
        EmployeeEntity entity = EmployeeEntity.builder()
                .id(employeeDto.getId())
                .name(employeeDto.getName())
                .email(employeeDto.getEmail())
                .age(employeeDto.getAge())
                .dateOfJoining(employeeDto.getDateOfJoining())
                .isActive(employeeDto.getIsActive())
                .build();
        // Step 2: Save to DB
        EmployeeEntity savedEmployee = employeeRepository.save(entity);
        // Step 3: Entity → DTO
        return EmployeeDto.builder()
                .id(savedEmployee.getId())
                .name(savedEmployee.getName())
                .email(savedEmployee.getEmail())
                .age(savedEmployee.getAge())
                .dateOfJoining(savedEmployee.getDateOfJoining())
                .isActive(savedEmployee.getIsActive())
                .build();
    }

    @Override
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);

    }

    @Override
    public List<EmployeeDto> findAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(entity -> EmployeeDto.builder()
                        .id(entity.getId())
                        .name(entity.getName())
                        .email(entity.getEmail())
                        .age(entity.getAge())
                        .dateOfJoining(entity.getDateOfJoining())
                        .isActive(entity.getIsActive())
                        .build())
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeDto findEmployeeById(Long id) {
        EmployeeEntity entity = employeeRepository
                .findById(id)
                .orElseThrow();
        return EmployeeDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .email(entity.getEmail())
                .age(entity.getAge())
                .dateOfJoining(entity.getDateOfJoining())
                .isActive(entity.getIsActive())
                .build();
    }

    @Override
    public EmployeeDto findEmployeeByName(String name) {
        EmployeeEntity entity = employeeRepository.findByName(name);
        return EmployeeDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .email(entity.getEmail())
                .age(entity.getAge())
                .dateOfJoining(entity.getDateOfJoining())
                .isActive(entity.getIsActive())
                .build();
    }

    @Override
    public List<EmployeeDto> findAllEmployeeByName(String name) {
        return employeeRepository.findAllByName(name)
                .stream()
                .map(entity -> EmployeeDto.builder()
                        .id(entity.getId())
                        .name(entity.getName())
                        .email(entity.getEmail())
                        .age(entity.getAge())
                        .dateOfJoining(entity.getDateOfJoining())
                        .isActive(entity.getIsActive())
                        .build())
                .collect(Collectors.toList());
    }
}