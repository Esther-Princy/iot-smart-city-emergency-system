package com.smartcity.composite;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a district within the city.
 */
public class District extends AbstractCityComponent {
    private final String zipCode;
    private final double areaSqKm;
    private final int population;
    
    public District(String id, String name, String zipCode, double areaSqKm, int population) {
        super(id, name, ComponentType.DISTRICT);
        this.zipCode = validateZipCode(zipCode);
        this.areaSqKm = validateArea(areaSqKm);
        this.population = validatePopulation(population);
        validateState();
    }
    
    private String validateZipCode(String zipCode) {
        Objects.requireNonNull(zipCode, "Zip code cannot be null");
        if (!zipCode.matches("\\d{5}")) {
            throw new IllegalArgumentException("Invalid zip code format: " + zipCode);
        }
        return zipCode;
    }
    
    private double validateArea(double area) {
        if (area <= 0) throw new IllegalArgumentException("Area must be positive: " + area);
        return area;
    }
    
    private int validatePopulation(int population) {
        if (population < 0) throw new IllegalArgumentException("Population cannot be negative: " + population);
        return population;
    }
    
    public List<Building> getBuildings() {
        List<Building> buildings = new ArrayList<>();
        for (CityComponent child : getChildren()) {
            if (child instanceof Building) {
                buildings.add((Building) child);
            }
        }
        return buildings;
    }
    
    public double getPopulationDensity() {
        return population / areaSqKm;
    }
    
    public String getZipCode() { return zipCode; }
    public double getAreaSqKm() { return areaSqKm; }
    public int getPopulation() { return population; }
}