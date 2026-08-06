package com.aha.healthassistant.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.aha.healthassistant.ui.components.AppLogo
import com.aha.healthassistant.ui.components.LargePrimaryButton
import com.aha.healthassistant.ui.components.SectionTitle
import com.aha.healthassistant.ui.theme.AHAHealthAssistantTheme
import com.aha.healthassistant.ui.theme.LightBackground
import com.aha.healthassistant.ui.theme.PrimaryBlue

@Composable
fun CaregiverLoginScreen(onLogin: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Surface(modifier = Modifier.fillMaxSize(), color = LightBackground) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            AppLogo(modifier = Modifier.size(140.dp))
            
            Spacer(modifier = Modifier.height(32.dp))

            SectionTitle("เข้าสู่ระบบผู้ดูแล")
            Text(
                text = "สำหรับลูกหลานหรือผู้ดูแลติดตาม",
                style = MaterialTheme.typography.bodyLarge.copy(fontSize = 20.sp),
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(48.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("อีเมลหรือเบอร์โทรศัพท์") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("รหัสผ่าน") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            LargePrimaryButton(
                text = "เข้าสู่ระบบ",
                onClick = onLogin
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextButton(onClick = { /* TODO: Go to Elderly Home directly for demo */ onLogin() }) {
                Text(
                    "เข้าใช้งานในโหมดผู้สูงอายุ",
                    color = PrimaryBlue,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CaregiverLoginScreenPreview() {
    AHAHealthAssistantTheme {
        CaregiverLoginScreen(onLogin = {})
    }
}
