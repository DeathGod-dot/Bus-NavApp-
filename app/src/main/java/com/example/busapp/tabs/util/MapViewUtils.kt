package com.example.busapp.tabs.util

import android.content.Context
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import org.osmdroid.views.overlay.compass.CompassOverlay
import org.osmdroid.views.overlay.gestures.RotationGestureOverlay
import org.osmdroid.views.overlay.mylocation.GpsMyLocationProvider
import org.osmdroid.views.overlay.mylocation.MyLocationNewOverlay

fun initMapView(context: Context, mapView: MapView) {
    // Configure map
    Configuration.getInstance().load(context, context.getSharedPreferences("osm_prefs", Context.MODE_PRIVATE))
    mapView.setTileSource(TileSourceFactory.MAPNIK)
    mapView.setMultiTouchControls(true)
    
    // Add compass overlay
    val compassOverlay = CompassOverlay(context, mapView).apply {
        enableCompass()
    }
    mapView.overlays.add(compassOverlay)
    
    // Add rotation gesture overlay
    val rotationGestureOverlay = RotationGestureOverlay(context, mapView)
    rotationGestureOverlay.isEnabled = true
    mapView.overlays.add(rotationGestureOverlay)
}

fun addBusMarker(
    mapView: MapView,
    bus: com.example.busapp.tabs.model.BusLocation,
    onMarkerClick: (bus: com.example.busapp.tabs.model.BusLocation) -> Unit = {}
): Marker {
    return Marker(mapView).apply {
        position = GeoPoint(bus.latitude, bus.longitude)
        setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
        title = "Bus ${bus.id}"
        snippet = "Route: ${bus.route}\nNext Stop: ${bus.nextStop} (${bus.etaToNextStop} min)"
        setOnMarkerClickListener { _, _ ->
            onMarkerClick(bus)
            true
        }
        mapView.overlays.add(this)
    }
}

fun setupLocationOverlay(context: Context, mapView: MapView): MyLocationNewOverlay {
    val locationOverlay = MyLocationNewOverlay(
        GpsMyLocationProvider(context),
        mapView
    ).apply {
        enableMyLocation()
        enableFollowLocation()
        isDrawAccuracyEnabled = true
    }
    mapView.overlays.add(locationOverlay)
    return locationOverlay
}
