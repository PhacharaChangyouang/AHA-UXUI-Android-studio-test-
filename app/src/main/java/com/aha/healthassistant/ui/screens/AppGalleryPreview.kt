package com.aha.healthassistant.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aha.healthassistant.ui.theme.AHAHealthAssistantTheme

@Composable
fun ScreenContainer(title: String, content: @Composable () -> Unit) {
    Column(
        modifier = Modifier
            .width(360.dp)
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge.copy(fontSize = 20.sp),
            color = Color.DarkGray,
            modifier = Modifier.padding(start = 8.dp)
        )
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(640.dp),
            shadowElevation = 4.dp,
            shape = MaterialTheme.shapes.medium
        ) {
            content()
        }
    }
}

@Preview(showBackground = true, widthDp = 1800, heightDp = 800)
@Composable
fun AppGalleryPreview() {
    AHAHealthAssistantTheme {
        Surface(color = Color(0xFFEEEEEE)) {
            LazyRow(
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    ScreenContainer("1. Login Screen") {
                        CaregiverLoginScreen(onLogin = {})
                    }
                }
                item {
                    ScreenContainer("2. Registration (Phone)") {
                        PhoneInputScreen(onNext = {})
                    }
                }
                item {
                    ScreenContainer("3. Elderly Home") {
                        ElderlyHomeScreen(
                            onVoiceAssistant = {},
                            onTodaySchedule = {},
                            onEmergency = {},
                            onSettings = {}
                        )
                    }
                }
                item {
                    ScreenContainer("4. Medication Manage") {
                        MedicationManageScreen(onAddMedication = {})
                    }
                }
                item {
                    ScreenContainer("5. Emergency SOS") {
                        EmergencyScreen(onBack = {})
                    }
                }
            }
        }
    }
}
