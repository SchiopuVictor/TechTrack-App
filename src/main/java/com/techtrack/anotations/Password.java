package com.techtrack.anotations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PasswordValidation.class)
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Password {
    String message() default "Password incorrect";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

}
