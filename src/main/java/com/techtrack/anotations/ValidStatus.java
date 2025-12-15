package com.techtrack.anotations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@Constraint(validatedBy = {StatusValidation.class})

public @interface ValidStatus {
    String message() default "this must be completed";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
