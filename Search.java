package com.skyscanner;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents a search request from users.
 * This class is deserialized from JSON POST requests.
 */
public class Search {
    
    @JsonProperty
    private String city;
    
    /**
     * Default constructor required for JSON deserialization
     */
    public Search() {
    }
    
    /**
     * Constructor with city parameter
     * @param city The city to search for
     */
    public Search(String city) {
        this.city = city;
    }
    
    /**
     * Get the city name from the search
     * @return The city name
     */
    public String getCity() {
        return city;
    }
}
