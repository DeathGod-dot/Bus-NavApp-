package com.example.busapp.tabs

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Report
import androidx.compose.material.icons.filled.Support
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun SecondSettingsCard(
    onSupportClick: () -> Unit = {},
    onReportClick: () -> Unit = {},
    onAboutClick: () -> Unit = {},
    onLanguageClick: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.elevatedCardElevation(4.dp)
    ) {
        Column {
            // Support
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSupportClick() }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Support, contentDescription = "Support")
                Spacer(modifier = Modifier.width(12.dp))
                Text("Support", modifier = Modifier.weight(1f))
                Icon(Icons.Default.KeyboardArrowRight, contentDescription = "KeyboardArrowRight")
            }
            HorizontalDivider()

            // Report a Problem
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onReportClick() }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Report, contentDescription = "Report")
                Spacer(modifier = Modifier.width(12.dp))
                Text("Report a Problem", modifier = Modifier.weight(1f))
                Icon(Icons.Default.KeyboardArrowRight, contentDescription = "KeyboardArrowRight")
            }
            HorizontalDivider()

            // About Us
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onAboutClick() }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Info, contentDescription = "Info")
                Spacer(modifier = Modifier.width(12.dp))
                Text("About Us", modifier = Modifier.weight(1f))
                Icon(Icons.Default.KeyboardArrowRight, contentDescription = "KeyBoardArrowRight")
            }
            HorizontalDivider()

            // Language
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onLanguageClick() }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Language, contentDescription = "Language")
                Spacer(modifier = Modifier.width(12.dp))
                Text("Language", modifier = Modifier.weight(1f))
                Icon(Icons.Default.KeyboardArrowRight, contentDescription = "KeyBoardArrowRight")
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun PreviewCarddBox() {
    SecondSettingsCard()
}