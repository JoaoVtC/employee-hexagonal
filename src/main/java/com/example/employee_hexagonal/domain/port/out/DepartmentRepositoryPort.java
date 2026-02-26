package com.example.employee_hexagonal.domain.port.out;

import java.util.List;
import java.util.Optional;

import com.example.employee_hexagonal.domain.model.Department;
import com.example.employee_hexagonal.domain.model.Employee;

public interface DepartmentRepositoryPort {
        Optional<Department> findById(Long id);
        List<Department> findAll();

}
