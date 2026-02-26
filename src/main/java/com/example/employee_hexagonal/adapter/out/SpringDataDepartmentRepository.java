package com.example.employee_hexagonal.adapter.out;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataDepartmentRepository extends JpaRepository<DepartmentJpaEntity, Long> {
	
}
