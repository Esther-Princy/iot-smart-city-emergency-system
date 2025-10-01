package com.smartcity.commandcenter.subsystems;

import com.smartcity.commandcenter.EmergencyType;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Subsystem for handling emergency communications
 */
public class CommunicationSystem {
    private boolean isActive;
    private final List<String> communicationLog;
    
    public CommunicationSystem() {
        this.communicationLog = new ArrayList<>();
        this.isActive = true;
    }
    
    public void activateEmergencyBroadcast(EmergencyType emergencyType, String location) {
        Objects.requireNonNull(emergencyType, "Emergency type cannot be null");
        Objects.requireNonNull(location, "Location cannot be null");
        
        String message = String.format("EMERGENCY BROADCAST: %s at %s - All units respond", 
                                      emergencyType, location);
        broadcastMessage(message);
        logCommunication("Emergency broadcast activated: " + emergencyType + " at " + location);
    }
    
    public void notifyEmergencyServices(EmergencyType emergencyType, String location) {
        String service = getEmergencyService(emergencyType);
        String message = String.format("Dispatching %s to %s for %s emergency", 
                                      service, location, emergencyType);
        broadcastMessage(message);
        logCommunication("Notified " + service + " for " + emergencyType + " at " + location);
    }
    
    public void establishCommandChannel(String channelName) {
        broadcastMessage("Command channel established: " + channelName);
        logCommunication("Command channel created: " + channelName);
    }
    
    private String getEmergencyService(EmergencyType emergencyType) {
        switch (emergencyType) {
            case FIRE: return "Fire Department";
            case MEDICAL: return "Medical Services";
            case SECURITY: return "Police Department";
            case ENVIRONMENTAL: return "Environmental Agency";
            case EARTHQUAKE: return "Search and Rescue";
            case FLOOD: return "Coast Guard";
            case POWER_OUTAGE: return "Power Company";
            default: return "Emergency Services";
        }
    }
    
    private void broadcastMessage(String message) {
        System.out.println("[COMMS] " + message);
    }
    
    private void logCommunication(String entry) {
        communicationLog.add(System.currentTimeMillis() + ": " + entry);
    }
    
    public List<String> getCommunicationLog() {
        return new ArrayList<>(communicationLog);
    }
    
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
}