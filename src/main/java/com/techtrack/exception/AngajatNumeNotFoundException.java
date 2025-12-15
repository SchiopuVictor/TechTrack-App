package com.techtrack.exception;

public class AngajatNumeNotFoundException extends RuntimeException {
    public AngajatNumeNotFoundException() {
        super("This name does not exist");
    }
}
