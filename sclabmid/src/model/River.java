package model;

import java.util.ArrayList;
import java.util.List;

public class River extends GeographicFeature {
    private List<Point> path;

    public River(String name) {
        super(name);
        this.path = new ArrayList<>();
    }

    public void addPoint(Point point) {
        path.add(point);
    }

    public List<Point> getPath() {
        return new ArrayList<>(path);
    }

    public double calculateLength() {
        if (path.size() < 2) return 0;
        double length = 0;
        for (int i = 1; i < path.size(); i++) {
            length += distance(path.get(i-1), path.get(i));
        }
        return length;
    }

    private double distance(Point p1, Point p2) {
        double latDiff = p1.getLat() - p2.getLat();
        double lonDiff = p1.getLon() - p2.getLon();
        return Math.sqrt(latDiff * latDiff + lonDiff * lonDiff) * 111;
    }

    @Override
    public Point getLocation() {
        return path.isEmpty() ? null : path.get(0);
    }

    @Override
    public double getSize() {
        return calculateLength();
    }

    @Override
    public String toString() {
        return String.format("River{name=%s, length=%.1fkm}", getName(), calculateLength());
    }
}