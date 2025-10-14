package com.smartcity;

import com.smartcity.commandcenter.EmergencyCommandCenter;
import com.smartcity.commandcenter.EmergencyType;
import com.smartcity.composite.*;
import com.smartcity.utils.LoggerUtil;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


/**
 * Interactive command center that accepts user input and demonstrates real-time operations
 */
public class InteractiveCommandCenter {
    private final Scanner scanner;
    private final EmergencyCommandCenter commandCenter;
    private final City metroCity;
    private boolean isRunning;
    
    public InteractiveCommandCenter() {
        this.scanner = new Scanner(System.in);
        this.commandCenter = new EmergencyCommandCenter();
        this.metroCity = createInteractiveCity();
        this.isRunning = true;
        LoggerUtil.info("Smart City Command Center initialized successfully.");
        
    }
    
    public void start() {
        displayWelcome();
        
        while (isRunning) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");
            LoggerUtil.info("User selected menu option: " + choice);
            handleMainMenuChoice(choice);
        }
        
        scanner.close();
        System.out.println("Thank you for using Smart City Command Center!");
    }
    
    private void displayWelcome() {
        System.out.println("\n" + "═".repeat(70));
        System.out.println(" WELCOME TO SMART CITY IoT COMMAND CENTER 🏙️");
        System.out.println("═".repeat(70));
        System.out.println("City: " + metroCity.getName());
        System.out.println("Mayor: " + metroCity.getMayor());
        System.out.println("Districts: " + metroCity.getDistricts().size());
        System.out.println("Total IoT Devices: " + countIoTDevices(metroCity));
        System.out.println("═".repeat(70));
    }
    
    private void displayMainMenu() {
        System.out.println("\n📊 MAIN COMMAND CENTER MENU:");
        System.out.println("1. 🏙️  View City Infrastructure");
        System.out.println("2. 🚨 Handle Emergency Situation");
        System.out.println("3. 📡 Monitor City Status");
        System.out.println("4. ⚡ Perform City Operations");
        System.out.println("5. 🌟 Demo Composite Pattern");
        System.out.println("6. 🎯 Demo Facade Pattern");
        System.out.println("7. 🔄 Simulate Random Emergency");
        System.out.println("8. 📊 Generate Detailed Report");
        System.out.println("0. ❌ Exit Command Center");
        System.out.println("─".repeat(50));
    }
    
    private void handleMainMenuChoice(int choice) {
        switch (choice) {
            case 1 -> viewCityInfrastructure();
            case 2 -> handleEmergencySituation();
            case 3 -> monitorCityStatus();
            case 4 -> performCityOperations();
            case 5 -> demoCompositePattern();
            case 6 -> demoFacadePattern();
            case 7 -> simulateRandomEmergency();
            case 8 -> generateDetailedReport();
            case 0 -> isRunning = false;
            default -> System.out.println("❌ Invalid choice! Please try again.");
        }
    }
    
    private void viewCityInfrastructure() {
        System.out.println("\n🏙️ CITY INFRASTRUCTURE OVERVIEW");
        System.out.println("═".repeat(60));
        
        for (District district : metroCity.getDistricts()) {
            System.out.println("\n📍 DISTRICT: " + district.getName());
            System.out.println("   📊 Area: " + district.getAreaSqKm() + " km²");
            System.out.println("   👥 Population: " + district.getPopulation());
            System.out.println("   📈 Density: " + String.format("%.2f", district.getPopulationDensity()) + " people/km²");
            
            for (Building building : district.getBuildings()) {
                System.out.println("\n   🏢 BUILDING: " + building.getName());
                System.out.println("      🏷️ Type: " + building.getBuildingType());
                System.out.println("      📍 Address: " + building.getAddress());
                System.out.println("      🏗️ Floors: " + building.getFloorCount());
                System.out.println("      👥 Capacity: " + building.getCapacity());
                System.out.println("      📱 IoT Devices: " + building.getDevices().size());
                
                for (IoTDevice device : building.getDevices()) {
                    System.out.println("        🔧 " + device.getName() + " (" + device.getDeviceType() + ") - " + device.getStatus());
                }
            }
        }
        
        waitForEnter();
    }
    
    private void handleEmergencySituation() {
        System.out.println("\n🚨 EMERGENCY MANAGEMENT SYSTEM");
        System.out.println("═".repeat(50));
        
        // Let user choose emergency type
        System.out.println("Select Emergency Type:");
        EmergencyType[] types = EmergencyType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.println((i + 1) + ". " + getEmergencyEmoji(types[i]) + " " + types[i]);
        }
        
        int emergencyChoice = getIntInput("Choose emergency type (1-" + types.length + "): ") - 1;
        if (emergencyChoice < 0 || emergencyChoice >= types.length) {
            System.out.println("❌ Invalid emergency type!");
            return;
        }
        EmergencyType emergencyType = types[emergencyChoice];
        
        // Let user choose location
        System.out.println("\nSelect Emergency Location:");
        List<Building> allBuildings = getAllBuildings();
        for (int i = 0; i < allBuildings.size(); i++) {
            Building building = allBuildings.get(i);
            System.out.println((i + 1) + ". " + building.getName() + " (" + building.getBuildingType() + ")");
        }
        
        int locationChoice = getIntInput("Choose location (1-" + allBuildings.size() + "): ") - 1;
        if (locationChoice < 0 || locationChoice >= allBuildings.size()) {
            System.out.println("❌ Invalid location!");
            return;
        }
        Building location = allBuildings.get(locationChoice);
        
        // Get severity
        System.out.println("\nSelect Severity Level:");
        System.out.println("1. 🟢 LOW - Minor incident, limited impact");
        System.out.println("2. 🟡 MEDIUM - Significant incident, localized impact");
        System.out.println("3. 🔴 HIGH - Major emergency, widespread impact");
        System.out.println("4. 💀 CRITICAL - Catastrophic event, city-wide impact");
        
        int severityChoice = getIntInput("Choose severity (1-4): ");
        String severity = switch (severityChoice) {
            case 1 -> "LOW";
            case 2 -> "MEDIUM";
            case 3 -> "HIGH";
            case 4 -> "CRITICAL";
            default -> "MEDIUM";
        };
        
        // Handle emergency
        System.out.println("\n🚨 INITIATING EMERGENCY RESPONSE...");
        simulateEmergencyResponse(emergencyType, location, severity);
        
        waitForEnter();
    }
    
   /*  private void simulateEmergencyResponse(EmergencyType emergencyType, Building location, String severity) {
        try {
            var response = commandCenter.handleEmergency(emergencyType, location, severity);
            
            // Simulate real-time updates
            System.out.println("\n📡 EMERGENCY RESPONSE IN PROGRESS...");
            simulateProgress("Activating emergency protocols", 1000);
            simulateProgress("Dispatching response teams", 800);
            simulateProgress("Establishing perimeter security", 600);
            simulateProgress("Coordinating with emergency services", 800);
            
            // Ask user if they want to resolve the emergency
            System.out.print("\n⚠️ Emergency response is active. Resolve emergency? (Y/N): ");
            if (scanner.nextLine().equalsIgnoreCase("Y")) {
                commandCenter.resolveEmergency(response);
                System.out.println("✅ Emergency successfully resolved!");
            } else {
                System.out.println("⚠️ Emergency response remains active.");
            }
            
        } catch (Exception e) {
            System.out.println("❌ Error handling emergency: " + e.getMessage());
        }
    } */

    private void simulateEmergencyResponse(EmergencyType emergencyType, Building location, String severity) {
    try {
        LoggerUtil.info("Emergency triggered: " + emergencyType + " at " + location.getName() + " [Severity: " + severity + "]");
        var response = commandCenter.handleEmergency(emergencyType, location, severity);

        simulateProgress("Activating emergency protocols", 1000);
        simulateProgress("Dispatching response teams", 800);
        simulateProgress("Establishing perimeter security", 600);
        simulateProgress("Coordinating with emergency services", 800);

        System.out.print("\n⚠️ Emergency response is active. Resolve emergency? (Y/N): ");
        if (scanner.nextLine().equalsIgnoreCase("Y")) {
            commandCenter.resolveEmergency(response);
            System.out.println("✅ Emergency successfully resolved!");
            LoggerUtil.info("Emergency resolved successfully: " + emergencyType + " at " + location.getName());
        } else {
            LoggerUtil.warn("Emergency remains active: " + emergencyType + " at " + location.getName());
            System.out.println("⚠️ Emergency response remains active.");
        }

    } catch (Exception e) {
        LoggerUtil.error("Error handling emergency: " + emergencyType, e);
        System.out.println("❌ Error handling emergency: " + e.getMessage());
    }
}

    
    private void monitorCityStatus() {
        System.out.println("\n📡 REAL-TIME CITY MONITORING");
        System.out.println("═".repeat(50));
        
        commandCenter.generateStatusReport();
        
        // Show device status breakdown
        System.out.println("📊 DEVICE STATUS BREAKDOWN:");
        for (District district : metroCity.getDistricts()) {
            for (Building building : district.getBuildings()) {
                System.out.println("\n🏢 " + building.getName() + ":");
                for (IoTDevice device : building.getDevices()) {
                    String statusEmoji = switch (device.getStatus()) {
                        case ONLINE -> "🟢";
                        case EMERGENCY_ACTIVE -> "🔴";
                        case OFFLINE -> "⚫";
                        case MAINTENANCE -> "🟡";
                        case ERROR -> "❌";
                        default -> "⚪";
                    };
                    System.out.println("   " + statusEmoji + " " + device.getName() + " - " + device.getStatus());
                }
            }
        }
        
        waitForEnter();
    }
    
    private void performCityOperations() {
        System.out.println("\n⚡ CITY OPERATIONS MENU");
        System.out.println("═".repeat(40));
        System.out.println("1. 🔄 Activate All City Systems");
        System.out.println("2. 🔒 Deactivate All City Systems");
        System.out.println("3. 🚨 Test Emergency Systems");
        System.out.println("4. 📊 District-specific Operations");
        
        int choice = getIntInput("Choose operation: ");
        
        switch (choice) {
            case 1 -> {
                metroCity.activateEmergency();
                System.out.println("✅ All city systems activated!");
            }
            case 2 -> {
                metroCity.deactivateEmergency();
                System.out.println("✅ All city systems deactivated!");
            }
            case 3 -> testEmergencySystems();
            case 4 -> districtOperations();
            default -> System.out.println("❌ Invalid operation!");
        }
        
        waitForEnter();
    }
    
    private void testEmergencySystems() {
        System.out.println("\n🧪 TESTING EMERGENCY SYSTEMS...");
        
        for (District district : metroCity.getDistricts()) {
            System.out.println("\nTesting district: " + district.getName());
            district.activateEmergency();
            simulateProgress("Testing " + district.getName() + " systems", 500);
            district.deactivateEmergency();
        }
        
        System.out.println("✅ All emergency systems tested successfully!");
    }
    
    private void districtOperations() {
        System.out.println("\n📍 DISTRICT OPERATIONS");
        List<District> districts = metroCity.getDistricts();
        
        for (int i = 0; i < districts.size(); i++) {
            System.out.println((i + 1) + ". " + districts.get(i).getName());
        }
        
        int choice = getIntInput("Select district: ") - 1;
        if (choice >= 0 && choice < districts.size()) {
            District district = districts.get(choice);
            
            System.out.println("1. Activate district emergency");
            System.out.println("2. Deactivate district emergency");
            System.out.println("3. View district details");
            
            int opChoice = getIntInput("Choose operation: ");
            switch (opChoice) {
                case 1 -> {
                    district.activateEmergency();
                    System.out.println("✅ " + district.getName() + " emergency activated!");
                }
                case 2 -> {
                    district.deactivateEmergency();
                    System.out.println("✅ " + district.getName() + " emergency deactivated!");
                }
                case 3 -> {
                    System.out.println("📊 " + district.getName() + " Details:");
                    System.out.println("Area: " + district.getAreaSqKm() + " km²");
                    System.out.println("Population: " + district.getPopulation());
                    System.out.println("Density: " + String.format("%.2f", district.getPopulationDensity()));
                }
            }
        }
    }
    
    private void demoCompositePattern() {
        System.out.println("\n🌟 COMPOSITE PATTERN DEMONSTRATION");
        System.out.println("═".repeat(50));
        System.out.println("This demonstrates how individual devices and groups can be treated uniformly!");
        
        System.out.println("\n🎯 Example: Activating emergency on different hierarchy levels:");
        System.out.println("1. Activate on single device");
        System.out.println("2. Activate on entire building");
        System.out.println("3. Activate on complete district");
        System.out.println("4. Activate on whole city");
        
        int choice = getIntInput("Choose level to demonstrate: ");
        
        List<Building> buildings = getAllBuildings();
        if (buildings.isEmpty()) return;
        
        Building sampleBuilding = buildings.get(0);
        List<IoTDevice> devices = sampleBuilding.getDevices();
        
        if (!devices.isEmpty()) {
            switch (choice) {
                case 1 -> {
                    IoTDevice device = devices.get(0);
                    System.out.println("🔧 Activating single device: " + device.getName());
                    device.activateEmergency();
                    System.out.println("✅ Device status: " + device.getStatus());
                    device.deactivateEmergency();
                }
                case 2 -> {
                    System.out.println("🏢 Activating entire building: " + sampleBuilding.getName());
                    sampleBuilding.activateEmergency();
                    System.out.println("✅ Building status: " + sampleBuilding.getStatus());
                    System.out.println("✅ All " + devices.size() + " devices activated uniformly!");
                    sampleBuilding.deactivateEmergency();
                }
                case 3 -> {
                    District district = metroCity.getDistricts().get(0);
                    System.out.println("📍 Activating entire district: " + district.getName());
                    district.activateEmergency();
                    System.out.println("✅ District status: " + district.getStatus());
                    district.deactivateEmergency();
                }
                case 4 -> {
                    System.out.println("🏙️ Activating entire city!");
                    metroCity.activateEmergency();
                    System.out.println("✅ City status: " + metroCity.getStatus());
                    metroCity.deactivateEmergency();
                }
                default -> System.out.println("❌ Invalid choice!");
            }
        }
        
        System.out.println("\n💡 Pattern Insight: Same interface works for individual devices AND groups!");
        waitForEnter();
    }
    
    private void demoFacadePattern() {
        System.out.println("\n🎯 FACADE PATTERN DEMONSTRATION");
        System.out.println("═".repeat(50));
        System.out.println("This shows how complex emergency operations are simplified through a single interface!");
        
        System.out.println("\n🚨 Without Facade Pattern (Complex):");
        System.out.println("1. Call CommunicationSystem.activateEmergencyBroadcast()");
        System.out.println("2. Call AlertSystem.triggerEmergencyAlert()");
        System.out.println("3. Call ResponseSystem.coordinateEmergencyResponse()");
        System.out.println("4. Call MonitoringSystem.startMonitoring()");
        System.out.println("5. Manually activate each device...");
        
        System.out.println("\n✅ With Facade Pattern (Simple):");
        System.out.println("1. Call commandCenter.handleEmergency()");
        System.out.println("2. That's it! Facade handles everything behind the scenes");
        
        System.out.println("\n🎯 Let's demonstrate the simplicity:");
        List<Building> buildings = getAllBuildings();
        if (buildings.isEmpty()) {
            System.out.println("❌ No buildings available for demonstration!");
            return;
        }
        
        Building sampleBuilding = buildings.get(0);
        System.out.println("🚀 Executing: commandCenter.handleEmergency(FIRE, " + sampleBuilding.getName() + ", HIGH)");
        
        try {
            var response = commandCenter.handleEmergency(EmergencyType.FIRE, sampleBuilding, "HIGH");
            System.out.println("✅ Emergency handled with ONE simple call!");
            System.out.println("📊 Response ID: " + response.getResponseId());
            
            // Show what happened behind the scenes
            System.out.println("\n🔍 Behind the scenes, the facade coordinated:");
            System.out.println("   • Communication System: Emergency broadcasts");
            System.out.println("   • Alert System: Multi-level alerts");
            System.out.println("   • Response System: Team coordination");
            System.out.println("   • Monitoring System: Real-time tracking");
            
            // Resolve the emergency
            commandCenter.resolveEmergency(response);
            
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
        
        waitForEnter();
    }
    
    private void simulateRandomEmergency() {
        System.out.println("\n🎲 SIMULATING RANDOM EMERGENCY...");
        
        Random random = new Random();
        EmergencyType[] emergencies = EmergencyType.values();
        List<Building> buildings = getAllBuildings();
        
        if (buildings.isEmpty()) {
            System.out.println("❌ No buildings available for simulation!");
            return;
        }
        
        EmergencyType randomEmergency = emergencies[random.nextInt(emergencies.length)];
        Building randomBuilding = buildings.get(random.nextInt(buildings.size()));
        String[] severities = {"LOW", "MEDIUM", "HIGH", "CRITICAL"};
        String randomSeverity = severities[random.nextInt(severities.length)];
        
        System.out.println("🚨 RANDOM EMERGENCY DETECTED!");
        System.out.println("Type: " + getEmergencyEmoji(randomEmergency) + " " + randomEmergency);
        System.out.println("Location: " + randomBuilding.getName());
        System.out.println("Severity: " + randomSeverity);
        
        System.out.print("\nPress Enter to handle this emergency...");
        scanner.nextLine();
        
        simulateEmergencyResponse(randomEmergency, randomBuilding, randomSeverity);
    }
    
    private void generateDetailedReport() {
        System.out.println("\n📊 DETAILED CITY ANALYSIS REPORT");
        System.out.println("═".repeat(60));
        
        System.out.println("🏙️ CITY OVERVIEW:");
        System.out.println("• Name: " + metroCity.getName());
        System.out.println("• Established: " + metroCity.getEstablishedYear());
        System.out.println("• Mayor: " + metroCity.getMayor());
        System.out.println("• Districts: " + metroCity.getDistricts().size());
        
        int totalBuildings = 0;
        int totalDevices = 0;
        
        for (District district : metroCity.getDistricts()) {
            totalBuildings += district.getBuildings().size();
            for (Building building : district.getBuildings()) {
                totalDevices += building.getDevices().size();
            }
        }
        
        System.out.println("• Buildings: " + totalBuildings);
        System.out.println("• IoT Devices: " + totalDevices);
        System.out.println("• Device Density: " + String.format("%.2f", (double) totalDevices / totalBuildings) + " devices/building");
        
        System.out.println("\n📈 PERFORMANCE METRICS:");
        System.out.println("• Command Center Status: " + (commandCenter.isOperational() ? "OPERATIONAL" : "OFFLINE"));
        System.out.println("• Active Emergencies: " + commandCenter.getActiveResponses().size());
        System.out.println("• System Uptime: 99.9% (Simulated)");
        
        System.out.println("\n🎯 DESIGN PATTERN ANALYSIS:");
        System.out.println("✅ COMPOSITE: Hierarchical city structure working perfectly");
        System.out.println("✅ FACADE: Simplified emergency management demonstrated");
        System.out.println("✅ Clean Architecture: Separation of concerns maintained");
        System.out.println("✅ Extensibility: Easy to add new emergency types/devices");
        
        waitForEnter();
    }
    
    // Utility methods
    private City createInteractiveCity() {
        City city = new City("METRO-001", "Future City", "Mayor Smith", 2023);
        
        // Create more detailed infrastructure
        District downtown = new District("DIST-001", "Downtown Core", "10001", 2.5, 25000);
        District midtown = new District("DIST-002", "Midtown District", "10002", 4.0, 40000);
        District uptown = new District("DIST-003", "Uptown Heights", "10003", 6.0, 35000);
        
        // Create buildings with various types
        Building cityHall = createBuilding("BLD-001", "City Hall", BuildingType.GOVERNMENT, 12, "1 Civic Plaza", 1500);
        Building generalHospital = createBuilding("BLD-002", "General Hospital", BuildingType.HOSPITAL, 20, "500 Health Ave", 2000);
        Building centralSchool = createBuilding("BLD-003", "Central High School", BuildingType.SCHOOL, 4, "200 Education Lane", 1200);
        Building techTower = createBuilding("BLD-004", "Tech Tower", BuildingType.COMMERCIAL, 30, "100 Innovation Drive", 3000);
        Building metroMall = createBuilding("BLD-005", "Metro Shopping Mall", BuildingType.COMMERCIAL, 5, "300 Retail Road", 5000);
        
        // Build hierarchy
        downtown.addChild(cityHall);
        downtown.addChild(techTower);
        midtown.addChild(generalHospital);
        midtown.addChild(metroMall);
        uptown.addChild(centralSchool);
        
        city.addChild(downtown);
        city.addChild(midtown);
        city.addChild(uptown);
        
        return city;
    }
    
    private Building createBuilding(String id, String name, BuildingType type, int floors, String address, int capacity) {
        Building building = new Building(id, name, type, floors, address, capacity);
        
        // Add realistic IoT devices based on building type
        switch (type) {
            case HOSPITAL:
                building.addChild(new IoTDevice("DEV-" + id + "-1", "Emergency Power Generator", DeviceType.POWER_MONITOR, "Basement"));
                building.addChild(new IoTDevice("DEV-" + id + "-2", "Medical Gas Monitor", DeviceType.AIR_QUALITY_SENSOR, "ICU Floor"));
                building.addChild(new IoTDevice("DEV-" + id + "-3", "Emergency Lighting System", DeviceType.EMERGENCY_LIGHT, "All Floors"));
                building.addChild(new IoTDevice("DEV-" + id + "-4", "Entrance Security", DeviceType.ACCESS_CONTROL, "Main Entrance"));
                break;
            case GOVERNMENT:
                building.addChild(new IoTDevice("DEV-" + id + "-1", "Main Security Camera", DeviceType.SECURITY_CAMERA, "Lobby"));
                building.addChild(new IoTDevice("DEV-" + id + "-2", "Fire Alarm System", DeviceType.FIRE_ALARM, "All Floors"));
                building.addChild(new IoTDevice("DEV-" + id + "-3", "Access Control System", DeviceType.ACCESS_CONTROL, "All Entrances"));
                break;
            case SCHOOL:
                building.addChild(new IoTDevice("DEV-" + id + "-1", "Classroom Smoke Detector", DeviceType.SMOKE_DETECTOR, "Classrooms"));
                building.addChild(new IoTDevice("DEV-" + id + "-2", "Playground Camera", DeviceType.SECURITY_CAMERA, "Playground"));
                building.addChild(new IoTDevice("DEV-" + id + "-3", "Science Lab Sensor", DeviceType.TEMPERATURE_SENSOR, "Science Wing"));
                break;
            default:
                building.addChild(new IoTDevice("DEV-" + id + "-1", "Main Fire Alarm", DeviceType.FIRE_ALARM, "All Floors"));
                building.addChild(new IoTDevice("DEV-" + id + "-2", "Security Camera", DeviceType.SECURITY_CAMERA, "Entrance"));
                building.addChild(new IoTDevice("DEV-" + id + "-3", "Temperature Monitor", DeviceType.TEMPERATURE_SENSOR, "Server Room"));
        }
        
        return building;
    }
    
    private List<Building> getAllBuildings() {
        List<Building> allBuildings = new ArrayList<>();
        for (District district : metroCity.getDistricts()) {
            allBuildings.addAll(district.getBuildings());
        }
        return allBuildings;
    }
    
    private int countIoTDevices(CityComponent component) {
        int count = 0;
        if (component instanceof IoTDevice) {
            count = 1;
        } else if (component instanceof AbstractCityComponent) {
            for (CityComponent child : ((AbstractCityComponent) component).getChildren()) {
                count += countIoTDevices(child);
            }
        }
        return count;
    }
    
    private void simulateProgress(String message, int delay) {
        System.out.print("   " + message + " [");
        for (int i = 0; i < 10; i++) {
            try {
                Thread.sleep(delay / 10);
                System.out.print("█");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("] ✅");
    }
    
    private void waitForEnter() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
    
    private int getIntInput(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private String getEmergencyEmoji(EmergencyType type) {
        return switch (type) {
            case FIRE -> "fire";
            case MEDICAL -> "MEDICAL";
            case SECURITY -> "Security";
            case ENVIRONMENTAL -> "Environmental";
            case EARTHQUAKE -> "EARTHQUAKE";
            case FLOOD -> "flood";
            case POWER_OUTAGE -> "power outage";
        };
    }
}