package com.example.employee_hexagonal.domain.exception;

public class DuplicateEmailException extends RuntimeException {
    public DuplicateEmailException(String email){
        super("Employee with email '" + email + "' already exists");

    }
}
