package com.aha.healthassistant.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.aha.healthassistant.ui.components.LargePrimaryButton
import com.aha.healthassistant.ui.components.SectionTitle
import com.aha.healthassistant.ui.theme.LightBackground

@Composable
fun AddMedicationScreen(onSave: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var dosage by remember { mutableStateOf("") }
    var time by remember { mutableStateOf("") }
    var frequency by remember { mutableStateOf("ทุกวัน") }

    Surface(modifier = Modifier.fillMaxSize(), color = LightBackground) {
        Column(modifier = Modifier.padding(24.dp)) {
            SectionTitle("เพิ่มรายการยาใหม่")

            Spacer(modifier = Modifier.height(32.dp))

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("ชื่อยา") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = dosage,
                onValueChange = { dosage = it },
                label = { Text("ขนาดรับประทาน (เช่น 1 เม็ด)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = time,
                onValueChange = { time = it },
                label = { Text("เวลา (เช่น 08:00)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = frequency,
                onValueChange = { frequency = it },
                label = { Text("ความถี่") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.weight(1f))

            LargePrimaryButton(text = "บันทึกรายการยา", onClick = onSave)
        }
    }
}
