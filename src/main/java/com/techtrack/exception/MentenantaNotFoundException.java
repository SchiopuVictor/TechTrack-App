package com.techtrack.exception;

public class MentenantaNotFoundException extends RuntimeException {
    public MentenantaNotFoundException() {

        super("Mentenant not found");
    }
}
