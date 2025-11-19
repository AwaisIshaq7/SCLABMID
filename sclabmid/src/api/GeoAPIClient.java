package api;

import model.Point;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class GeoAPIClient {

    public static Point geocodeCity(String cityName) {
        try {
            // Format city name for URL
            String formattedCity = cityName.replace(" ", "+");
            String urlString = "https://nominatim.openstreetmap.org/search?city=" +
                    formattedCity + "&format=json&limit=1";

            System.out.println(" Searching for: " + cityName);

            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("User-Agent", "GIS-Edu-App/1.0"); // Required!

            // Read API response
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream()));

            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            // Parse JSON manually (no external library needed)
            String json = response.toString();
            return parseCoordinatesFromJSON(json, cityName);

        } catch (Exception e) {
            System.out.println(" Error finding " + cityName + ": " + e.getMessage());
            return null;
        }
    }

    private static Point parseCoordinatesFromJSON(String json, String cityName) {
        try {
            // Simple JSON parsing - look for "lat" and "lon" fields
            if (json.contains("\"lat\"") && json.contains("\"lon\"")) {
                int latStart = json.indexOf("\"lat\":\"") + 7;
                int latEnd = json.indexOf("\"", latStart);
                int lonStart = json.indexOf("\"lon\":\"") + 7;
                int lonEnd = json.indexOf("\"", lonStart);

                if (latStart > 6 && lonStart > 6) {
                    String latStr = json.substring(latStart, latEnd);
                    String lonStr = json.substring(lonStart, lonEnd);

                    double lat = Double.parseDouble(latStr);
                    double lon = Double.parseDouble(lonStr);

                    System.out.println(" Found " + cityName + " at: " + lat + ", " + lon);
                    return new Point(lat, lon);
                }
            }
            System.out.println(" No coordinates found for " + cityName);
            return null;

        } catch (Exception e) {
            System.out.println(" Error parsing coordinates for " + cityName);
            return null;
        }
    }

    public static void demonstrateAPI() {
        System.out.println("\n Calling the Api for the coordinates of the given cities ");

        String[] testCities = {"Jakarta", "Mumbai", "Tokyo"};

        for (String city : testCities) {
            Point location = geocodeCity(city);
            if (location != null) {
                System.out.println(" Found: " + city + " → " + location);
            }

            // Be polite to the API - wait between requests
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
        }
    }
}