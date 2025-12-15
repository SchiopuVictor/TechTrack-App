package com.techtrack.exception;

public class EchipamentStareNotFoundException extends RuntimeException {
    public EchipamentStareNotFoundException() {
        super("Equipment with this status was not found!!");
    }
}
