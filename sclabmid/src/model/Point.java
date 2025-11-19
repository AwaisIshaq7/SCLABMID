package model;

public class Point {
    private double lat;
    private double lon;

    public Point(double lat, double lon) {
        this.lat = lat;
        this.lon = lon;
    }

    public double getLat() { return lat; }
    public double getLon() { return lon; }

    @Override
    public String toString() {
        return String.format("(%.4f, %.4f)", lat, lon);
    }
}