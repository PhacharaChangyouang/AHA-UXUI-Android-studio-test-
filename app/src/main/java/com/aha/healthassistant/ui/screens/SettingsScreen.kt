package com.aha.healthassistant.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aha.healthassistant.ui.components.SecondaryButton
import com.aha.healthassistant.ui.components.SectionTitle
import com.aha.healthassistant.ui.theme.LightBackground

@Composable
fun SettingsScreen(onBack: () -> Unit) {
    Surface(modifier = Modifier.fillMaxSize(), color = LightBackground) {
        Column(modifier = Modifier.padding(24.dp)) {
            SectionTitle("การตั้งค่า")

            Spacer(modifier = Modifier.height(32.dp))

            SettingsItem("ข้อมูลโปรไฟล์", "👵")
            SettingsItem("ภาษาของแอป", "🇹🇭")
            SettingsItem("นโยบายความเป็นส่วนตัว", "⚖️")
            SettingsItem("ช่วยเหลือและแนะนำ", "❓")
            
            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth().height(64.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Color.Red),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color.Red),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp)
            ) {
                Text("ออกจากระบบ", fontWeight = FontWeight.Bold, fontSize = 20.sp)
            }

            Spacer(modifier = Modifier.height(16.dp))
            
            SecondaryButton(text = "กลับ", onClick = onBack)
        }
    }
}

@Composable
fun SettingsItem(title: String, icon: String) {
    Surface(
        onClick = { },
        color = Color.White,
        shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
    ) {
        Row(modifier = Modifier.padding(20.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(text = title, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Text(text = icon, fontSize = 20.sp)
        }
    }
}
