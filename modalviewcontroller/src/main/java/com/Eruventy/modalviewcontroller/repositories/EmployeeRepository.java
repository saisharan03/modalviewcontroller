package com.Eruventy.modalviewcontroller.repositories;

import com.Eruventy.modalviewcontroller.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository
        extends JpaRepository<EmployeeEntity, Long> {

    EmployeeEntity findByName(String name);
    List<EmployeeEntity> findAllByName(String name);
}
