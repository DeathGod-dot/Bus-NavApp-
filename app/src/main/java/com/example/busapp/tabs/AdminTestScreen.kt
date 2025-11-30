package com.example.busapp.tabs

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.busapp.data.FirebaseBusManager
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminTestScreen(
    onBackClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val firebaseManager = remember { FirebaseBusManager() }
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    var isSimulating by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Firebase Test Controls",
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
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Info Card
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "⚠️ Test Controls",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Use these controls to test Firebase real-time updates. Make sure Firebase Realtime Database is enabled in Firebase Console.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }

            // Add Sample Buses
            Card {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "1. Add Sample Buses",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Adds 3 sample buses to Firebase database",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = {
                            scope.launch {
                                firebaseManager.addSampleBuses()
                                snackbarHostState.showSnackbar("✅ Sample buses added to Firebase!")
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Add Sample Buses")
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = {
                            scope.launch {
                                // 5 checkpoint locations
                                val checkpoints = listOf(
                                    28.6139 to 77.2090, // Main Gate
                                    28.6180 to 77.2120, // North Station
                                    28.6100 to 77.2050, // City Center
                                    28.6150 to 77.2150, // East Terminal
                                    28.6120 to 77.2020  // West Hub
                                )
                                firebaseManager.addBusesAtCheckpoints(checkpoints)
                                snackbarHostState.showSnackbar("✅ 5 buses added at checkpoints!")
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Add Buses at Checkpoints")
                    }
                }
            }

            // Simulate Movement
            Card {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "2. Simulate Bus Movement",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Moves BUS001 continuously to test real-time updates",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    if (isSimulating) {
                        Button(
                            onClick = { isSimulating = false },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.error
                            )
                        ) {
                            Text("Stop Simulation")
                        }
                    } else {
                        Button(
                            onClick = {
                                isSimulating = true
                                scope.launch {
                                    while (isSimulating) {
                                        firebaseManager.simulateBusMovement("BUS001")
                                        delay(3000) // Update every 3 seconds
                                    }
                                }
                                scope.launch {
                                    snackbarHostState.showSnackbar("🚌 Simulating BUS001 movement...")
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Start Simulation")
                        }
                    }
                }
            }

            // Individual Bus Controls
            Card {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "3. Move Individual Buses",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Move a specific bus slightly",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    listOf("BUS001", "BUS002", "BUS003").forEach { busId ->
                        OutlinedButton(
                            onClick = {
                                scope.launch {
                                    firebaseManager.simulateBusMovement(busId)
                                    snackbarHostState.showSnackbar("Moved $busId")
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Move $busId")
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }

            // Clear All
            Card {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "4. Clear All Buses",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.error
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Removes all buses from Firebase",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedButton(
                        onClick = {
                            scope.launch {
                                firebaseManager.clearAllBuses()
                                snackbarHostState.showSnackbar("🗑️ All buses cleared")
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = MaterialTheme.colorScheme.error
                        )
                    ) {
                        Text("Clear All Buses")
                    }
                }
            }

            // Instructions
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "💡 How to Test",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "1. Add sample buses\n" +
                                "2. Go to Map screen\n" +
                                "3. Come back and start simulation\n" +
                                "4. Watch buses move in real-time!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                }
            }
        }
    }

    // Stop simulation when leaving screen
    DisposableEffect(Unit) {
        onDispose {
            isSimulating = false
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun PreviewAdminTestScreen() {
    MaterialTheme {
        AdminTestScreen()
    }
}
