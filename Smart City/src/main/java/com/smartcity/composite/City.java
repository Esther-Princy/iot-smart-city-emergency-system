package com.smartcity.composite;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents the entire city as a composite component.
 */
public class City extends AbstractCityComponent {
    private final String mayor;
    private final int establishedYear;
    
    public City(String id, String name, String mayor, int establishedYear) {
        super(id, name, ComponentType.CITY);
        this.mayor = Objects.requireNonNull(mayor, "Mayor name cannot be null");
        this.establishedYear = validateYear(establishedYear);
        validateState();
    }
    
    private int validateYear(int year) {
        if (year < 1800 || year > java.time.Year.now().getValue()) {
            throw new IllegalArgumentException("Invalid established year: " + year);
        }
        return year;
    }
    
    public List<District> getDistricts() {
        List<District> districts = new ArrayList<>();
        for (CityComponent child : getChildren()) {
            if (child instanceof District) {
                districts.add((District) child);
            }
        }
        return districts;
    }
    
    public District findDistrict(String districtName) {
        Objects.requireNonNull(districtName, "District name cannot be null");
        return getDistricts().stream()
                .filter(district -> district.getName().equalsIgnoreCase(districtName.trim()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("District not found: " + districtName));
    }
    
    @Override
    public void activateEmergency() {
        if (getChildren().isEmpty()) {
            throw new IllegalStateException("Cannot activate emergency: City has no districts configured");
        }
        super.activateEmergency();
    }
    
    public String getMayor() { return mayor; }
    public int getEstablishedYear() { return establishedYear; }
}