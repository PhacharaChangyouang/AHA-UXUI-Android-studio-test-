package com.aha.healthassistant.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.aha.healthassistant.ui.components.SectionTitle
import com.aha.healthassistant.ui.components.LargePrimaryButton
import com.aha.healthassistant.ui.theme.AHAHealthAssistantTheme
import com.aha.healthassistant.ui.theme.LightBackground

@Composable
fun SplashConsentScreen(onAccept: () -> Unit) {
    Surface(modifier = Modifier.fillMaxSize(), color = LightBackground) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(top = 48.dp)
            ) {
                SectionTitle("AHA", modifier = Modifier.padding(bottom = 8.dp))
                Text(
                    text = "AI Health Assistant",
                    style = MaterialTheme.typography.displayMedium,
                    color = com.aha.healthassistant.ui.theme.PrimaryBlue
                )
                
                Spacer(modifier = Modifier.height(32.dp))
                
                Text(
                    text = "ผู้ช่วยสุขภาพสำหรับคุณ\nเตือนยา นัดหมาย\nและช่วยเหลือฉุกเฉิน",
                    style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 40.sp),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 16.dp)
                )
            }

            LargePrimaryButton(
                text = "ยอมรับและเริ่มใช้งาน",
                onClick = onAccept,
                modifier = Modifier.padding(bottom = 32.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SplashConsentScreenPreview() {
    AHAHealthAssistantTheme {
        SplashConsentScreen(onAccept = {})
    }
}
