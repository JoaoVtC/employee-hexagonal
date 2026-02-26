package com.example.employee_hexagonal.adapter.out;

import com.example.employee_hexagonal.domain.model.Department;

public class DepartmentPersistanceMapper {
    private DepartmentPersistanceMapper() {
        // Utility class
    }

    /**
     * Converte Department (domínio) → DepartmentJpaEntity (JPA).
     */
    public static DepartmentJpaEntity toJpaEntity(Department department) {
        DepartmentJpaEntity entity = new DepartmentJpaEntity();
        entity.setId(department.getId());
        entity.setName(department.getName());
        return entity;
    }

    /**
     * Converte DepartmentJpaEntity (JPA) → Department (domínio).
     */
    public static Department toDomainModel(DepartmentJpaEntity entity) {
        return new Department(
                entity.getId(),
                entity.getName()
        );
    }
}
