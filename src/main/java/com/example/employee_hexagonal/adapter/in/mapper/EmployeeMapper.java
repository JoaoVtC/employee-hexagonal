package com.example.employee_hexagonal.adapter.in.mapper;

import com.example.employee_hexagonal.adapter.in.DTO.EmployeeRequest;
import com.example.employee_hexagonal.adapter.in.DTO.EmployeeResponse;
import com.example.employee_hexagonal.domain.model.Department;
import com.example.employee_hexagonal.domain.model.Employee;

public class EmployeeMapper {
    public Employee toEntity(EmployeeRequest employeeRequest, Department department){
        Employee employee = new Employee();
        employee.setName(employeeRequest.name());
        employee.setCpf(employeeRequest.cpf());
        employee.setEmail(employeeRequest.email());
        employee.setSalary(employeeRequest.salary());
        employee.setDepartment(department);

        return employee;



    }

    public EmployeeResponse toResponse(Employee employee){
        EmployeeResponse employeeResponse = new EmployeeResponse(employee.getId(), employee.getName(), employee.getEmail(), employee.getSalary(), employee.getCpf(), employee.getDepartment().getName(), employee.getCreatedAt());

        return employeeResponse;
    }
}
