package com.example.employee_hexagonal.adapter.out;

import jakarta.persistence.*;

/**
 * Entidade Department — departamento ao qual o funcionário pertence.
 */
@Entity
@Table(name = "departments")
public class DepartmentJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    public DepartmentJpaEntity() {
    }

    public DepartmentJpaEntity(String name) {
        this.name = name;
    }

    // Getters e Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
