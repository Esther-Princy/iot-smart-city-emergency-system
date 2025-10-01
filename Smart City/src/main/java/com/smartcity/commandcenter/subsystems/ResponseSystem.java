package com.smartcity.commandcenter.subsystems;

import com.smartcity.commandcenter.EmergencyType;
import com.smartcity.composite.CityComponent;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Subsystem for coordinating emergency response actions
 */
public class ResponseSystem {
    private final List<String> responseUnits;
    private boolean isResponseCoordinated;
    
    public ResponseSystem() {
        this.responseUnits = new ArrayList<>();
        this.isResponseCoordinated = false;
        initializeResponseUnits();
    }
    
    private void initializeResponseUnits() {
        responseUnits.add("Medical Response Team");
        responseUnits.add("Fire Suppression Unit");
        responseUnits.add("Search and Rescue");
        responseUnits.add("Hazardous Materials Team");
        responseUnits.add("Technical Support Unit");
    }
    
    public void coordinateEmergencyResponse(EmergencyType emergencyType, CityComponent location) {
        Objects.requireNonNull(emergencyType, "Emergency type cannot be null");
        Objects.requireNonNull(location, "Location cannot be null");
        
        System.out.println("[RESPONSE] Coordinating emergency response for: " + emergencyType);
        System.out.println("[RESPONSE] Location: " + location.getName());
        
        activateResponseUnits(emergencyType);
        establishPerimeter(location);
        coordinateEvacuationIfNeeded(emergencyType, location);
        
        isResponseCoordinated = true;
    }
    
    private void activateResponseUnits(EmergencyType emergencyType) {
        List<String> unitsToActivate = getUnitsForEmergency(emergencyType);
        System.out.println("[RESPONSE] Activating units: " + String.join(", ", unitsToActivate));
        unitsToActivate.forEach(unit -> 
            System.out.println("[RESPONSE] - " + unit + " deployed"));
    }
    
    private List<String> getUnitsForEmergency(EmergencyType emergencyType) {
        List<String> units = new ArrayList<>();
        switch (emergencyType) {
            case FIRE:
                units.add("Fire Suppression Unit");
                units.add("Medical Response Team");
                break;
            case MEDICAL:
                units.add("Medical Response Team");
                break;
            case SECURITY:
                units.add("Search and Rescue");
                units.add("Technical Support Unit");
                break;
            case EARTHQUAKE:
            case FLOOD:
                units.add("Search and Rescue");
                units.add("Medical Response Team");
                units.add("Hazardous Materials Team");
                break;
            default:
                units.addAll(responseUnits);
        }
        return units;
    }
    
    private void establishPerimeter(CityComponent location) {
        System.out.println("[RESPONSE] Establishing security perimeter around: " + location.getName());
    }
    
    private void coordinateEvacuationIfNeeded(EmergencyType emergencyType, CityComponent location) {
        if (emergencyType == EmergencyType.FIRE || emergencyType == EmergencyType.EARTHQUAKE) {
            System.out.println("[RESPONSE] Initiating evacuation procedures for: " + location.getName());
        }
    }
    
    public void standDown() {
        System.out.println("[RESPONSE] Standing down all response units");
        isResponseCoordinated = false;
    }
    
    public boolean isResponseCoordinated() { return isResponseCoordinated; }
}