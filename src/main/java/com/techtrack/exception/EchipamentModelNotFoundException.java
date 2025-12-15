package com.techtrack.exception;

public class EchipamentModelNotFoundException extends RuntimeException {
    public EchipamentModelNotFoundException() {
        super("This equipment model does not exist!!");
    }
}
