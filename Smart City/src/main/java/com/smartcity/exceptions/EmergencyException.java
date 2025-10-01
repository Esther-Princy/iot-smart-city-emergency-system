package com.smartcity.exceptions;

/**
 * Exception for emergency operation failures
 */
public class EmergencyException extends CityOperationException {
    public EmergencyException(String message) {
        super(message);
    }
    
    public EmergencyException(String message, Throwable cause) {
        super(message, cause);
    }
}