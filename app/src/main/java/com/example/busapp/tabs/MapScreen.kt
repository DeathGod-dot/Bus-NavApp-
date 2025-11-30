package com.example.busapp.tabs

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.busapp.data.FirebaseBusManager
import com.example.busapp.tabs.model.BusLocation
import com.example.busapp.tabs.model.Checkpoint
import com.example.busapp.tabs.viewmodel.BusTrackingViewModel
import kotlinx.coroutines.flow.StateFlow
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapScreen(
    onBackClick: () -> Unit = {},
    focusLatitude: Double? = null,
    focusLongitude: Double? = null,
    modifier: Modifier = Modifier,
    viewModel: BusTrackingViewModel = viewModel()
) {
    val context = LocalContext.current
    var selectedBus by remember { mutableStateOf<BusLocation?>(null) }
    val busLocations by viewModel.busLocations.collectAsState()
    
    // Default center location (your college/city)
    val defaultLocation = remember(focusLatitude, focusLongitude) {
        GeoPoint(
            focusLatitude ?: 28.6139,  // Default to Delhi coordinates
            focusLongitude ?: 77.2090
        )
    }
    
    var mapView by remember { mutableStateOf<MapView?>(null) }

    // 5 Checkpoint locations for bus stops/waypoints (example data)
    val checkpoints = remember {
        listOf(
            Checkpoint(
                name = "Checkpoint 1: Main Gate",
                latitude = 28.6139,
                longitude = 77.2090,
                description = "Main entrance checkpoint"
            ),
            Checkpoint(
                name = "Checkpoint 2: North Station",
                latitude = 28.6180,
                longitude = 77.2120,
                description = "North bus station"
            ),
            Checkpoint(
                name = "Checkpoint 3: City Center",
                latitude = 28.6100,
                longitude = 77.2050,
                description = "Downtown checkpoint"
            )
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Live Bus Tracker") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        floatingActionButton = {
            Column(horizontalAlignment = Alignment.End) {
                FloatingActionButton(
                    onClick = { 
                        mapView?.controller?.apply {
                            setCenter(defaultLocation)
                            setZoom(15.0)
                        }
                    },
                    containerColor = MaterialTheme.colorScheme.primary
                ) {
                    Icon(
                        imageVector = Icons.Default.MyLocation,
                        contentDescription = "Center Map"
                    )
                }
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Map View
            AndroidView(
                factory = { ctx ->
                    // Initialize OSM configuration
                    Configuration.getInstance().load(
                        ctx,
                        ctx.getSharedPreferences("osmdroid", Context.MODE_PRIVATE)
                    )
                    Configuration.getInstance().userAgentValue = ctx.packageName

                    MapView(ctx).apply {
                        setTileSource(TileSourceFactory.MAPNIK)
                        setMultiTouchControls(true)
                        
                        // Set initial position and zoom
                        controller.setZoom(15.0)
                        controller.setCenter(defaultLocation)
                        
                        mapView = this
                    }
                },
                update = { map ->
                    // Update markers when bus locations change
                    map.overlays.clear()
                    
                    // Add checkpoint markers
                    checkpoints.forEach { checkpoint ->
                        val checkpointMarker = Marker(map).apply {
                            position = GeoPoint(checkpoint.latitude, checkpoint.longitude)
                            title = checkpoint.name
                            snippet = checkpoint.description
                            setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                        }
                        map.overlays.add(checkpointMarker)
                    }
                    
                    // Add bus markers
                    busLocations.forEach { bus ->
                        val busMarker = Marker(map).apply {
                            position = GeoPoint(bus.latitude, bus.longitude)
                            title = "Bus ${bus.busNumber}"
                            snippet = "Route: ${bus.route}\nSpeed: ${bus.speed} km/h"
                            setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                        }
                        map.overlays.add(busMarker)
                    }
                    
                    map.invalidate()
                },
                modifier = Modifier.fillMaxSize()
            )

            // Bus Info Card
            selectedBus?.let { bus ->
                BusInfoCard(
                    bus = bus,
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(16.dp)
                )
            }
            
            // Bus count indicator
            Column(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(16.dp)
            ) {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Text(
                        text = if (busLocations.isEmpty()) {
                            "No Buses Active"
                        } else {
                            "${busLocations.size} Buses Active"
                        },
                        modifier = Modifier.padding(12.dp),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun BusInfoCard(
    bus: BusLocation,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Bus ${bus.busNumber}",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            InfoRow(
                label = "Route",
                value = bus.route,
                icon = Icons.Default.DirectionsBus
            )
            InfoRow(
                label = "Next Stop",
                value = "${bus.nextStop} (${bus.etaToNextStop} min)"
            )
            InfoRow(
                label = "Status",
                value = if (bus.isMoving) "Moving" else "Stopped"
            )
            InfoRow(
                label = "Passengers",
                value = "${bus.passengers}/${bus.capacity}"
            )
        }
    }
}

@Composable
private fun InfoRow(
    label: String,
    value: String,
    icon: ImageVector? = null
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(vertical = 4.dp)
    ) {
        icon?.let {
            Icon(
                imageVector = it,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
        }
        Text(
            text = "$label: ",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MapScreenPreview() {
    MaterialTheme {
        MapScreen(
            onBackClick = {},
            focusLatitude = null,
            focusLongitude = null,
            modifier = Modifier
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun PreviewMapScreen() {
    MaterialTheme {
        MapScreen(
            onBackClick = {},
            focusLatitude = null,
            focusLongitude = null,
            modifier = Modifier
        )
        MapScreen()
    }
}
