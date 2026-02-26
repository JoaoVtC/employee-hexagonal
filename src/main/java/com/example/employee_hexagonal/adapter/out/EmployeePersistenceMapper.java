package com.example.employee_hexagonal.adapter.out;

import com.example.employee_hexagonal.domain.model.Employee;

public class EmployeePersistenceMapper {
    private EmployeePersistenceMapper() {
        // Utility class
    }

    /**
     * Converte Employee (domínio) → EmployeeJpaEntity (JPA).
     */
    public static EmployeeJpaEntity toJpaEntity(Employee employee) {
        EmployeeJpaEntity entity = new EmployeeJpaEntity();
        entity.setId(employee.getId());
        entity.setName(employee.getName());
        entity.setEmail(employee.getEmail());
        entity.setCpf(employee.getCpf());
        entity.setSalary(employee.getSalary());
        entity.setCreatedAt(employee.getCreatedAt());
        entity.setUpdatedAt(employee.getUpdatedAt());
         if (employee.getDepartment() != null) {
        entity.setDepartment(DepartmentPersistanceMapper.toJpaEntity(employee.getDepartment()));
        }
        return entity;
    }

    /**
     * Converte EmployeeJpaEntity (JPA) → Employee (domínio).
     */
    public static Employee toDomainModel(EmployeeJpaEntity entity) {
        return new Employee(
            entity.getId(),
            entity.getName(),
            entity.getEmail(),
            entity.getCpf(),
            entity.getSalary(),
            entity.getDepartment() != null ? DepartmentPersistanceMapper.toDomainModel(entity.getDepartment()) : null,
            entity.getCreatedAt()
        );
    }
}
