package com.aha.healthassistant.ui.screens

import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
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
import com.aha.healthassistant.ui.components.Numpad
import com.aha.healthassistant.ui.components.SectionTitle
import com.aha.healthassistant.ui.theme.LightBackground
import com.aha.healthassistant.ui.theme.PrimaryBlue
import com.aha.healthassistant.ui.theme.DarkText

@Composable
fun OtpVerifyScreen(onNext: () -> Unit) {
    var otpCode by remember { mutableStateOf("") }
    var timer by remember { mutableStateOf(59) }
    val scrollState = rememberScrollState()

    // Auto-navigate when OTP is complete (6 digits)
    LaunchedEffect(otpCode) {
        if (otpCode.length == 6) {
            kotlinx.coroutines.delay(500) // Brief pause for user to see the last digit
            onNext()
        }
    }

    LaunchedEffect(Unit) {
        while (timer > 0) {
            kotlinx.coroutines.delay(1000)
            timer--
        }
    }

    Surface(modifier = Modifier.fillMaxSize(), color = LightBackground) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SectionTitle("ยืนยันรหัส OTP")
            Text(
                text = "รหัส 6 หลักส่งไปที่เบอร์ 08X-XXX-XXXX",
                style = MaterialTheme.typography.bodyLarge.copy(fontSize = 20.sp),
                color = Color.Gray,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                repeat(6) { index ->
                    val char = if (index < otpCode.length) otpCode[index].toString() else ""
                    OtpBox(char, modifier = Modifier.weight(1f))
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = if (timer > 0) "ส่งรหัสอีกครั้งใน 0:${timer.toString().padStart(2, '0')}" else "ส่งรหัสอีกครั้ง",
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontSize = 18.sp,
                    color = if (timer > 0) Color.Gray else PrimaryBlue,
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier.clickable(enabled = timer == 0) {
                    timer = 59
                }
            )

            Spacer(modifier = Modifier.height(32.dp))

            Numpad(onNumberClick = { num ->
                if (otpCode.length < 6) otpCode += num
            }, onDelete = {
                if (otpCode.isNotEmpty()) otpCode = otpCode.dropLast(1)
            })

            Spacer(modifier = Modifier.height(32.dp))

            LargePrimaryButton(
                text = "ยืนยัน",
                onClick = onNext,
                modifier = Modifier.fillMaxWidth()
            )
            
            // Extra spacer to ensure button is not cut off by navigation bar
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun OtpBox(char: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .height(64.dp)
            .background(Color.White, RoundedCornerShape(12.dp))
            .border(2.dp, if (char.isNotEmpty()) PrimaryBlue else Color.LightGray, RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = char,
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold,
                fontSize = 28.sp
            )
        )
    }
}
