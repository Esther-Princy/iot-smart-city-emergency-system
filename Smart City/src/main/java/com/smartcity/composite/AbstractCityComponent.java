package com.smartcity.composite;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Abstract base class implementing common functionality for composite pattern.
 */
public abstract class AbstractCityComponent implements CityComponent {
    protected final String id;
    protected final String name;
    protected ComponentStatus status;
    protected final List<CityComponent> children;
    protected final ComponentType componentType;
    
    protected AbstractCityComponent(String id, String name, ComponentType componentType) {
        this.id = Objects.requireNonNull(id, "Component ID cannot be null");
        this.name = Objects.requireNonNull(name, "Component name cannot be null");
        this.componentType = Objects.requireNonNull(componentType, "Component type cannot be null");
        this.children = new ArrayList<>();
        this.status = ComponentStatus.ONLINE;
    }
    
    @Override
    public String getId() { return id; }
    
    @Override
    public String getName() { return name; }
    
    @Override
    public ComponentType getComponentType() { return componentType; }
    
    public void addChild(CityComponent component) {
        Objects.requireNonNull(component, "Child component cannot be null");
        if (children.contains(component)) {
            throw new IllegalArgumentException("Component already exists: " + component.getId());
        }
        children.add(component);
    }
    
    public void removeChild(CityComponent component) {
        Objects.requireNonNull(component, "Child component cannot be null");
        if (!children.remove(component)) {
            throw new IllegalArgumentException("Component not found: " + component.getId());
        }
    }
    
    public List<CityComponent> getChildren() {
        return new ArrayList<>(children);
    }
    
    @Override
    public void activateEmergency() {
        this.status = ComponentStatus.EMERGENCY_ACTIVE;
        for (CityComponent child : children) {
            child.activateEmergency();
        }
    }
    
    @Override
    public void deactivateEmergency() {
        this.status = ComponentStatus.ONLINE;
        for (CityComponent child : children) {
            child.deactivateEmergency();
        }
    }
    
    @Override
    public ComponentStatus getStatus() { return status; }
    
    protected void validateState() {
        if (id.trim().isEmpty()) throw new IllegalStateException("Component ID cannot be empty");
        if (name.trim().isEmpty()) throw new IllegalStateException("Component name cannot be empty");
    }
}