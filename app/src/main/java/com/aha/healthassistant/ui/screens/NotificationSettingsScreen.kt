package com.aha.healthassistant.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.aha.healthassistant.ui.components.SecondaryButton
import com.aha.healthassistant.ui.components.SectionTitle
import com.aha.healthassistant.ui.theme.LightBackground
import com.aha.healthassistant.ui.theme.PrimaryBlue

@Composable
fun NotificationSettingsScreen(onBack: () -> Unit) {
    Surface(modifier = Modifier.fillMaxSize(), color = LightBackground) {
        Column(modifier = Modifier.padding(24.dp)) {
            SectionTitle("การแจ้งเตือน")

            Spacer(modifier = Modifier.height(24.dp))

            NotificationToggle("เมื่อพลาดยา", true)
            NotificationToggle("ก่อนถึงเวลานัด 30 นาที", true)
            NotificationToggle("สัญญาณฉุกเฉิน (SOS)", true, isMandatory = true)
            NotificationToggle("สรุปผลรายสัปดาห์", false)

            Spacer(modifier = Modifier.weight(1f))

            SecondaryButton(text = "บันทึกและกลับ", onClick = onBack)
        }
    }
}

@Composable
fun NotificationToggle(title: String, initialValue: Boolean, isMandatory: Boolean = false) {
    var checked by remember { mutableStateOf(initialValue) }
    
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(text = title, fontWeight = FontWeight.Bold)
            if (isMandatory) {
                Text(text = "บังคับเปิดเพื่อความปลอดภัย", color = PrimaryBlue, style = MaterialTheme.typography.bodySmall)
            }
        }
        Switch(
            checked = checked,
            onCheckedChange = { if (!isMandatory) checked = it },
            enabled = !isMandatory,
            colors = SwitchDefaults.colors(checkedThumbColor = PrimaryBlue, checkedTrackColor = PrimaryBlue.copy(alpha = 0.5f))
        )
    }
}
