package com.skyscanner;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents a search result (hotel or rental car).
 * This class is serialized to JSON for responses.
 */
public class SearchResult {
    
    @JsonProperty
    private String city;
    
    @JsonProperty
    private String title;
    
    @JsonProperty
    private String kind;
    
    /**
     * Default constructor required for JSON deserialization
     */
    public SearchResult() {
    }
    
    /**
     * Constructor with all fields
     * @param city The city where this result is located
     * @param title The name/title of the hotel or rental car service
     * @param kind The type of result ("hotel" or "rental_car")
     */
    public SearchResult(String city, String title, String kind) {
        this.city = city;
        this.title = title;
        this.kind = kind;
    }
    
    /**
     * Get the city name
     * @return The city name
     */
    public String getCity() {
        return city;
    }
    
    /**
     * Get the title/name
     * @return The title
     */
    public String getTitle() {
        return title;
    }
    
    /**
     * Get the kind of result
     * @return The kind (hotel or rental_car)
     */
    public String getKind() {
        return kind;
    }
}
