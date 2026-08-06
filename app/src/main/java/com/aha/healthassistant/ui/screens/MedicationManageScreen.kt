package com.aha.healthassistant.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.aha.healthassistant.ui.components.SectionTitle
import com.aha.healthassistant.ui.components.ElderlyCard
import com.aha.healthassistant.ui.components.AppLogo
import com.aha.healthassistant.ui.data.SampleData
import com.aha.healthassistant.ui.theme.AHAHealthAssistantTheme
import com.aha.healthassistant.ui.theme.PrimaryBlue

@Composable
fun MedicationManageScreen(onAddMedication: () -> Unit) {
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Box(modifier = Modifier.fillMaxSize()) {
            Column(modifier = Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    SectionTitle("จัดการยา")
                    AppLogo(modifier = Modifier.size(60.dp))
                }

                LazyColumn(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(SampleData.elderlyUser.medications) { med ->
                        ElderlyCard(
                            title = med.name,
                            subtitle = med.dosage,
                            status = med.time,
                            statusColor = PrimaryBlue
                        )
                    }
                }
            }
            
            FloatingActionButton(
                onClick = onAddMedication,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(32.dp),
                containerColor = PrimaryBlue,
                contentColor = Color.White
            ) {
                // Using a simple Text as placeholder for icon if drawable not found, 
                // but let's try to use a generic one
                Text("+", style = MaterialTheme.typography.displaySmall)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MedicationManageScreenPreview() {
    AHAHealthAssistantTheme {
        MedicationManageScreen(onAddMedication = {})
    }
}
