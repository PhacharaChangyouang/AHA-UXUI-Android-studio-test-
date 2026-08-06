package com.aha.healthassistant.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aha.healthassistant.ui.components.ElderlyCard
import com.aha.healthassistant.ui.components.SecondaryButton
import com.aha.healthassistant.ui.components.SectionTitle
import com.aha.healthassistant.ui.data.SampleData
import com.aha.healthassistant.ui.theme.*

@Composable
fun TodayScheduleScreen(onBack: () -> Unit) {
    Surface(modifier = Modifier.fillMaxSize(), color = LightBackground) {
        Column(modifier = Modifier.padding(24.dp)) {
            SectionTitle("นัดหมายของฉันวันนี้")
            
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(SampleData.elderlyUser.medications) { med ->
                    ElderlyCard(
                        title = med.name,
                        subtitle = med.dosage,
                        status = med.status,
                        statusColor = when (med.status) {
                            "ยืนยันแล้ว" -> StatusSuccess
                            "พลาด" -> StatusMissed
                            else -> PrimaryBlue
                        }
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            SecondaryButton(text = "กลับหน้าหลัก", onClick = onBack)
        }
    }
}
