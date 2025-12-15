package com.techtrack.anotations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class LowercaseValidation implements ConstraintValidator<Lowercase,String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext constraintValidatorContext) {
        if(value==null) return false;

        return value.toLowerCase().matches("[a-z]+");
    }
}
