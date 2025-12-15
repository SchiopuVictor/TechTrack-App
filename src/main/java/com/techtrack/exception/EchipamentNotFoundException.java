package com.techtrack.exception;

public class EchipamentNotFoundException extends RuntimeException {
    public EchipamentNotFoundException() {
        super("Equipment not found!!");
    }
}
