package com.smartcity.exceptions;

/**
 * Exception for emergency operation failures
 */
public class EmergencyException extends CityOperationException {
    public EmergencyException(String message) {
        super("[Emergency Error] " + message);
    }

    public EmergencyException(String message, Throwable cause) {
        super("[Emergency Error] " + message, cause);
    }
}
