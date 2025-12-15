package com.techtrack.anotations;

import com.techtrack.entity.Stare;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.List;

public class StareValidation implements ConstraintValidator<ValidStare, Stare> {
    public static final List<Stare> STARE= List.of(
            Stare.REPARAT,
            Stare.ACTIV,
            Stare.VANDUT,
            Stare.DEFECTAT);
    @Override
    public boolean isValid(Stare stare, ConstraintValidatorContext constraintValidatorContext) {
        return stare==null|| STARE.contains(stare);
    }
}
