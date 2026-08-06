package com.aha.healthassistant.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.aha.healthassistant.ui.components.SecondaryButton
import com.aha.healthassistant.ui.theme.AHAHealthAssistantTheme
import com.aha.healthassistant.ui.theme.EmergencyRed
import com.aha.healthassistant.ui.theme.LightBackground
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun EmergencyScreen(onBack: () -> Unit) {
    var state by remember { mutableStateOf(EmergencyState.IDLE) }
    var progress by remember { mutableStateOf(0f) }
    val scope = rememberCoroutineScope()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = if (state == EmergencyState.CONFIRMED) EmergencyRed else LightBackground
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (state == EmergencyState.CONFIRMED) {
                Text(
                    text = "🚨",
                    fontSize = 100.sp
                )
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "ส่งสัญญาณฉุกเฉินแล้ว!",
                    style = MaterialTheme.typography.headlineLarge.copy(fontSize = 48.sp, color = Color.White, fontWeight = FontWeight.Bold),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "กำลังส่งพิกัด GPS\nและโทรหาผู้ติดต่อฉุกเฉิน",
                    style = MaterialTheme.typography.bodyLarge.copy(fontSize = 24.sp, color = Color.White),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(64.dp))
                Button(
                    onClick = { state = EmergencyState.IDLE },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = EmergencyRed),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(24.dp),
                    modifier = Modifier.height(80.dp).fillMaxWidth()
                ) {
                    Text("ยกเลิก", fontSize = 28.sp, fontWeight = FontWeight.Bold)
                }
            } else {
                Text(
                    text = "ต้องการความช่วยเหลือ?",
                    style = MaterialTheme.typography.headlineLarge.copy(fontSize = 36.sp, fontWeight = FontWeight.Bold),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "กดค้างที่ปุ่ม SOS 2 วินาที\nเพื่อแจ้งเหตุทันที",
                    style = MaterialTheme.typography.bodyLarge.copy(fontSize = 24.sp, color = Color.Gray),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(80.dp))

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(300.dp)
                        .pointerInput(Unit) {
                            detectTapGestures(
                                onPress = {
                                    val job = scope.launch {
                                        state = EmergencyState.PRESSING
                                        val startTime = System.currentTimeMillis()
                                        while (System.currentTimeMillis() - startTime < 2000) {
                                            progress = (System.currentTimeMillis() - startTime) / 2000f
                                            delay(16)
                                        }
                                        progress = 1f
                                        state = EmergencyState.CONFIRMED
                                    }
                                    tryAwaitRelease()
                                    job.cancel()
                                    if (state != EmergencyState.CONFIRMED) {
                                        state = EmergencyState.IDLE
                                        progress = 0f
                                    }
                                }
                            )
                        }
                ) {
                    // Outer pulsing effect or glow could be added here
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        drawCircle(
                            color = EmergencyRed.copy(alpha = 0.1f),
                            radius = size.minDimension / 2
                        )
                        drawCircle(
                            color = Color.LightGray.copy(alpha = 0.3f),
                            style = Stroke(width = 24.dp.toPx())
                        )
                        drawArc(
                            color = EmergencyRed,
                            startAngle = -90f,
                            sweepAngle = 360f * progress,
                            useCenter = false,
                            style = Stroke(width = 24.dp.toPx(), cap = StrokeCap.Round)
                        )
                    }
                    
                    Surface(
                        shape = androidx.compose.foundation.shape.CircleShape,
                        color = EmergencyRed,
                        modifier = Modifier.size(240.dp),
                        shadowElevation = 12.dp
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "SOS",
                                fontSize = 80.sp,
                                fontWeight = FontWeight.Black,
                                color = Color.White
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.weight(1f))
                
                SecondaryButton(text = "⬅️ กลับ", onClick = onBack)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EmergencyScreenPreview() {
    AHAHealthAssistantTheme {
        EmergencyScreen(onBack = {})
    }
}

enum class EmergencyState {
    IDLE, PRESSING, CONFIRMED
}
