package com.aha.healthassistant.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aha.healthassistant.ui.components.LargePrimaryButton
import com.aha.healthassistant.ui.components.SectionTitle
import com.aha.healthassistant.ui.data.SampleData
import com.aha.healthassistant.ui.theme.LightBackground
import com.aha.healthassistant.ui.theme.PrimaryBlue
import com.aha.healthassistant.ui.theme.DarkText

@Composable
fun CaregiverDashboardScreen(
    onManageMedication: () -> Unit,
    onLinkElderly: () -> Unit,
    onNotificationSettings: () -> Unit,
    onSettings: () -> Unit
) {
    Surface(modifier = Modifier.fillMaxSize(), color = LightBackground) {
        Column(modifier = Modifier.padding(24.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = "สวัสดี", style = MaterialTheme.typography.bodyLarge, color = Color.Gray)
                    Text(
                        text = SampleData.caregiverUser.name,
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
                    )
                }
                IconButton(onClick = onSettings) {
                    Text("⚙️", fontSize = 24.sp)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "สรุปการดูแลวันนี้",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(SampleData.caregiverUser.managedElders) { elder ->
                    ElderlyStatusCard(elder, onClick = onManageMedication)
                }

                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = onLinkElderly,
                        modifier = Modifier.fillMaxWidth().height(64.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = PrimaryBlue),
                        border = androidx.compose.foundation.BorderStroke(1.dp, PrimaryBlue),
                        shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp)
                    ) {
                        Text("+ เพิ่มการดูแลผู้สูงอายุ", fontWeight = FontWeight.Bold)
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(24.dp))
                    Text(
                        text = "นัดหมายที่กำลังจะถึง",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                    )
                }

                items(SampleData.caregiverUser.reminders) { reminder ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp)
                    ) {
                        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "🕒", fontSize = 20.sp)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(text = reminder.title, fontWeight = FontWeight.Bold)
                                Text(text = reminder.time, color = Color.Gray)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            
            LargePrimaryButton(text = "ตั้งค่าการแจ้งเตือน", onClick = onNotificationSettings)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ElderlyStatusCard(elder: com.aha.healthassistant.ui.data.ManagedElderly, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(48.dp).background(PrimaryBlue.copy(alpha = 0.1f), androidx.compose.foundation.shape.CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "👵", fontSize = 24.sp)
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(text = elder.name, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text(text = elder.progress, color = PrimaryBlue)
                }
            }
            Text(text = "👉", color = Color.Gray)
        }
    }
}
