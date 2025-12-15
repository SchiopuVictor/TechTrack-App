package com.techtrack.exception;

public class EchipamentTipNotFoundException extends RuntimeException {
    public EchipamentTipNotFoundException() {
        super("This type of equipment does not exist!!");
    }
}
