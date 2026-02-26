package com.example.employee_hexagonal.adapter.out;

import org.springframework.stereotype.Repository;

import com.example.employee_hexagonal.domain.model.Employee;
import com.example.employee_hexagonal.domain.port.out.EmployeeRepositoryPort;

import java.util.Optional;
import java.util.List;

@Repository
public class EmployeeRepository implements EmployeeRepositoryPort {

    private final SpringDataEmployeeRepository springDataRepository;

    public EmployeeRepository(SpringDataEmployeeRepository springDataRepository) {
        this.springDataRepository = springDataRepository;
    }

    @Override
    public Employee save(Employee employee) {
        EmployeeJpaEntity entity = EmployeePersistenceMapper.toJpaEntity(employee);
        EmployeeJpaEntity saved = springDataRepository.save(entity);
        return EmployeePersistenceMapper.toDomainModel(saved);
    }

    @Override
    public Optional<Employee> findById(Long id) {
        return springDataRepository.findById(id)
                .map(EmployeePersistenceMapper::toDomainModel);
    }

    @Override
    public boolean existsById(Long id) {
        return springDataRepository.existsById(id);
    }

    @Override
    public List<Employee> findAll() {
        return springDataRepository.findAll().stream()
                .map(EmployeePersistenceMapper::toDomainModel)
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        springDataRepository.deleteById(id);
    }

    @Override
    public Optional<Employee> findByEmail(String email) {
        return springDataRepository.findByEmail(email)
                .map(EmployeePersistenceMapper::toDomainModel);
    }

    @Override
    public boolean existsByEmail(String email) {
        return springDataRepository.existsByEmail(email);
    }
}
