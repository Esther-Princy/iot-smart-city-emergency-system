package com.smartcity.commandcenter;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

import com.smartcity.commandcenter.subsystems.AlertSystem;
import com.smartcity.commandcenter.subsystems.CommunicationSystem;
import com.smartcity.commandcenter.subsystems.MonitoringSystem;
import com.smartcity.commandcenter.subsystems.ResponseSystem;
import com.smartcity.composite.CityComponent;
import com.smartcity.exceptions.EmergencyException;

/**
 * Facade class that provides a simplified interface to the complex emergency management system.
 * This is the main entry point for emergency operations.
 */
public class EmergencyCommandCenter {
    private final CommunicationSystem communicationSystem;
    private final MonitoringSystem monitoringSystem;
    private final ResponseSystem responseSystem;
    private final AlertSystem alertSystem;
    private final List<EmergencyResponse> activeResponses;
    private boolean isOperational;
    
    public EmergencyCommandCenter() {
        this.communicationSystem = new CommunicationSystem();
        this.monitoringSystem = new MonitoringSystem();
        this.responseSystem = new ResponseSystem();
        this.alertSystem = new AlertSystem();
        this.activeResponses = new ArrayList<>();
        this.isOperational = true;
        
        System.out.println("🚨 Emergency Command Center Initialized 🚨");
        System.out.println("All subsystems are online and ready");
    }
    
    /**
     * Main emergency handling method - demonstrates Facade pattern
     */
    public EmergencyResponse handleEmergency(EmergencyType emergencyType, CityComponent location, String severity) {
        validateOperation();
        Objects.requireNonNull(emergencyType, "Emergency type cannot be null");
        Objects.requireNonNull(location, "Location cannot be null");
        Objects.requireNonNull(severity, "Severity cannot be null");
        
        String responseId = generateResponseId();
        EmergencyResponse response = new EmergencyResponse(responseId, emergencyType, location, severity);
        activeResponses.add(response);
        
        System.out.println("\n=== INITIATING EMERGENCY RESPONSE ===");
        System.out.println("Emergency: " + emergencyType);
        System.out.println("Location: " + location.getName());
        System.out.println("Severity: " + severity);
        System.out.println("Response ID: " + responseId);
        System.out.println("====================================\n");
        
        // Coordinate all subsystems through simplified facade interface
        alertSystem.triggerEmergencyAlert(emergencyType, location.getName(), severity);
        communicationSystem.activateEmergencyBroadcast(emergencyType, location.getName());
        communicationSystem.notifyEmergencyServices(emergencyType, location.getName());
        responseSystem.coordinateEmergencyResponse(emergencyType, location);
        
        // Activate emergency protocols on affected infrastructure
        location.activateEmergency();
        monitoringSystem.startMonitoring(location);
        
        System.out.println("✅ Emergency response initiated successfully");
        return response;
    }
    
    public void resolveEmergency(EmergencyResponse response) {
        validateOperation();
        Objects.requireNonNull(response, "Emergency response cannot be null");
        
        response.completeResponse();
        activeResponses.remove(response);
        
        System.out.println("\n=== RESOLVING EMERGENCY ===");
        System.out.println("Response ID: " + response.getResponseId());
        
        response.getLocation().deactivateEmergency();
        responseSystem.standDown();
        alertSystem.cancelAllAlerts();
        
        System.out.println("✅ Emergency resolved successfully");
        System.out.println("Duration: " + response.getDurationMinutes() + " minutes");
        System.out.println("================================\n");
    }
    
    public void triggerEvacuation(CityComponent location, String reason) {
        validateOperation();
        Objects.requireNonNull(location, "Location cannot be null");
        Objects.requireNonNull(reason, "Reason cannot be null");
        
        alertSystem.triggerEvacuationAlert(location.getName(), reason);
        communicationSystem.establishCommandChannel("Evacuation-Channel-" + location.getId());
        
        System.out.println("🚨 Evacuation procedures activated for: " + location.getName());
    }
    
    public void generateStatusReport() {
        validateOperation();
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("EMERGENCY COMMAND CENTER STATUS REPORT");
        System.out.println("=".repeat(50));
        
        monitoringSystem.generateStatusReport();
        
        System.out.println("ACTIVE EMERGENCY RESPONSES: " + activeResponses.size());
        activeResponses.forEach(response -> 
            System.out.println(" - " + response));
        
        System.out.println("ALERT SYSTEM: " + (alertSystem.isAlertSystemActive() ? "ACTIVE" : "INACTIVE"));
        System.out.println("COMMUNICATION SYSTEM: " + (communicationSystem.isActive() ? "ACTIVE" : "INACTIVE"));
        System.out.println("MONITORING SYSTEM: " + (monitoringSystem.isMonitoringActive() ? "ACTIVE" : "INACTIVE"));
        System.out.println("RESPONSE COORDINATION: " + (responseSystem.isResponseCoordinated() ? "ACTIVE" : "STANDING BY"));
        System.out.println("=".repeat(50) + "\n");
    }
    
    private String generateResponseId() {
        return "RESP-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
    
    private void validateOperation() {
        if (!isOperational) {
            throw new EmergencyException("Command center is not operational");
        }
    }
    
    public void shutdown() {
        System.out.println("Shutting down Emergency Command Center...");
        isOperational = false;
        alertSystem.cancelAllAlerts();
        responseSystem.standDown();
        System.out.println("✅ Command center shutdown complete");
    }
    
    public void restart() {
        System.out.println("Restarting Emergency Command Center...");
        isOperational = true;
        System.out.println("✅ Command center restart complete");
    }
    
    // Getters for subsystems (for testing and advanced operations)
    public CommunicationSystem getCommunicationSystem() { return communicationSystem; }
    public MonitoringSystem getMonitoringSystem() { return monitoringSystem; }
    public ResponseSystem getResponseSystem() { return responseSystem; }
    public AlertSystem getAlertSystem() { return alertSystem; }
    public List<EmergencyResponse> getActiveResponses() { return new ArrayList<>(activeResponses); }
    public boolean isOperational() { return isOperational; }
}