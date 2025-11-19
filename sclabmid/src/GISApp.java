import model.*;
import api.GeoAPIClient;
import utils.FileManager;
import java.util.*;

public class GISApp {
    private DataSet dataSet;

    public GISApp() {
        this.dataSet = new DataSet();
        runDemo();
    }

    private void runDemo() {
        System.out.println(" *** Welcome to \"GEOGRAPHICAL DATA ANALYZER\" *** ");

        demonstrateOOP();

        demonstrateAPI();

        analyzeRealData();

        demonstrateFileOperations();
    }

    private void demonstrateOOP() {
        System.out.println("\n** Starting Demonstration ** ");

        // Create sample data manually
        City nyc = new City("New York", new Point(40.7128, -74.0060), 8419000);
        City boston = new City("Boston", new Point(42.3601, -71.0589), 675647);
        City rawalpindi = new City("Rawalpindi", new Point(42.3601, -71.0589), 675647);

        River hudson = new River("Hudson River.java");
        hudson.addPoint(new Point(44.1134, -73.9343));
        hudson.addPoint(new Point(42.6526, -73.7562));
        hudson.addPoint(new Point(40.7032, -74.0170));
        hudson.addPoint(new Point(70.4464, 73.9921));

        // Add to dataset
        dataSet.addFeature(nyc);
        dataSet.addFeature(boston);
        dataSet.addFeature(hudson);
        System.out.println("\n Sample Data Created:");
        dataSet.displayAll();
        dataSet.displayStats();

        System.out.println("\n Encapsulation Example:");
        System.out.println("City population: " + nyc.getPopulation() + " (accessed via getter)");
        System.out.println("Population density: " + nyc.getPopulationDensity() + " (calculated method)");
    }

    private void demonstrateAPI() {
        System.out.println("\n REAL API INTEGRATION ");
        GeoAPIClient.demonstrateAPI();

        System.out.println("\nNow Adding Real Cities from API:");
        addRealCitiesFromAPI();
    }

    private void addRealCitiesFromAPI() {
        String[] worldCities = {"London", "Paris", "Tokyo"};
        Map<String, Integer> populations = Map.of(
                "London", 8982000,
                "Paris", 2148000,
                "Tokyo", 13960000
        );

        for (String cityName : worldCities) {
            Point realLocation = GeoAPIClient.geocodeCity(cityName);
            if (realLocation != null) {
                City city = new City(cityName, realLocation, populations.get(cityName));
                dataSet.addFeature(city);
                System.out.println(" Added Successfully: " + cityName);
            }

            try { Thread.sleep(1000); } catch (InterruptedException e) {}
        }
    }

    private void analyzeRealData() {
        System.out.println("\n* REAL DATA ANALYSIS *");

        dataSet.displayStats();

        System.out.println("\n Proximity Search (cities within 500km of London):");
        GeographicFeature london = dataSet.getFeature("London");
        if (london != null) {
            List<GeographicFeature> nearby = dataSet.findNearby(london.getLocation(), 500);
            for (GeographicFeature feature : nearby) {
                System.out.println("   • " + feature.getName());
            }
        }

        System.out.println("\n All Cities with the Real Data:");
        for (GeographicFeature feature : dataSet.getAllFeatures()) {
            if (feature instanceof City) {
                System.out.println("   " + feature);
            }
        }
    }

    private void demonstrateFileOperations() {
        System.out.println("\n ===* FILE OPERATIONS *===");
        FileManager.saveToFile(dataSet, "geodata.csv");

        System.out.println("\nSimulating file load operation...");

        System.out.println(" File operations that were demonstrated!");
    }

    public static void main(String[] args) {
        new GISApp();
    }
}