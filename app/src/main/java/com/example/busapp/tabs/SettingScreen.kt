package com.example.busapp.tabs

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.busapp.R
import com.example.busapp.tabs.SecondSettingsCard
import com.example.busapp.tabs.SimpleSettingsCard


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingScreen(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    onPasswordClick: () -> Unit = {},
    onNotificationsClick: () -> Unit = {},
    onSupportClick: () -> Unit = {},
    onReportClick: () -> Unit = {},
    onAboutClick: () -> Unit = {},
    onLanguageClick: () -> Unit = {},
    onDarkModeToggle: (Boolean) -> Unit = {}
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Settings",
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            )
        }) { innerPadding ->

        LazyColumn(
            modifier = modifier.padding(innerPadding),
            contentPadding = PaddingValues(12.dp),
        ) {
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.LightGray),
                    elevation = CardDefaults.cardElevation(6.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.Start
                    ) {
                        // Profile Image
                        Image(
                            painter = painterResource(id = R.drawable.ic_launcher_background), // replace with your image
                            contentDescription = "Profile Picture",
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CircleShape) // circular profile photo
                        )

                        Spacer(modifier = Modifier.width(16.dp))

                        // Name & Details
                        Column {
                            Text(
                                text = "John Doe",
                                style = MaterialTheme.typography.titleMedium,
                                fontSize = 20.sp
                            )
                            Text(
                                text = "Android Developer",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.Gray
                            )
                        }
                    }
                }
            }
            item {
                Text(
                    "Other Setting",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                )
            }
            item {
                SimpleSettingsCard(
                    onProfileClick = onProfileClick,
                    onPasswordClick = onPasswordClick,
                    onNotificationsClick = onNotificationsClick,
                    onDarkModeToggle = onDarkModeToggle
                )
            }
            item {
                SecondSettingsCard(
                    onSupportClick = onSupportClick,
                    onReportClick = onReportClick,
                    onAboutClick = onAboutClick,
                    onLanguageClick = onLanguageClick
                )
            }
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .height(50.dp)
                        .clip(shape = RoundedCornerShape(12.dp)),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "Log Out",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}


@Preview(showSystemUi = true)
@Composable
fun PreviewSettingScreen() {
    SettingScreen()
}