package com.smartcity.commandcenter.subsystems;

import com.smartcity.commandcenter.EmergencyType;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Subsystem for managing emergency alerts and notifications
 */
public class AlertSystem {
    private final List<String> activeAlerts;
    private boolean isAlertSystemActive;
    
    public AlertSystem() {
        this.activeAlerts = new ArrayList<>();
        this.isAlertSystemActive = true;
    }
    
    public void triggerEmergencyAlert(EmergencyType emergencyType, String location, String severity) {
        Objects.requireNonNull(emergencyType, "Emergency type cannot be null");
        Objects.requireNonNull(location, "Location cannot be null");
        
        String alertId = generateAlertId(emergencyType, location);
        String alertMessage = String.format("%s ALERT: %s emergency at %s. Severity: %s",
                                           emergencyType, emergencyType, location, severity);
        
        activeAlerts.add(alertId + ": " + alertMessage);
        broadcastAlert(alertMessage);
        logAlert(alertId, alertMessage);
    }
    
    public void triggerEvacuationAlert(String location, String reason) {
        String alertMessage = String.format("EVACUATION ALERT: Immediate evacuation required at %s. Reason: %s",
                                           location, reason);
        broadcastAlert(alertMessage);
        System.out.println("[ALERT] Evacuation procedures activated for: " + location);
    }
    
    public void cancelAlert(String alertId) {
        activeAlerts.removeIf(alert -> alert.startsWith(alertId));
        System.out.println("[ALERT] Cancelled alert: " + alertId);
    }
    
    public void cancelAllAlerts() {
        System.out.println("[ALERT] Cancelling all active alerts");
        activeAlerts.clear();
    }
    
    private String generateAlertId(EmergencyType emergencyType, String location) {
        return emergencyType.name().substring(0, 3) + 
               System.currentTimeMillis() % 10000 + 
               location.replaceAll("\\s+", "").substring(0, Math.min(3, location.length()));
    }
    
    private void broadcastAlert(String message) {
        System.out.println("[ALERT] " + message);
    }
    
    private void logAlert(String alertId, String message) {
        System.out.println("[ALERT-LOG] " + alertId + " - " + message);
    }
    
    public List<String> getActiveAlerts() {
        return new ArrayList<>(activeAlerts);
    }
    
    public boolean isAlertSystemActive() { return isAlertSystemActive; }
    public void setAlertSystemActive(boolean alertSystemActive) { isAlertSystemActive = alertSystemActive; }
}