package com.smartcity.exceptions;

/**
 * Exception for IoT device operation failures
 */
public class DeviceException extends CityOperationException {
    public DeviceException(String message) {
        super("[Device Error] " + message);
    }

    public DeviceException(String message, Throwable cause) {
        super("[Device Error] " + message, cause);
    }
}
