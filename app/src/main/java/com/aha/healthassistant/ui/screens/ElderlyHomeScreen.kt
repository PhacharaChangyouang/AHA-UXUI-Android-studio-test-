package com.aha.healthassistant.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.aha.healthassistant.ui.components.AppLogo
import com.aha.healthassistant.ui.components.LargePrimaryButton
import com.aha.healthassistant.ui.components.SecondaryButton
import com.aha.healthassistant.ui.components.EmergencyActionButton
import com.aha.healthassistant.ui.components.SectionTitle
import com.aha.healthassistant.ui.theme.AHAHealthAssistantTheme
import com.aha.healthassistant.ui.theme.LightBackground

@Composable
fun ElderlyHomeScreen(
    onVoiceAssistant: () -> Unit,
    onTodaySchedule: () -> Unit,
    onEmergency: () -> Unit,
    onSettings: () -> Unit
) {
    Surface(modifier = Modifier.fillMaxSize(), color = LightBackground) {
        Column(modifier = Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(24.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    SectionTitle("สวัสดี คุณยายสมหมาย")
                    Text(
                        text = "วันอังคารที่ 25 ก.พ.",
                        style = MaterialTheme.typography.bodyLarge.copy(fontSize = 24.sp),
                        color = androidx.compose.ui.graphics.Color.Gray
                    )
                }
                AppLogo(modifier = Modifier.size(70.dp))
            }
            
            Text(
                text = "เวลา 07:30 น.",
                style = MaterialTheme.typography.displayLarge.copy(fontSize = 48.sp, fontWeight = androidx.compose.ui.text.font.FontWeight.Black),
                modifier = Modifier.padding(vertical = 8.dp)
            )
            
            LargePrimaryButton(text = "🗣️ พูดกับผู้ช่วย", onClick = onVoiceAssistant)
            LargePrimaryButton(text = "📅 นัดของฉัน", onClick = onTodaySchedule)
            
            Spacer(modifier = Modifier.height(16.dp))
            
            EmergencyActionButton(text = "🆘 ปุ่มฉุกเฉิน", onClick = onEmergency)
            
            Spacer(modifier = Modifier.weight(1f))
            
            SecondaryButton(text = "⚙️ ตั้งค่า", onClick = onSettings)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ElderlyHomeScreenPreview() {
    AHAHealthAssistantTheme {
        ElderlyHomeScreen(
            onVoiceAssistant = {},
            onTodaySchedule = {},
            onEmergency = {},
            onSettings = {}
        )
    }
}
