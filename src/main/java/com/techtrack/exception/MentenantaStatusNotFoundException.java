package com.techtrack.exception;

public class MentenantaStatusNotFoundException extends RuntimeException {
    public MentenantaStatusNotFoundException() {
        super("Status for this maintenance was not found!!");
    }
}
