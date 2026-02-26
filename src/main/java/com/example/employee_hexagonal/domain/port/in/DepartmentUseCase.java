package com.example.employee_hexagonal.domain.port.in;

import com.example.employee_hexagonal.domain.model.Department;
import java.util.List;

public interface DepartmentUseCase {
    List<Department> findAll();
}
