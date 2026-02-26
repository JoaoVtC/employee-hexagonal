package com.example.employee_hexagonal.adapter.out;

import org.springframework.stereotype.Repository;

import com.example.employee_hexagonal.domain.model.Department;
import com.example.employee_hexagonal.domain.model.Employee;
import com.example.employee_hexagonal.domain.port.out.DepartmentRepositoryPort;

import java.util.List;
import java.util.Optional;

@Repository
public class DepartmentRepository implements DepartmentRepositoryPort {
    private final SpringDataDepartmentRepository springDataDepartmentRepository;

    public DepartmentRepository(SpringDataDepartmentRepository springDataDepartmentRepository) {
        this.springDataDepartmentRepository = springDataDepartmentRepository;
    }

    @Override
    public Optional<Department> findById(Long id) {
        return springDataDepartmentRepository.findById(id)
                .map(DepartmentPersistanceMapper::toDomainModel);
    }

     @Override
    public List<Department> findAll() {
        return springDataDepartmentRepository.findAll().stream()
                .map(DepartmentPersistanceMapper::toDomainModel)
                .toList();
    }

}

