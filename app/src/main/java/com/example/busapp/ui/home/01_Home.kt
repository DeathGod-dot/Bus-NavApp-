package com.example.busapp.ui.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.busapp.tabs.AboutUsScreen
import com.example.busapp.tabs.AdminTestScreen
import com.example.busapp.tabs.BusListScreen
import com.example.busapp.tabs.LanguageScreen
import com.example.busapp.tabs.MapScreen
import com.example.busapp.tabs.NotificationsScreen
import com.example.busapp.tabs.PasswordScreen
import com.example.busapp.tabs.ProfileDetailsScreen
import com.example.busapp.tabs.ReportProblemScreen
import com.example.busapp.tabs.RoutesScreen
import com.example.busapp.tabs.ScheduleScreen
import com.example.busapp.tabs.SettingScreen
import com.example.busapp.tabs.SupportScreen
import com.example.busapp.ui.theme.BusAppTheme
import com.example.tutorial.tabs.HomeScreen

enum class Screen {
    HOME, BUS_LIST, SETTINGS, PROFILE, PASSWORD, NOTIFICATIONS, SUPPORT, REPORT, ABOUT, LANGUAGE, MAP, SCHEDULE, ROUTES, ADMIN_TEST
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomAppbarScreenExample() {

    var selectedTab by remember { mutableIntStateOf(0) }
    var currentScreen by remember { mutableStateOf(Screen.HOME) }
    var isDarkMode by remember { mutableStateOf(false) }
    var mapFocusLat by remember { mutableStateOf<Double?>(null) }
    var mapFocusLng by remember { mutableStateOf<Double?>(null) }
    BusAppTheme(darkTheme = isDarkMode) {
        Column {
            Box(Modifier.weight(1f)) {
                when (currentScreen) {
                    Screen.HOME -> {
                        selectedTab = 0
                        HomeScreen(
                            onLiveTrackingClick = { 
                                mapFocusLat = null
                                mapFocusLng = null
                                currentScreen = Screen.MAP 
                            },
                            onScheduleClick = { currentScreen = Screen.SCHEDULE },
                            onRoutesClick = { currentScreen = Screen.ROUTES },
                            onAdminTestClick = { currentScreen = Screen.ADMIN_TEST }
                        )
                    }
                    Screen.BUS_LIST -> {
                        selectedTab = 1
                        BusListScreen(
                            onBackClick = { currentScreen = Screen.HOME },
                            onBusClick = { busId ->
                                // Get bus location from BusListScreen sample data
                                val busLocations = mapOf(
                                    "1" to Pair(28.6139, 77.2090),
                                    "2" to Pair(28.6189, 77.2150),
                                    "3" to Pair(28.6089, 77.2000),
                                    "4" to Pair(28.6250, 77.2180),
                                    "5" to Pair(28.6050, 77.1950)
                                )
                                busLocations[busId]?.let { (lat, lng) ->
                                    mapFocusLat = lat
                                    mapFocusLng = lng
                                    currentScreen = Screen.MAP
                                }
                            }
                        )
                    }
                    Screen.SETTINGS -> {
                        selectedTab = 2
                        SettingScreen(
                            onBackClick = { currentScreen = Screen.HOME },
                            onProfileClick = { currentScreen = Screen.PROFILE },
                            onPasswordClick = { currentScreen = Screen.PASSWORD },
                            onNotificationsClick = { currentScreen = Screen.NOTIFICATIONS },
                            onSupportClick = { currentScreen = Screen.SUPPORT },
                            onReportClick = { currentScreen = Screen.REPORT },
                            onAboutClick = { currentScreen = Screen.ABOUT },
                            onLanguageClick = { currentScreen = Screen.LANGUAGE },
                            onDarkModeToggle = { isDarkMode = it }
                        )
                    }
                    Screen.PROFILE -> {
                        ProfileDetailsScreen(
                            onBackClick = { currentScreen = Screen.SETTINGS }
                        )
                    }
                    Screen.PASSWORD -> {
                        PasswordScreen(
                            onBackClick = { currentScreen = Screen.SETTINGS }
                        )
                    }
                    Screen.NOTIFICATIONS -> {
                        NotificationsScreen(
                            onBackClick = { currentScreen = Screen.SETTINGS }
                        )
                    }
                    Screen.SUPPORT -> {
                        SupportScreen(
                            onBackClick = { currentScreen = Screen.SETTINGS }
                        )
                    }
                    Screen.REPORT -> {
                        ReportProblemScreen(
                            onBackClick = { currentScreen = Screen.SETTINGS }
                        )
                    }
                    Screen.ABOUT -> {
                        AboutUsScreen(
                            onBackClick = { currentScreen = Screen.SETTINGS }
                        )
                    }
                    Screen.LANGUAGE -> {
                        LanguageScreen(
                            onBackClick = { currentScreen = Screen.SETTINGS }
                        )
                    }
                    Screen.MAP -> {
                        MapScreen(
                            onBackClick = { currentScreen = Screen.HOME },
                            focusLatitude = mapFocusLat,
                            focusLongitude = mapFocusLng
                        )
                    }
                    Screen.SCHEDULE -> {
                        ScheduleScreen(
                            onBackClick = { currentScreen = Screen.HOME }
                        )
                    }
                    Screen.ROUTES -> {
                        RoutesScreen(
                            onBackClick = { currentScreen = Screen.HOME },
                            onRouteClick = { routeId, lat, lng ->
                                mapFocusLat = lat
                                mapFocusLng = lng
                                currentScreen = Screen.MAP
                            }
                        )
                    }
                    Screen.ADMIN_TEST -> {
                        AdminTestScreen(
                            onBackClick = { currentScreen = Screen.HOME }
                        )
                    }
                }
            }

            NavigationBar {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { 
                        selectedTab = 0
                        currentScreen = Screen.HOME
                    },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { 
                        selectedTab = 1
                        currentScreen = Screen.BUS_LIST
                    },
                    icon = { Icon(Icons.Default.DirectionsBus, contentDescription = "Buses") },
                    label = { Text("Buses") }
                )
                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { 
                        selectedTab = 2
                        currentScreen = Screen.SETTINGS
                    },
                    icon = { Icon(Icons.Default.Settings, contentDescription = "Settings") },
                    label = { Text("Settings") }
                )
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun PreviewBottomAppbarScreen() {
    BottomAppbarScreenExample()
}