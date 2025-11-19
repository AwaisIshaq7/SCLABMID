package utils;

import model.*;
import java.io.*;

public class FileManager {

    public static void saveToFile(DataSet dataSet, String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("TYPE ,NAME ,LATITUDE ,LONGITUDE ,POPULATION ");

            for (GeographicFeature feature : dataSet.getAllFeatures()) {
                if (feature instanceof City) {
                    City city = (City) feature;
                    writer.printf("CITY,%s,%.6f,%.6f,%d%n",
                            city.getName(),
                            city.getLocation().getLat(),
                            city.getLocation().getLon(),
                            city.getPopulation());
                } else if (feature instanceof River) {
                    writer.printf("RIVER,%s%n", feature.getName());
                }
            }
            System.out.println(" Data saved to: " + filename);
        } catch (IOException e) {
            System.out.println(" Error saving file: " + e.getMessage());
        }
    }

    public static DataSet loadFromFile(String filename) {
        DataSet dataSet = new DataSet();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line = reader.readLine(); // Skip header

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    String type = parts[0];
                    String name = parts[1];

                    if ("CITY".equals(type) && parts.length >= 5) {
                        double lat = Double.parseDouble(parts[2]);
                        double lon = Double.parseDouble(parts[3]);
                        int population = Integer.parseInt(parts[4]);

                        City city = new City(name, new Point(lat, lon), population);
                        dataSet.addFeature(city);
                    } else if ("RIVER".equals(type)) {
                        River river = new River(name);
                        dataSet.addFeature(river);
                    }
                }
            }
            System.out.println(" Data loaded from: " + filename);
        } catch (IOException e) {
            System.out.println(" Error loading file: " + e.getMessage());
        }

        return dataSet;
    }
}