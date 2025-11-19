package model;

import java.util.ArrayList;
import java.util.List;

public class City extends GeographicFeature {
    private Point location;
    private int population;
    private List<String> neighbors;

    public City(String name, Point location, int population) {
        super(name);
        this.location = location;
        this.population = population;
        this.neighbors = new ArrayList<>();
    }

    public int getPopulation() { return population; }

    public double getPopulationDensity() {
        return population / getSize();
    }

    public void addNeighbor(String cityName) {
        neighbors.add(cityName);
    }

    public List<String> getNeighbors() { return new ArrayList<>(neighbors); }

    @Override
    public Point getLocation() { return location; }

    @Override
    public double getSize() { return 100.0; }

    @Override
    public String toString() {
        return String.format("City{name=%s, pop=%,d, density=%.1f}",
                getName(), population, getPopulationDensity());
    }
}