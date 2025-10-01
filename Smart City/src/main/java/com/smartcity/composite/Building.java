package com.smartcity.composite;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a building within a district.
 */
public class Building extends AbstractCityComponent {
    private final BuildingType buildingType;
    private final int floorCount;
    private final String address;
    private final int capacity;
    
    public Building(String id, String name, BuildingType buildingType, 
                   int floorCount, String address, int capacity) {
        super(id, name, ComponentType.BUILDING);
        this.buildingType = Objects.requireNonNull(buildingType, "Building type cannot be null");
        this.floorCount = validateFloorCount(floorCount);
        this.address = Objects.requireNonNull(address, "Address cannot be null");
        this.capacity = validateCapacity(capacity);
        validateState();
    }
    
    private int validateFloorCount(int floors) {
        if (floors <= 0) throw new IllegalArgumentException("Floor count must be positive: " + floors);
        return floors;
    }
    
    private int validateCapacity(int capacity) {
        if (capacity < 0) throw new IllegalArgumentException("Capacity cannot be negative: " + capacity);
        return capacity;
    }
    
    public List<IoTDevice> getDevices() {
        List<IoTDevice> devices = new ArrayList<>();
        for (CityComponent child : getChildren()) {
            if (child instanceof IoTDevice) {
                devices.add((IoTDevice) child);
            }
        }
        return devices;
    }
    
    public List<IoTDevice> getDevicesByType(DeviceType deviceType) {
        return getDevices().stream()
                .filter(device -> device.getDeviceType() == deviceType)
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }
    
    public BuildingType getBuildingType() { return buildingType; }
    public int getFloorCount() { return floorCount; }
    public String getAddress() { return address; }
    public int getCapacity() { return capacity; }
}