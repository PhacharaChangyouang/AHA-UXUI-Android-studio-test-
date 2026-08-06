package com.aha.healthassistant.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.aha.healthassistant.ui.components.LargePrimaryButton
import com.aha.healthassistant.ui.components.SecondaryButton
import com.aha.healthassistant.ui.components.SectionTitle
import com.aha.healthassistant.ui.theme.LightBackground

@Composable
fun LinkElderlyScreen(onBack: () -> Unit) {
    var phone by remember { mutableStateOf("") }

    Surface(modifier = Modifier.fillMaxSize(), color = LightBackground) {
        Column(modifier = Modifier.padding(24.dp)) {
            SectionTitle("เชื่อมต่อผู้สูงอายุ")
            Text(
                text = "กรอกเบอร์โทรศัพท์ของผู้สูงอายุที่คุณต้องการดูแล\nระบบจะส่งคำขอไปเพื่อยืนยัน",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(48.dp))

            OutlinedTextField(
                value = phone,
                onValueChange = { phone = it },
                label = { Text("เบอร์โทรศัพท์ผู้สูงอายุ") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.weight(1f))

            LargePrimaryButton(text = "ส่งคำขอเชื่อมต่อ", onClick = onBack)
            
            Spacer(modifier = Modifier.height(16.dp))
            
            SecondaryButton(text = "ยกเลิก", onClick = onBack)
        }
    }
}
