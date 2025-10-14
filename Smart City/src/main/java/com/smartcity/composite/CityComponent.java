package com.smartcity.composite;

/**
 * Base component interface for the Composite pattern.
 * Defines common operations for both leaf (IoT devices) and composite elements.
 */
public interface CityComponent {
    String getId();
    String getName();
    void activateEmergency();
    void deactivateEmergency();
    ComponentStatus getStatus();
    ComponentType getComponentType();
    default boolean isOperational() {
        return getStatus() == ComponentStatus.ONLINE;
    }
}