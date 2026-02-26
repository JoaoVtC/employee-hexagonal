package com.example.employee_hexagonal.config;

import com.example.employee_hexagonal.adapter.out.DepartmentJpaEntity;
import com.example.employee_hexagonal.adapter.out.EmployeeJpaEntity;
import com.example.employee_hexagonal.adapter.out.SpringDataDepartmentRepository;
import com.example.employee_hexagonal.adapter.out.SpringDataEmployeeRepository;
import jakarta.annotation.PostConstruct;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

@Component
public class DataInitializer {
    private final SpringDataDepartmentRepository departmentRepository;
    private final SpringDataEmployeeRepository employeeRepository;

    public DataInitializer(SpringDataDepartmentRepository departmentRepository, SpringDataEmployeeRepository employeeRepository) {
        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
    }

    @PostConstruct
    public void init() {
        if (departmentRepository.count() == 0) {
            DepartmentJpaEntity tecnologia = departmentRepository.save(new DepartmentJpaEntity("Tecnologia"));
            DepartmentJpaEntity rh = departmentRepository.save(new DepartmentJpaEntity("RH"));
            DepartmentJpaEntity financeiro = departmentRepository.save(new DepartmentJpaEntity("Financeiro"));

            // Populando funcionários
            EmployeeJpaEntity emp1 = new EmployeeJpaEntity();
            emp1.setName("João Silva");
            emp1.setEmail("joao.silva@email.com");
            emp1.setCpf("123.456.789-00");
            emp1.setSalary(new java.math.BigDecimal("5000.00"));
            emp1.setDepartment(tecnologia);
            emp1.setCreatedAt(LocalDateTime.now());
            emp1.setUpdatedAt(LocalDateTime.now());
            employeeRepository.save(emp1);

            EmployeeJpaEntity emp2 = new EmployeeJpaEntity();
            emp2.setName("Maria Souza");
            emp2.setEmail("maria.souza@email.com");
            emp2.setCpf("987.654.321-00");
            emp2.setSalary(new java.math.BigDecimal("4500.00"));
            emp2.setDepartment(rh);
            emp2.setCreatedAt(LocalDateTime.now());
            emp2.setUpdatedAt(LocalDateTime.now());
            employeeRepository.save(emp2);

            EmployeeJpaEntity emp3 = new EmployeeJpaEntity();
            emp3.setName("Carlos Lima");
            emp3.setEmail("carlos.lima@email.com");
            emp3.setCpf("111.222.333-44");
            emp3.setSalary(new java.math.BigDecimal("6000.00"));
            emp3.setDepartment(financeiro);
            emp3.setCreatedAt(LocalDateTime.now());
            emp3.setUpdatedAt(LocalDateTime.now());
            employeeRepository.save(emp3);
        }
    }
}
