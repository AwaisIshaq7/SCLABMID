package model;

import java.util.*;

public class DataSet {
    private List<GeographicFeature> features;
    private Map<String, GeographicFeature> featureMap;

    public DataSet() {
        features = new ArrayList<>();
        featureMap = new HashMap<>();
    }

    public void addFeature(GeographicFeature feature) {
        features.add(feature);
        featureMap.put(feature.getName().toLowerCase(), feature);
    }

    public List<GeographicFeature> getAllFeatures() {
        return new ArrayList<>(features);
    }

    public GeographicFeature getFeature(String name) {
        return featureMap.get(name.toLowerCase());
    }

    public List<GeographicFeature> findNearby(Point center, double radius) {
        List<GeographicFeature> result = new ArrayList<>();
        for (GeographicFeature feature : features) {
            if (feature.getLocation() != null &&
                    distance(center, feature.getLocation()) <= radius) {
                result.add(feature);
            }
        }
        return result;
    }

    private double distance(Point p1, Point p2) {
        double latDiff = p1.getLat() - p2.getLat();
        double lonDiff = p1.getLon() - p2.getLon();
        return Math.sqrt(latDiff * latDiff + lonDiff * lonDiff) * 111;
    }

    public void displayAll() {
        System.out.println("\n=== ALL FEATURES ===");
        for (GeographicFeature feature : features) {
            System.out.println(feature);
        }
    }

    public void displayStats() {
        long cities = features.stream().filter(f -> f instanceof City).count();
        long rivers = features.stream().filter(f -> f instanceof River).count();
        System.out.printf("\nDataset Stats: %d total features (%d cities, %d rivers)%n",
                features.size(), cities, rivers);
    }
}