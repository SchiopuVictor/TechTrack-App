package com.techtrack.exception;

public class DepartamentNameNotFoundException extends RuntimeException {
    public DepartamentNameNotFoundException() {
        super("The name was not found!!");
    }
}
