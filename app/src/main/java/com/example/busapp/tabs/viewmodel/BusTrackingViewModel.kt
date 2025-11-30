package com.example.busapp.tabs.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.busapp.data.FirebaseBusManager
import com.example.busapp.tabs.model.BusLocation
import com.example.busapp.tabs.RouteInfo
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import org.osmdroid.util.GeoPoint

class BusTrackingViewModel(
    private val firebaseBusManager: FirebaseBusManager = FirebaseBusManager()
) : ViewModel() {

    private val _busLocations = MutableStateFlow<List<BusLocation>>(emptyList())
    val busLocations: StateFlow<List<BusLocation>> = _busLocations

    private val _routes = MutableStateFlow<List<RouteInfo>>(emptyList())
    val routes: StateFlow<List<RouteInfo>> = _routes

    init {
        loadBusLocations()
        // Routes are currently hardcoded in RoutesScreen, so we'll just use an empty list for now
        // If you need to load routes from Firebase, you'll need to implement that in FirebaseBusManager
    }

    private fun loadBusLocations() {
        viewModelScope.launch {
            firebaseBusManager.getBusLocationsFlow().collect { locations ->
                _busLocations.value = locations
            }
        }
    }

    fun updateBusLocation(
        busId: String,
        location: GeoPoint,
        speed: Float = 0f,
        bearing: Float = 0f,
        currentStopIndex: Int = 0
    ) {
        viewModelScope.launch {
            val busLocation = BusLocation(
                id = busId,
                route = "", // You might want to pass this as a parameter
                location = location,
                speed = speed,
                bearing = bearing,
                currentStopIndex = currentStopIndex
            )
            firebaseBusManager.updateBusLocation(busLocation)
        }
    }
}
