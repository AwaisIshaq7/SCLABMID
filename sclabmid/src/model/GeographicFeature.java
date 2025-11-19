package model;

import java.util.UUID;

public abstract class GeographicFeature {
    private final String id;
    private String name;

    public GeographicFeature(String name) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public abstract Point getLocation();
    public abstract double getSize();

    @Override
    public String toString() {
        return String.format("%s[name=%s]", getClass().getSimpleName(), name);
    }
}