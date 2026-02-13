package com.skyscanner;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.ArrayList;
import java.util.List;

/**
 * REST resource for handling search requests.
 * Exposes the /search endpoint for POST requests.
 */
@Path("/search")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class SearchResource {
    
    private List<SearchResult> searchResults;
    
    /**
     * Constructor that receives the list of all search results
     * @param searchResults The complete list of hotels and rental cars
     */
    public SearchResource(List<SearchResult> searchResults) {
        this.searchResults = searchResults;
    }
    
    /**
     * Handles POST requests to /search endpoint.
     * Filters search results by city name (case-insensitive).
     * 
     * @param search The search request containing the city name
     * @return List of matching hotels and rental cars
     */
    @POST
    public List<SearchResult> search(@NotNull @Valid Search search) {
        List<SearchResult> response = new ArrayList<>();
        
        // Filter results by city (case-insensitive comparison)
        for (SearchResult result : searchResults) {
            if (result.getCity().equalsIgnoreCase(search.getCity())) {
                response.add(result);
            }
        }
        
        return response;
    }
}
