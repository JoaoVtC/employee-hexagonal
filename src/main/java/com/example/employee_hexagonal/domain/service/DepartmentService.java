package com.example.employee_hexagonal.domain.service;

import com.example.employee_hexagonal.domain.model.Department;
import com.example.employee_hexagonal.domain.port.in.DepartmentUseCase;
import com.example.employee_hexagonal.domain.port.out.DepartmentRepositoryPort;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class DepartmentService implements DepartmentUseCase {
    private final DepartmentRepositoryPort departmentRepositoryPort;

    public DepartmentService(DepartmentRepositoryPort departmentRepositoryPort) {
        this.departmentRepositoryPort = departmentRepositoryPort;
    }

    @Override
    public List<Department> findAll() {
        // Supondo que o repository tenha findAll
        return departmentRepositoryPort.findAll();
    }
}
