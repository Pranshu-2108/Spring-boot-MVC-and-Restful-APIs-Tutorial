package com.alphaCoder.pranshu.springBootWebTutorial.annotations;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.ElementType.PARAMETER;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Constraint(validatedBy = { EmployeeRoleValidator.class })
@Target({ METHOD, FIELD, PARAMETER })
@Retention(RUNTIME)
public @interface EmployeeRoleValidation {
    String message() default "Invalid Role";

    Class<?>[] groups() default { };

    Class<? extends Payload>[] payload() default { };
}
