package com.aha.healthassistant.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aha.healthassistant.ui.components.LargePrimaryButton
import com.aha.healthassistant.ui.theme.LightBackground
import com.aha.healthassistant.ui.theme.PrimaryBlue
import com.aha.healthassistant.ui.theme.SecondaryTeal
import kotlinx.coroutines.delay

@Composable
fun VoiceListeningScreen(onComplete: () -> Unit) {
    var state by remember { mutableStateOf(VoiceState.LISTENING) }
    var transcript by remember { mutableStateOf("") }

    val infiniteTransition = rememberInfiniteTransition()
    val pulse by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        )
    )

    LaunchedEffect(state) {
        if (state == VoiceState.LISTENING) {
            delay(3000)
            state = VoiceState.PROCESSING
        } else if (state == VoiceState.PROCESSING) {
            delay(2000)
            transcript = "เตือนกินยา 8 โมงเช้า"
            state = VoiceState.CONFIRMING
        }
    }

    Surface(modifier = Modifier.fillMaxSize(), color = LightBackground) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = when (state) {
                    VoiceState.LISTENING -> "กำลังฟัง..."
                    VoiceState.PROCESSING -> "กำลังประมวลผล..."
                    VoiceState.CONFIRMING -> "ยืนยันคำสั่ง"
                },
                style = MaterialTheme.typography.headlineLarge.copy(fontSize = 40.sp, fontWeight = FontWeight.Bold),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(64.dp))

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(200.dp)
            ) {
                if (state == VoiceState.LISTENING) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .scale(pulse)
                            .background(PrimaryBlue.copy(alpha = 0.2f), CircleShape)
                    )
                }
                
                Surface(
                    shape = CircleShape,
                    color = when(state) {
                        VoiceState.CONFIRMING -> SecondaryTeal
                        else -> PrimaryBlue
                    },
                    modifier = Modifier.size(120.dp),
                    shadowElevation = 8.dp
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = when(state) {
                                VoiceState.CONFIRMING -> "✓"
                                else -> "🎙️"
                            },
                            fontSize = 64.sp,
                            color = Color.White
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(64.dp))

            if (state == VoiceState.CONFIRMING) {
                Surface(
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(24.dp),
                    color = Color.White,
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    shadowElevation = 2.dp
                ) {
                    Text(
                        text = "\"$transcript\"",
                        style = MaterialTheme.typography.displaySmall.copy(fontSize = 32.sp),
                        modifier = Modifier.padding(32.dp),
                        textAlign = TextAlign.Center
                    )
                }
                
                Spacer(modifier = Modifier.height(48.dp))
                
                LargePrimaryButton(text = "ยืนยันการบันทึก", onClick = onComplete)
                
                Spacer(modifier = Modifier.height(16.dp))
                
                TextButton(onClick = { state = VoiceState.LISTENING }) {
                    Text("พูดใหม่อีกครั้ง", fontSize = 24.sp, color = PrimaryBlue, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

enum class VoiceState {
    LISTENING, PROCESSING, CONFIRMING
}
