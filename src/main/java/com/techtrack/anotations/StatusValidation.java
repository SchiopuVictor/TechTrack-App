package com.techtrack.anotations;

import com.techtrack.entity.Status;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.List;

public class StatusValidation implements ConstraintValidator<ValidStatus, Status> {
    public static final List<Status> statuses = List.of(
            Status.In_Reparatie,
            Status.Neinceput,
            Status.Reparat,
            Status.Anulat);
    @Override
    public boolean isValid(Status status, ConstraintValidatorContext constraintValidatorContext) {
        return status==null || statuses.contains(status);
    }
}
