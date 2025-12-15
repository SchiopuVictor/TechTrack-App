package com.techtrack.exception;

public class AngajatFullNameNotFoundException extends RuntimeException {
    public AngajatFullNameNotFoundException() {
        super("No employee with such a first and last name was found!");
    }
}
