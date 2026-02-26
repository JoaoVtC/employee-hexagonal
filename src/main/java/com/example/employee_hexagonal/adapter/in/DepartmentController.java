package com.example.employee_hexagonal.adapter.in;

import com.example.employee_hexagonal.domain.port.in.DepartmentUseCase;
import com.example.employee_hexagonal.domain.model.Department;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
    private final DepartmentUseCase departmentUseCase;

    public DepartmentController(DepartmentUseCase departmentUseCase) {
        this.departmentUseCase = departmentUseCase;
    }

    @GetMapping
    public List<Department> findAll() {
        return departmentUseCase.findAll();
    }
}
