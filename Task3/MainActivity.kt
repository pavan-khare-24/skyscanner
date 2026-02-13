package com.skyscanner.flightscry

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

/**
 * MainActivity for Flightscry - Flight Itinerary Viewer
 * 
 * This is a proof of concept (PoC) application that displays
 * flight itinerary information using Skyscanner's Backpack UI library.
 * 
 * Currently displays dummy data for demonstration purposes.
 */
class MainActivity : AppCompatActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        // Future implementation: Load flight data from API or database
        // For PoC, all data is hardcoded in the XML layout
    }
}
