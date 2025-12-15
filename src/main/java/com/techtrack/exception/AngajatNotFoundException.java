package com.techtrack.exception;

public class AngajatNotFoundException extends RuntimeException {
    public AngajatNotFoundException() {

        super("The employee was not found!!!");
    }
}
