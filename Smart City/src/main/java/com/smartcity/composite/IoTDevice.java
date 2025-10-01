package com.smartcity.composite;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Leaf class representing individual IoT devices.
 */
public class IoTDevice implements CityComponent {
    private final String id;
    private final String name;
    private final DeviceType deviceType;
    private final String locationDescription;
    private ComponentStatus status;
    private LocalDateTime lastMaintenance;
    private final Map<String, Object> sensorData;
    
    public IoTDevice(String id, String name, DeviceType deviceType, String locationDescription) {
        this.id = Objects.requireNonNull(id, "Device ID cannot be null");
        this.name = Objects.requireNonNull(name, "Device name cannot be null");
        this.deviceType = Objects.requireNonNull(deviceType, "Device type cannot be null");
        this.locationDescription = Objects.requireNonNull(locationDescription, "Location description cannot be null");
        this.status = ComponentStatus.ONLINE;
        this.sensorData = new HashMap<>();
        validateState();
    }
    
    private void validateState() {
        if (id.trim().isEmpty()) throw new IllegalStateException("Device ID cannot be empty");
        if (name.trim().isEmpty()) throw new IllegalStateException("Device name cannot be empty");
    }
    
    @Override
    public String getId() { return id; }
    @Override
    public String getName() { return name; }
    @Override
    public ComponentType getComponentType() { return ComponentType.DEVICE; }
    public DeviceType getDeviceType() { return deviceType; }
    public String getLocationDescription() { return locationDescription; }
    public LocalDateTime getLastMaintenance() { return lastMaintenance; }
    
    public void setLastMaintenance(LocalDateTime lastMaintenance) {
        this.lastMaintenance = Objects.requireNonNull(lastMaintenance);
    }
    
    public void updateSensorData(String sensorKey, Object value) {
        sensorData.put(sensorKey, value);
    }
    
    public Map<String, Object> getSensorData() {
        return new HashMap<>(sensorData);
    }
    
    @Override
    public void activateEmergency() {
        this.status = ComponentStatus.EMERGENCY_ACTIVE;
        performEmergencyProtocol();
    }
    
    @Override
    public void deactivateEmergency() {
        this.status = ComponentStatus.ONLINE;
        performNormalProtocol();
    }
    
    @Override
    public ComponentStatus getStatus() { return status; }
    
    private void performEmergencyProtocol() {
        System.out.println("Emergency protocol activated for device: " + name + " (" + deviceType + ")");
    }
    
    private void performNormalProtocol() {
        System.out.println("Normal protocol resumed for device: " + name + " (" + deviceType + ")");
    }
    
    @Override
    public String toString() {
        return String.format("IoTDevice{id='%s', name='%s', type=%s, status=%s}", id, name, deviceType, status);
    }
}