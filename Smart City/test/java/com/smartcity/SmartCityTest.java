package com.smartcity;

import com.smartcity.commandcenter.EmergencyCommandCenter;
import com.smartcity.commandcenter.EmergencyType;
import com.smartcity.composite.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive test class for Smart City IoT Command Center
 */
public class SmartCityTest {
    
    private City metroCity;
    private EmergencyCommandCenter commandCenter;
    
    @BeforeEach
    void setUp() {
        metroCity = new City("TEST-CITY", "Test City", "Mayor Test", 2020);
        commandCenter = new EmergencyCommandCenter();
        
        District district = new District("TEST-DIST", "Test District", "12345", 10.0, 10000);
        Building building = new Building("TEST-BLD", "Test Building", BuildingType.COMMERCIAL, 5, "Test Address", 500);
        
        building.addChild(new IoTDevice("TEST-DEV", "Test Device", DeviceType.FIRE_ALARM, "Test Location"));
        district.addChild(building);
        metroCity.addChild(district);
    }
    
    @Test
    void testCompositeStructure() {
        assertEquals(1, metroCity.getDistricts().size());
        assertEquals(1, metroCity.getDistricts().get(0).getBuildings().size());
        assertEquals(1, metroCity.getDistricts().get(0).getBuildings().get(0).getDevices().size());
    }
    
    @Test
    void testEmergencyActivationPropagation() {
        Building building = metroCity.getDistricts().get(0).getBuildings().get(0);
        IoTDevice device = building.getDevices().get(0);
        
        metroCity.activateEmergency();
        
        assertEquals(ComponentStatus.EMERGENCY_ACTIVE, metroCity.getStatus());
        assertEquals(ComponentStatus.EMERGENCY_ACTIVE, building.getStatus());
        assertEquals(ComponentStatus.EMERGENCY_ACTIVE, device.getStatus());
    }
    
    @Test
    void testFacadeEmergencyHandling() {
        Building building = metroCity.getDistricts().get(0).getBuildings().get(0);
        
        var response = commandCenter.handleEmergency(EmergencyType.FIRE, building, "MEDIUM");
        
        assertNotNull(response);
        assertEquals(EmergencyType.FIRE, response.getEmergencyType());
        assertEquals("ACTIVE", response.getStatus());
        assertEquals(1, commandCenter.getActiveResponses().size());
    }
    
    @Test
    void testInvalidInputValidation() {
        assertThrows(IllegalArgumentException.class, () -> {
            new City("", "Test", "Mayor", 2020);
        });
        
        assertThrows(NullPointerException.class, () -> {
            commandCenter.handleEmergency(null, metroCity, "HIGH");
        });
    }
}