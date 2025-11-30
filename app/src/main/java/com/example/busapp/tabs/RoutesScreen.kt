package com.example.busapp.tabs

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class RouteInfo(
    val id: String,
    val name: String,
    val stops: List<String>,
    val color: Color,
    val distance: String,
    val duration: String,
    val latitude: Double,
    val longitude: Double
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RoutesScreen(
    onBackClick: () -> Unit = {},
    onRouteClick: (String, Double, Double) -> Unit = { _, _, _ -> },
    modifier: Modifier = Modifier
) {
    val routes = remember {
        listOf(
            RouteInfo(
                id = "1",
                name = "Route 1 - Downtown",
                stops = listOf("Main Gate", "Library", "Cafeteria", "Main Campus", "Admin Block"),
                color = Color(0xFF6200EE),
                distance = "8.5 km",
                duration = "25 mins",
                latitude = 28.6139,
                longitude = 77.2090
            ),
            RouteInfo(
                id = "2",
                name = "Route 2 - City Center",
                stops = listOf("City Center", "Shopping Mall", "Metro Station", "Engineering Block", "Hostel"),
                color = Color(0xFF03DAC6),
                distance = "12.3 km",
                duration = "35 mins",
                latitude = 28.6189,
                longitude = 77.2150
            ),
            RouteInfo(
                id = "3",
                name = "Route 3 - Surbaria",
                stops = listOf("Surbaria", "Market", "Hospital", "Science Block", "Sports Complex"),
                color = Color(0xFFFF4081),
                distance = "10.2 km",
                duration = "30 mins",
                latitude = 28.6089,
                longitude = 77.2000
            ),
            RouteInfo(
                id = "4",
                name = "Route 4 - Campus Loop",
                stops = listOf("Main Gate", "Academic Block", "Library", "Hostel", "Sports Ground", "Main Gate"),
                color = Color(0xFFFFA000),
                distance = "5.5 km",
                duration = "15 mins",
                latitude = 28.6250,
                longitude = 77.2180
            ),
            RouteInfo(
                id = "5",
                name = "Route 5 - Express",
                stops = listOf("Railway Station", "Bus Stand", "Library", "Main Campus"),
                color = Color(0xFF9C27B0),
                distance = "15.8 km",
                duration = "40 mins",
                latitude = 28.6050,
                longitude = 77.1950
            )
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Bus Routes",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(
                    text = "Tap on a route to view on map",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }
            
            items(routes) { route ->
                RouteCard(
                    route = route,
                    onClick = { onRouteClick(route.id, route.latitude, route.longitude) }
                )
            }
        }
    }
}

@Composable
fun RouteCard(route: RouteInfo, onClick: () -> Unit = {}) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 2.dp, shape = RoundedCornerShape(12.dp))
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .background(
                            color = route.color.copy(alpha = 0.15f),
                            shape = RoundedCornerShape(12.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.DirectionsBus,
                        contentDescription = null,
                        tint = route.color,
                        modifier = Modifier.size(28.dp)
                    )
                }
                
                Spacer(modifier = Modifier.width(16.dp))
                
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = route.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.MyLocation,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.outline,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = route.distance,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            text = "•",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.outline
                        )
                        Text(
                            text = route.duration,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Divider(color = MaterialTheme.colorScheme.outlineVariant)
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Stops
            Text(
                text = "Stops (${route.stops.size})",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Stop list with connecting lines
            route.stops.forEachIndexed { index, stop ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Circle
                        Box(
                            modifier = Modifier
                                .size(12.dp)
                                .background(
                                    color = if (index == 0 || index == route.stops.lastIndex) 
                                        route.color 
                                    else 
                                        route.color.copy(alpha = 0.5f),
                                    shape = CircleShape
                                )
                        )
                        
                        // Connecting line (except for last stop)
                        if (index < route.stops.lastIndex) {
                            Box(
                                modifier = Modifier
                                    .width(2.dp)
                                    .height(24.dp)
                                    .background(color = route.color.copy(alpha = 0.3f))
                            )
                        }
                    }
                    
                    Spacer(modifier = Modifier.width(12.dp))
                    
                    Text(
                        text = stop,
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (index == 0 || index == route.stops.lastIndex) 
                            MaterialTheme.colorScheme.onSurface 
                        else 
                            MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = if (index == 0 || index == route.stops.lastIndex) 
                            FontWeight.Medium 
                        else 
                            FontWeight.Normal,
                        modifier = Modifier.padding(vertical = 2.dp)
                    )
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun PreviewRoutesScreen() {
    MaterialTheme {
        RoutesScreen()
    }
}
