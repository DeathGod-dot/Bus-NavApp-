package com.example.busapp.tabs.model

import org.osmdroid.util.GeoPoint

data class BusLocation(
    val id: String,
    val route: String,
    val routeName: String = "",
    val driverName: String = "",
    val busNumber: String = "",
    val contactNumber: String = "",
    val bearing: Float = 0f,
    val speed: Float = 0f,
    val passengers: Int = 0,
    val capacity: Int = 40,
    val currentStopIndex: Int = 0,
    val totalStops: Int = 0,
    val nextStop: String = "",
    val etaToNextStop: Int = 0,
    val isMoving: Boolean = false,
    val lastUpdated: Long = System.currentTimeMillis(),
    val location: GeoPoint = GeoPoint(0.0, 0.0)
) {
    val latitude: Double
        get() = location.latitude
    
    val longitude: Double
        get() = location.longitude
}
