package com.example.employee_hexagonal.domain.port.out;

import java.util.List;
import java.util.Optional;

import com.example.employee_hexagonal.domain.model.Employee;

public interface EmployeeRepositoryPort {

    Employee save(Employee employee);

    Optional<Employee> findById(Long id);
    
    boolean existsById(Long id);

    List<Employee> findAll();

    void deleteById(Long id);

    Optional<Employee> findByEmail(String email);

    boolean existsByEmail(String email);    
}
