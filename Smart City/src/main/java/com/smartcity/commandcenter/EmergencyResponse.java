package com.smartcity.commandcenter;

import com.smartcity.composite.CityComponent;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Data class representing an emergency response operation
 */
public class EmergencyResponse {
    private final String responseId;
    private final EmergencyType emergencyType;
    private final CityComponent location;
    private final LocalDateTime startTime;
    private LocalDateTime endTime;
    private String status;
    private final String severity;
    
    public EmergencyResponse(String responseId, EmergencyType emergencyType, 
                           CityComponent location, String severity) {
        this.responseId = Objects.requireNonNull(responseId, "Response ID cannot be null");
        this.emergencyType = Objects.requireNonNull(emergencyType, "Emergency type cannot be null");
        this.location = Objects.requireNonNull(location, "Location cannot be null");
        this.severity = Objects.requireNonNull(severity, "Severity cannot be null");
        this.startTime = LocalDateTime.now();
        this.status = "ACTIVE";
    }
    
    public void completeResponse() {
        this.endTime = LocalDateTime.now();
        this.status = "COMPLETED";
    }
    
    public void cancelResponse() {
        this.endTime = LocalDateTime.now();
        this.status = "CANCELLED";
    }
    
    // Getters
    public String getResponseId() { return responseId; }
    public EmergencyType getEmergencyType() { return emergencyType; }
    public CityComponent getLocation() { return location; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public String getStatus() { return status; }
    public String getSeverity() { return severity; }
    
    public long getDurationMinutes() {
        if (endTime == null) return 0;
        return java.time.Duration.between(startTime, endTime).toMinutes();
    }
    
    @Override
    public String toString() {
        return String.format("EmergencyResponse{id='%s', type=%s, location='%s', status='%s'}",
                           responseId, emergencyType, location.getName(), status);
    }
}