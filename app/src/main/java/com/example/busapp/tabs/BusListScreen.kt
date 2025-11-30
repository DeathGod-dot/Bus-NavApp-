@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.busapp.tabs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


data class BusInfo(
    val id: String,
    val route: String,
    val destination: String,
    val time: String,
    val extra: String,
    val color: Color,
    val capacity: Int = 40,
    val passengers: Int = (0..40).random(),
    val status: BusStatus = BusStatus.ON_TIME,
    val latitude: Double = 0.0,
    val longitude: Double = 0.0
)

enum class BusStatus {
    ON_TIME,
    DELAYED,
    EARLY,
    FULL
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalComposeUiApi::class)
@Composable
fun BusListScreen(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit = {},
    onBusClick: (String) -> Unit = {}
) {
    var buses by remember { mutableStateOf(sampleBuses) }
    var isLoading by remember { mutableStateOf(false) }
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var isSearchVisible by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val keyboardController = LocalSoftwareKeyboardController.current
    val searchFocusRequester = remember { FocusRequester() }

    val filteredBuses = buses.filter { bus ->
        searchQuery.isEmpty() || bus.route.contains(searchQuery, ignoreCase = true) ||
                bus.destination.contains(searchQuery, ignoreCase = true)
    }

    fun refreshBuses() {
        scope.launch {
            isLoading = true
            // Simulate network delay
            delay(1500)
            buses = sampleBuses.shuffled()
            isLoading = false
            snackbarHostState.showSnackbar("Bus list refreshed")
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    if (isSearchVisible) {
                        SearchBar(
                            searchQuery = searchQuery,
                            onSearchQueryChange = { searchQuery = it },
                            onSearchDone = { 
                                keyboardController?.hide()
                                isSearchVisible = false 
                            },
                            onClearClick = { 
                                searchQuery = ""
                                keyboardController?.hide()
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .focusRequester(searchFocusRequester)
                        )
                        LaunchedEffect(Unit) {
                            searchFocusRequester.requestFocus()
                        }
                    } else {
                        Text("College Buses")
                    }
                },
                navigationIcon = {
                    if (isSearchVisible) {
                        IconButton(onClick = { isSearchVisible = false }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    }
                },
                actions = {
                    if (!isSearchVisible) {
                        IconButton(onClick = { isSearchVisible = true }) {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "Search"
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { refreshBuses() },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(
                    imageVector = Icons.Default.DirectionsBus,
                    contentDescription = "Refresh"
                )
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = MaterialTheme.colorScheme.primary
                )
            } else if (filteredBuses.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "No buses found",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "Try adjusting your search",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.outline
                    )
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredBuses, key = { it.id }) { bus ->
                        BusItem(
                            bus = bus,
                            onClick = { onBusClick(bus.id) }
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SearchBar(
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    onSearchDone: () -> Unit,
    onClearClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = searchQuery,
        onValueChange = onSearchQueryChange,
        modifier = modifier
            .height(40.dp)
            .clip(CircleShape),
        placeholder = { Text("Search buses...") },
        singleLine = true,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.surface,
            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
            unfocusedIndicatorColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            cursorColor = MaterialTheme.colorScheme.primary
        ),
        trailingIcon = {
            if (searchQuery.isNotEmpty()) {
                IconButton(onClick = onClearClick) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Clear search",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        },
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
        keyboardActions = KeyboardActions(
            onDone = { onSearchDone() }
        )
    )
}

private val sampleBuses = listOf(
    BusInfo(
        id = "1",
        route = "Route 1 - Downtown",
        destination = "Main Campus",
        time = "5 mins",
        extra = "10 mins",
        color = Color(0xFF6200EE),
        capacity = 40,
        passengers = 32,
        status = BusStatus.ON_TIME,
        latitude = 28.6139,
        longitude = 77.2090
    ),
    BusInfo(
        id = "2",
        route = "Route 2 - City Center",
        destination = "Engineering Block",
        time = "3 mins",
        extra = "8 mins",
        color = Color(0xFF03DAC6),
        capacity = 40,
        passengers = 28,
        status = BusStatus.ON_TIME,
        latitude = 28.6189,
        longitude = 77.2150
    ),
    BusInfo(
        id = "3",
        route = "Route 3 - Surbaria",
        destination = "Science Block",
        time = "10 mins",
        extra = "15 mins",
        color = Color(0xFFFF4081),
        capacity = 40,
        passengers = 40,
        status = BusStatus.FULL,
        latitude = 28.6089,
        longitude = 77.2000
    ),
    BusInfo(
        id = "4",
        route = "Route 4 - Campus Loop",
        destination = "All Stops",
        time = "2 mins",
        extra = "12 mins",
        color = Color(0xFFFFA000),
        capacity = 30,
        passengers = 15,
        status = BusStatus.EARLY,
        latitude = 28.6250,
        longitude = 77.2180
    ),
    BusInfo(
        id = "5",
        route = "Route 5 - Express",
        destination = "Library",
        time = "7 mins",
        extra = "Delayed",
        color = Color(0xFF9C27B0),
        capacity = 25,
        passengers = 20,
        status = BusStatus.DELAYED,
        latitude = 28.6050,
        longitude = 77.1950
    )
)

@Composable
fun BusItem(bus: BusInfo, onClick: () -> Unit = {}) {
    val statusColor = when (bus.status) {
        BusStatus.ON_TIME -> Color(0xFF4CAF50)
        BusStatus.DELAYED -> Color(0xFFF44336)
        BusStatus.EARLY -> Color(0xFF2196F3)
        BusStatus.FULL -> Color(0xFF9E9E9E)
    }
    
    val statusText = when (bus.status) {
        BusStatus.ON_TIME -> "On Time"
        BusStatus.DELAYED -> "Delayed"
        BusStatus.EARLY -> "Early"
        BusStatus.FULL -> "Full"
    }
    
    val progress = (bus.passengers.toFloat() / bus.capacity).coerceIn(0f, 1f)
    
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 1.dp, shape = RoundedCornerShape(12.dp)),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Header with route and status
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = bus.route,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                
                Box(
                    modifier = Modifier
                        .background(
                            color = statusColor.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = statusText,
                        color = statusColor,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // destination and time
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.DirectionsBus,
                    contentDescription = null,
                    tint = bus.color,
                    modifier = Modifier.size(20.dp)
                )
                
                Spacer(modifier = Modifier.width(8.dp))
                
                Text(
                    text = bus.destination,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                
                Text(
                    text = bus.time,
                    style = MaterialTheme.typography.titleMedium,
                    color = bus.color,
                    fontWeight = FontWeight.Bold
                )
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Capacity bar
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Capacity",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.outline
                    )
                    Text(
                        text = "${bus.passengers}/${bus.capacity}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.outline,
                        fontWeight = FontWeight.Medium
                    )
                }
                
                Spacer(modifier = Modifier.height(4.dp))
                
                // Progress bar
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .background(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(4.dp)
                        )
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(progress)
                            .fillMaxHeight()
                            .background(
                                color = bus.color,
                                shape = RoundedCornerShape(4.dp)
                            )
                    )
                }
            }
            
            // Next bus info
            if (bus.extra.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Next: ${bus.extra}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.outline
                )
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun PreviewBusListScreen() {
    MaterialTheme {
        BusListScreen()
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewBusItem() {
    MaterialTheme {
        BusItem(
            bus = sampleBuses[0],
            onClick = {}
        )
    }
}
