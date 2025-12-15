package com.techtrack.exception;

public class FunctieNotFoundException extends RuntimeException {
    public FunctieNotFoundException() {
        super("The function does not exist!!");
    }
}
