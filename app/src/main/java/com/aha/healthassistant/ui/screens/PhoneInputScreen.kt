package com.aha.healthassistant.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
fun PhoneInputScreen(onNext: () -> Unit) {
    var phoneNumber by remember { mutableStateOf("") }

    Surface(modifier = Modifier.fillMaxSize(), color = LightBackground) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SectionTitle("กรอกเบอร์โทรศัพท์")
            Text(
                text = "เราจะส่งรหัสยืนยันให้ทาง SMS",
                style = MaterialTheme.typography.bodyLarge.copy(fontSize = 20.sp),
                color = Color.Gray,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(48.dp))

            Text(
                text = phoneNumber.ifEmpty { "0XX-XXX-XXXX" },
                style = MaterialTheme.typography.displayMedium.copy(
                    fontSize = 40.sp,
                    color = if (phoneNumber.isEmpty()) Color.LightGray else DarkText
                ),
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White, RoundedCornerShape(16.dp))
                    .padding(vertical = 24.dp)
            )

            Spacer(modifier = Modifier.weight(1f))

            Numpad(onNumberClick = { num ->
                if (phoneNumber.length < 10) phoneNumber += num
            }, onDelete = {
                if (phoneNumber.isNotEmpty()) phoneNumber = phoneNumber.dropLast(1)
            })

            Spacer(modifier = Modifier.height(32.dp))

            LargePrimaryButton(
                text = "ถัดไป",
                onClick = {
                    // TODO: connect to POST /auth/login
                    onNext()
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
