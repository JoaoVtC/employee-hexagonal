package com.example.employee_hexagonal.domain.port.in;

import com.example.employee_hexagonal.adapter.in.DTO.EmployeeRequest;
import com.example.employee_hexagonal.adapter.in.DTO.EmployeeResponse;
import java.util.List;

public interface EmployeeUseCase {
    EmployeeResponse save(EmployeeRequest employeeRequest);
    List<EmployeeResponse> findAll();
    EmployeeResponse findById(Long id);
    EmployeeResponse update(Long id, EmployeeRequest employeeRequest);
    void deleteById(Long id);
}
