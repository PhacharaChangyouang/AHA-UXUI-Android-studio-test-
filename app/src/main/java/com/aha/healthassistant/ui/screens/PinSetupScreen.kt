package com.aha.healthassistant.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aha.healthassistant.ui.components.LargePrimaryButton
import com.aha.healthassistant.ui.components.SectionTitle
import com.aha.healthassistant.ui.theme.LightBackground
import com.aha.healthassistant.ui.theme.PrimaryBlue
import com.aha.healthassistant.ui.theme.DarkText

@Composable
fun PinSetupScreen(onNext: () -> Unit) {
    var pin by remember { mutableStateOf("") }
    var isConfirmStage by remember { mutableStateOf(false) }

    Surface(modifier = Modifier.fillMaxSize(), color = LightBackground) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SectionTitle(if (!isConfirmStage) "ตั้งรหัส PIN 4 หลัก" else "ยืนยันรหัส PIN")
            Text(
                text = "ใช้สำหรับเข้าใช้งานในครั้งถัดไป",
                style = MaterialTheme.typography.bodyLarge.copy(fontSize = 20.sp),
                color = Color.Gray,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(64.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(4) { index ->
                    val filled = index < pin.length
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .background(
                                color = if (filled) PrimaryBlue else Color.Transparent,
                                shape = CircleShape
                            )
                            .border(2.dp, PrimaryBlue, CircleShape)
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Numpad(onNumberClick = { num ->
                if (pin.length < 4) {
                    pin += num
                    if (pin.length == 4) {
                        if (!isConfirmStage) {
                            // Move to confirm stage
                            isConfirmStage = true
                            pin = ""
                        } else {
                            // TODO: connect to POST /auth/set-pin
                            onNext()
                        }
                    }
                }
            }, onDelete = {
                if (pin.isNotEmpty()) pin = pin.dropLast(1)
            })

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}
