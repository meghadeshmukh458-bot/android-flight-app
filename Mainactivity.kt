package com.example.flightbooking

// ─────────────────────────────────────────────────────────────────
// MainActivity.kt
//
// This is the main (and only) screen of the Flight Booking app.
// It displays flight details using the Backpack Android UI library.
//
// What this file does:
//  1. Sets up the screen using the XML layout (activity_main.xml)
//  2. Uses View Binding to access views without calling findViewById
//  3. Populates flight data (flight number, times, etc.)
//  4. Handles the "Book This Flight" button tap
//
// Beginner tip:
//  - AppCompatActivity is the base class for all screens in Android.
//  - onCreate() is called when the screen is first created — like a
//    constructor for your UI.
// ─────────────────────────────────────────────────────────────────

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.flightbooking.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    // ── View Binding ──────────────────────────────────────────────
    // View Binding automatically generates a class from activity_main.xml
    // so we can access every view by its ID without calling findViewById.
    // "binding" is our gateway to all the views on screen.
    // ─────────────────────────────────────────────────────────────
    private lateinit var binding: ActivityMainBinding

    // ── Flight data ───────────────────────────────────────────────
    // Storing flight details as constants here makes them easy to
    // change later, e.g. when you connect to a real API.
    // ─────────────────────────────────────────────────────────────
    private val flightNumber   = "AI-203"
    private val departureCode  = "BOM"
    private val departureTime  = "10:30 AM"
    private val arrivalCode    = "DEL"
    private val arrivalTime    = "12:45 PM"

    // ── onCreate ──────────────────────────────────────────────────
    // Called automatically by Android when this screen is created.
    // This is where you set up your UI.
    // ─────────────────────────────────────────────────────────────
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate the layout — this turns activity_main.xml into
        // real View objects that appear on screen.
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Populate all the flight data into the UI
        setupFlightData()

        // Set up button click behaviour
        setupBookButton()
    }

    // ── setupFlightData ───────────────────────────────────────────
    // Pushes the flight data variables into the visible text views.
    // In a real app you would fetch this data from a server/API.
    // ─────────────────────────────────────────────────────────────
    private fun setupFlightData() {

        // Update the flight number shown on the Flight Details card.
        // The ID "textFlightNumber" matches android:id in activity_main.xml.
        binding.textFlightNumber.text = flightNumber

        // Update departure and arrival times on their respective cards.
        binding.textDepartureTime.text = departureTime
        binding.textArrivalTime.text   = arrivalTime

        // The airport codes (BOM, DEL) and city names are set directly
        // in XML for this demo. In a real app, you would also set them
        // here via binding.textBomCode.text = departureCode, etc.
    }

    // ── setupBookButton ───────────────────────────────────────────
    // Adds a click listener to the "Book This Flight" BpkButton.
    // A Toast is a small pop-up message that appears briefly on screen.
    // ─────────────────────────────────────────────────────────────
    private fun setupBookButton() {
        binding.btnBookNow.setOnClickListener {

            // Show a short confirmation Toast
            // In a real app you would navigate to a payment screen here.
            Toast.makeText(
                this,
                "Booking $flightNumber: $departureCode $departureTime → $arrivalCode $arrivalTime",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
