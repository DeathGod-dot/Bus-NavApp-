package com.example.busapp.tabs

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun SimpleSettingsCard(
    onProfileClick: () -> Unit = {},
    onPasswordClick: () -> Unit = {},
    onNotificationsClick: () -> Unit = {},
    onDarkModeToggle: (Boolean) -> Unit = {}
) {
    var isDarkMode by remember { mutableStateOf(false) }
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.elevatedCardElevation(4.dp)
    ) {
        Column {
            // Profile Details
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onProfileClick() }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Person, contentDescription = "Person")
                Spacer(modifier = Modifier.width(12.dp))
                Text("Profile Details", modifier = Modifier.weight(1f))
                Icon(Icons.Default.KeyboardArrowRight, contentDescription = "KeyboardArrowRight")
            }
            HorizontalDivider()

            // Password
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onPasswordClick() }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Security, contentDescription = "Security")
                Spacer(modifier = Modifier.width(12.dp))
                Text("Password", modifier = Modifier.weight(1f))
                Icon(Icons.Default.KeyboardArrowRight, contentDescription = null)
            }
            HorizontalDivider()

            // Notifications
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onNotificationsClick() }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Notifications, contentDescription = "Notification")
                Spacer(modifier = Modifier.width(12.dp))
                Text("Notifications", modifier = Modifier.weight(1f))
                Icon(Icons.Default.KeyboardArrowRight, contentDescription = "KeyBoardArrowRight")
            }
            HorizontalDivider()

            // Dark Mode
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.NightsStay, contentDescription = null)
                Spacer(modifier = Modifier.width(12.dp))
                Text("Dark Mode", modifier = Modifier.weight(1f))
                Switch(
                    checked = isDarkMode,
                    onCheckedChange = { 
                        isDarkMode = it
                        onDarkModeToggle(it)
                    }
                )
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun PreviewCardBox() {
    SimpleSettingsCard()
}