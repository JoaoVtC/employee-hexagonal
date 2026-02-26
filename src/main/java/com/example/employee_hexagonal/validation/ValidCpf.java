package com.example.employee_hexagonal.validation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;



@Target({ElementType.FIELD, ElementType.PARAMETER})  // Onde pode ser usada
@Retention(RetentionPolicy.RUNTIME)                   // Disponível em runtime
@Documented                                            // Aparece no Javadoc
@Constraint(validatedBy = CpfValidator.class)          // LIGA à classe validator
public @interface ValidCpf {
    String message() default "CPF inválido";           // Mensagem de erro padrão
    Class<?>[] groups() default {};                    // Grupos de validação
    Class<? extends Payload>[] payload() default {};  // Metadados (severidade)
}