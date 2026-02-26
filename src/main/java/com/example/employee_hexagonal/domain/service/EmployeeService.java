package com.example.employee_hexagonal.domain.service;

import com.example.employee_hexagonal.domain.exception.EmployeeNotFoundException;
import com.example.employee_hexagonal.domain.exception.DuplicateEmailException;


import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.employee_hexagonal.adapter.in.DTO.EmployeeRequest;
import com.example.employee_hexagonal.adapter.in.DTO.EmployeeResponse;
import com.example.employee_hexagonal.adapter.in.mapper.EmployeeMapper;
import com.example.employee_hexagonal.domain.model.Department;
import com.example.employee_hexagonal.domain.model.Employee;
import com.example.employee_hexagonal.domain.port.in.EmployeeUseCase;
import com.example.employee_hexagonal.domain.port.out.DepartmentRepositoryPort;
import com.example.employee_hexagonal.domain.port.out.EmployeeRepositoryPort;

@Service
public class EmployeeService implements EmployeeUseCase {

    @Autowired
    public EmployeeRepositoryPort employeeRepositoryPort;

    @Autowired
    public DepartmentRepositoryPort departmentRepositoryPort;

    public final EmployeeMapper employeeMapper = new EmployeeMapper();
    
    public EmployeeResponse save(EmployeeRequest employeeRequest){

        if (employeeRepositoryPort.existsByEmail(employeeRequest.email())) {
            throw new DuplicateEmailException(employeeRequest.email());
        }

        Department department = departmentRepositoryPort.findById(employeeRequest.departmentId()).get();

        Employee employee = employeeRepositoryPort.save(employeeMapper.toEntity(employeeRequest, department));

        return new EmployeeResponse(employee.getId(), employee.getName(), employee.getEmail(), employee.getSalary(), employee.getCpf(), employee.getDepartment().getName(), employee.getCreatedAt());
    }

    public List<EmployeeResponse> findAll(){
        return employeeRepositoryPort.findAll().stream().map(employee ->{
            return new EmployeeResponse(employee.getId(), employee.getName(), employee.getEmail(), employee.getSalary(), employee.getCpf(), employee.getDepartment().getName(), employee.getCreatedAt());
    }).toList();
    }

    public EmployeeResponse findById(Long id){
        Employee employee = employeeRepositoryPort.findById(id)
            .orElseThrow(() -> new EmployeeNotFoundException(id));
        return new EmployeeResponse(employee.getId(), employee.getName(), employee.getEmail(), employee.getSalary(), employee.getCpf(), employee.getDepartment().getName(), employee.getCreatedAt());
    }

    public EmployeeResponse update(Long id, EmployeeRequest employeeRequest){
        Employee employeeFinded = employeeRepositoryPort.findById(id)
            .orElseThrow(() -> new EmployeeNotFoundException(id));

        // Verifica se o novo email já existe em outro funcionário
        if (employeeRepositoryPort.existsByEmail(employeeRequest.email()) &&
            !employeeFinded.getEmail().equals(employeeRequest.email())) {
            throw new DuplicateEmailException(employeeRequest.email());
        }

        employeeFinded.setName(employeeRequest.name());
        employeeFinded.setEmail(employeeRequest.email());
        employeeFinded.setSalary(employeeRequest.salary());
        employeeFinded.setCpf(employeeRequest.cpf());

        Department department = departmentRepositoryPort.findById(employeeRequest.departmentId()).get();
        employeeFinded.setDepartment(department);

        Employee updatedEmployee = employeeRepositoryPort.save(employeeFinded);
        return new EmployeeResponse(
            updatedEmployee.getId(),
            updatedEmployee.getName(),
            updatedEmployee.getEmail(),
            updatedEmployee.getSalary(),
            updatedEmployee.getCpf(),
            updatedEmployee.getDepartment().getName(),
            updatedEmployee.getCreatedAt()
        );
    }

    public void deleteById(Long id){
        if (!employeeRepositoryPort.existsById(id)) {
            throw new EmployeeNotFoundException(id);
        }
        employeeRepositoryPort.deleteById(id);
    }
}


