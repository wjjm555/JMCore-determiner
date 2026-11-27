package com.wjjm.vehicle.determiner.exceptions;

public class DetermineCreateException extends RuntimeException {
    public DetermineCreateException() {
        super("All Determines must be associated");
    }
}
