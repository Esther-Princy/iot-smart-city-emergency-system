package com.smartcity.commandcenter.subsystems;

import com.smartcity.composite.CityComponent;
import com.smartcity.composite.ComponentStatus;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Subsystem for monitoring city components and sensors
 */
public class MonitoringSystem {
    private final Map<String, CityComponent> monitoredComponents;
    private boolean isMonitoringActive;
    
    public MonitoringSystem() {
        this.monitoredComponents = new HashMap<>();
        this.isMonitoringActive = true;
    }
    
    public void startMonitoring(CityComponent component) {
        Objects.requireNonNull(component, "Component cannot be null");
        monitoredComponents.put(component.getId(), component);
        System.out.println("[MONITOR] Started monitoring: " + component.getName());
    }
    
    public void stopMonitoring(String componentId) {
        CityComponent component = monitoredComponents.remove(componentId);
        if (component != null) {
            System.out.println("[MONITOR] Stopped monitoring: " + component.getName());
        }
    }
    
    public ComponentStatus getComponentStatus(String componentId) {
        CityComponent component = monitoredComponents.get(componentId);
        if (component == null) {
            throw new IllegalArgumentException("Component not being monitored: " + componentId);
        }
        return component.getStatus();
    }
    
    public void generateStatusReport() {
        System.out.println("\n=== CITY MONITORING STATUS REPORT ===");
        monitoredComponents.values().forEach(component -> {
            System.out.printf("- %s (%s): %s%n", 
                component.getName(), component.getComponentType(), component.getStatus());
        });
        System.out.println("Total components monitored: " + monitoredComponents.size());
        System.out.println("====================================\n");
    }
    
    public Map<String, ComponentStatus> getAllStatuses() {
        Map<String, ComponentStatus> statuses = new HashMap<>();
        monitoredComponents.forEach((id, component) -> {
            statuses.put(component.getName(), component.getStatus());
        });
        return statuses;
    }
    
    public boolean isMonitoringActive() { return isMonitoringActive; }
    public void setMonitoringActive(boolean monitoringActive) { isMonitoringActive = monitoringActive; }
}