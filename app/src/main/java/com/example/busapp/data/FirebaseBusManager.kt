package com.example.busapp.data

import android.location.Location
import android.util.Log
import com.example.busapp.tabs.model.BusLocation
import com.example.busapp.tabs.model.Checkpoint
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import org.osmdroid.util.GeoPoint
import java.util.*
import kotlin.collections.hashMapOf

/**
 * Firebase Manager for real-time bus tracking
 * Handles reading and writing bus locations to Firebase Realtime Database
 */
class FirebaseBusManager {
    companion object {
        private const val TAG = "FirebaseBusManager"
    }
    private val database = FirebaseDatabase.getInstance()
    private val busesRef = database.getReference("buses")
    private val routesRef = database.getReference("routes")
    
    // In-memory cache for routes to reduce database reads
    private val routeCache = mutableMapOf<String, List<Checkpoint>>()
    
    /**
     * Get real-time bus locations with ETA and route info
     */
    fun getBusLocationsFlow(): Flow<List<BusLocation>> = callbackFlow {
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val buses = mutableListOf<BusLocation>()
                
                snapshot.children.forEach { busSnapshot ->
                    try {
                        val id = busSnapshot.key ?: return@forEach
                        val routeId = busSnapshot.child("routeId").getValue(String::class.java) ?: ""
                        val routeName = busSnapshot.child("routeName").getValue(String::class.java) ?: ""
                        val driverName = busSnapshot.child("driverName").getValue(String::class.java) ?: ""
                        val busNumber = busSnapshot.child("busNumber").getValue(String::class.java) ?: ""
                        val contactNumber = busSnapshot.child("contactNumber").getValue(String::class.java) ?: ""
                        val latitude = busSnapshot.child("location").child("latitude").getValue(Double::class.java) ?: 0.0
                        val longitude = busSnapshot.child("location").child("longitude").getValue(Double::class.java) ?: 0.0
                        val bearing = busSnapshot.child("bearing").getValue(Float::class.java) ?: 0f
                        val speed = busSnapshot.child("speed").getValue(Float::class.java) ?: 0f
                        val passengers = busSnapshot.child("passengers").getValue(Int::class.java) ?: 0
                        val capacity = busSnapshot.child("capacity").getValue(Int::class.java) ?: 40
                        val currentStopIndex = busSnapshot.child("currentStopIndex").getValue(Int::class.java) ?: 0
                        val lastUpdated = busSnapshot.child("lastUpdated").getValue(Long::class.java) ?: 0L
                        
                        // Get route checkpoints
                        val routeCheckpoints = routeCache[routeId] ?: emptyList()
                        val totalStops = routeCheckpoints.size
                        
                        // Calculate next stop and ETA
                        val (nextStop, eta) = calculateNextStopAndETA(
                            currentLocation = GeoPoint(latitude, longitude),
                            checkpoints = routeCheckpoints,
                            currentStopIndex = currentStopIndex,
                            speed = speed
                        )
                        
                        buses.add(
                            BusLocation(
                                id = id,
                                route = routeId,
                                routeName = routeName,
                                driverName = driverName,
                                busNumber = busNumber,
                                contactNumber = contactNumber,
                                bearing = bearing,
                                speed = speed,
                                passengers = passengers,
                                capacity = capacity,
                                currentStopIndex = currentStopIndex,
                                totalStops = totalStops,
                                nextStop = nextStop,
                                etaToNextStop = eta,
                                isMoving = speed > 5f, // Consider bus moving if speed > 5 km/h
                                lastUpdated = lastUpdated
                            )
                        )
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
                
                trySend(buses)
            }
            
            override fun onCancelled(error: DatabaseError) {
                // Handle error
            }
        }
        
        busesRef.addValueEventListener(listener)
        
        awaitClose {
            busesRef.removeEventListener(listener)
        }
    }
    
    /**
     * Calculate next stop and ETA based on current location and route
     */
    private fun calculateNextStopAndETA(
        currentLocation: GeoPoint,
        checkpoints: List<Checkpoint>,
        currentStopIndex: Int,
        speed: Float
    ): Pair<String, Int> {
        if (checkpoints.isEmpty() || currentStopIndex >= checkpoints.lastIndex) {
            return "Final Stop" to 0
        }

        val nextCheckpoint = checkpoints.getOrNull(currentStopIndex + 1) ?: return "Final Stop" to 0
        val currentPoint = Location("").apply {
            latitude = currentLocation.latitude
            longitude = currentLocation.longitude
        }
        
        val nextPoint = Location("").apply {
            latitude = nextCheckpoint.latitude
            longitude = nextCheckpoint.longitude
        }
        
        val distance = currentPoint.distanceTo(nextPoint) // Distance in meters
        val timeInMinutes = if (speed > 0) (distance / (speed * 1000 / 60)).toInt() else 0
        
        return nextCheckpoint.name to timeInMinutes.coerceAtLeast(0)
    }
    
    /**
     * Load route checkpoints from Firebase
     */
    fun getRouteCheckpoints(routeId: String): Flow<List<Checkpoint>> = callbackFlow {
        if (routeCache.containsKey(routeId)) {
            trySend(routeCache[routeId]!!)
            return@callbackFlow
        }
        
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (!snapshot.exists()) {
                    trySend(emptyList())
                    return@onDataChange
                }

                val checkpoints = mutableListOf<Checkpoint>()
                var invalidCheckpoints = 0

                snapshot.children.forEach { checkpointSnapshot ->
                    try {
                        val name = checkpointSnapshot.child("name").getValue(String::class.java)?.takeIf { it.isNotBlank() } 
                            ?: "Unnamed Stop ${checkpointSnapshot.key}"
                        
                        val lat = checkpointSnapshot.child("latitude").getValue(Double::class.java) ?: 0.0
                        val lng = checkpointSnapshot.child("longitude").getValue(Double::class.java) ?: 0.0
                        val stopId = checkpointSnapshot.child("stopId").getValue(String::class.java) ?: ""
                        val sequence = checkpointSnapshot.child("sequence").getValue(Int::class.java) ?: 0
                        val description = checkpointSnapshot.child("description").getValue(String::class.java) ?: ""
                        
                        val checkpoint = Checkpoint(
                            stopId = stopId,
                            name = name,
                            latitude = lat,
                            longitude = lng,
                            sequence = sequence,
                            description = description
                        )

                        if (checkpoint.isValid()) {
                            checkpoints.add(checkpoint)
                        } else {
                            invalidCheckpoints++
                            Log.w(TAG, "Skipping invalid checkpoint: $name (lat: $lat, lng: $lng)")
                        }
                    } catch (e: Exception) {
                        Log.e(TAG, "Error parsing checkpoint ${checkpointSnapshot.key}: ${e.message}")
                        invalidCheckpoints++
                    }
                }

                if (checkpoints.isEmpty()) {
                    Log.w(TAG, "No valid checkpoints found for route $routeId")
                } else if (invalidCheckpoints > 0) {
                    Log.w(TAG, "Skipped $invalidCheckpoints invalid checkpoints for route $routeId")
                }

                // Sort checkpoints by sequence
                val sortedCheckpoints = checkpoints.sortedBy { it.sequence }
                
                // Update cache and send the result
                routeCache[routeId] = sortedCheckpoints
                try {
                    trySend(sortedCheckpoints)
                } catch (e: Exception) {
                    Log.e(TAG, "Failed to send checkpoints update: ${e.message}")
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e(TAG, "Database error: ${error.message}")
                try {
                    trySend(emptyList())
                } catch (e: Exception) {
                    Log.e(TAG, "Failed to send empty list on cancellation: ${e.message}")
                }
            }
        }
        
        routesRef.child(routeId).child("checkpoints").addValueEventListener(listener)
        
        awaitClose {
            routesRef.child(routeId).child("checkpoints").removeEventListener(listener)
        }
    }
    
    /**
     * Update a single bus location in Firebase
     * Call this from the bus driver's app or GPS tracker
     */
    fun updateBusLocation(busLocation: BusLocation) {
        val updates = hashMapOf<String, Any>(
            "routeId" to (busLocation.route ?: ""),
            "routeName" to (busLocation.routeName ?: ""),
            "driverName" to (busLocation.driverName ?: ""),
            "busNumber" to (busLocation.busNumber ?: ""),
            "contactNumber" to (busLocation.contactNumber ?: ""),
            "location" to hashMapOf<String, Double>(
                "latitude" to busLocation.latitude,
                "longitude" to busLocation.longitude
            ) as Map<String, Double>,
            "bearing" to (busLocation.bearing ?: 0f),
            "speed" to (busLocation.speed ?: 0f),
            "passengers" to (busLocation.passengers ?: 0),
            "capacity" to (busLocation.capacity ?: 40),
        )
        
        // Add currentStopIndex if available
        busLocation.currentStopIndex?.let {
            updates["currentStopIndex"] = it
        }
        
        busesRef.child(busLocation.id).updateChildren(updates)
            .addOnFailureListener { e ->
                e.printStackTrace()
            }
    }
    
    /**
     * Add sample bus data to Firebase (for testing)
     * Call this once to populate Firebase with test data
     */
    fun addSampleBuses() {
        val sampleBuses = listOf(
            BusLocation(
                id = "BUS001",
                route = "Route 1",
                bearing = 45f,
                speed = 30f,
                passengers = 25,
                capacity = 40
            ),
            BusLocation(
                id = "BUS002",
                route = "Route 2",
                bearing = 90f,
                speed = 25f,
                passengers = 30,
                capacity = 40
            ),
            BusLocation(
                id = "BUS003",
                route = "Route 3",
                bearing = 180f,
                speed = 35f,
                passengers = 40,
                capacity = 40
            )
        )
        
        sampleBuses.forEach { bus ->
            updateBusLocation(bus)
        }
    }
    
    /**
     * Simulate bus movement (for testing)
     * Updates bus locations every few seconds
     */
    fun simulateBusMovement(busId: String, deltaLat: Double = 0.001, deltaLng: Double = 0.001) {
        busesRef.child(busId).get().addOnSuccessListener { snapshot ->
            val currentLat = snapshot.child("latitude").getValue(Double::class.java) ?: 0.0
            val currentLng = snapshot.child("longitude").getValue(Double::class.java) ?: 0.0
            
            busesRef.child(busId).child("latitude").setValue(currentLat + deltaLat)
            busesRef.child(busId).child("longitude").setValue(currentLng + deltaLng)
            busesRef.child(busId).child("lastUpdated").setValue(System.currentTimeMillis())
        }
    }
    
    /**
     * Remove a bus from tracking
     */
    fun removeBus(busId: String) {
        busesRef.child(busId).removeValue()
    }
    
    /**
     * Clear all buses (for testing/reset)
     */
    fun clearAllBuses() {
        busesRef.removeValue()
    }
    
    /**
     * Add buses at specific checkpoint locations
     */
    fun addBusesAtCheckpoints(checkpoints: List<Pair<Double, Double>>) {
        checkpoints.forEachIndexed { index, (lat, lng) ->
            val busId = "BUS00${index + 1}"
            val bus = BusLocation(
                id = busId,
                route = "Route ${index + 1}",
                bearing = (index * 45f),
                speed = (20 + index * 5).toFloat(),
                passengers = (15 + index * 5),
                capacity = 40
            )
            updateBusLocation(bus)
        }
    }
}
