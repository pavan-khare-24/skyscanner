package com.skyscanner;

import io.dropwizard.core.Application;
import io.dropwizard.core.setup.Environment;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Main application class for the Hoen Scanner microservice.
 * Loads hotel and rental car data and registers the search endpoint.
 */
public class HoenScannerApplication extends Application<HoenScannerConfiguration> {
    
    public static void main(String[] args) throws Exception {
        new HoenScannerApplication().run(args);
    }
    
    @Override
    public String getName() {
        return "Hoen Scanner";
    }
    
    @Override
    public void run(final HoenScannerConfiguration configuration, final Environment environment) throws Exception {
        // Create ObjectMapper for JSON deserialization
        ObjectMapper mapper = new ObjectMapper();
        
        // Load rental cars from JSON file
        List<SearchResult> carResults = Arrays.asList(
            mapper.readValue(
                getClass().getClassLoader().getResource("rental_cars.json"),
                SearchResult[].class
            )
        );
        
        // Load hotels from JSON file
        List<SearchResult> hotelResults = Arrays.asList(
            mapper.readValue(
                getClass().getClassLoader().getResource("hotels.json"),
                SearchResult[].class
            )
        );
        
        // Combine both lists into a single searchable list
        List<SearchResult> searchResults = new ArrayList<>();
        searchResults.addAll(carResults);
        searchResults.addAll(hotelResults);
        
        // Register the SearchResource with the combined results
        final SearchResource resource = new SearchResource(searchResults);
        environment.jersey().register(resource);
    }
}
