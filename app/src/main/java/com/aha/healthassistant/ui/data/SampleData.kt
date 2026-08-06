package com.aha.healthassistant.ui.data

import androidx.compose.ui.graphics.Color

object SampleData {
    val elderlyUser = ElderlyUser(
        name = "คุณยายสมหมาย",
        nextAppointment = "ตรวจสุขภาพ 10:30",
        medications = listOf(
            Medication("กล่องละ 1 เม็ด", "พาราเซตามอล", "08:00", "ยังไม่ถึงเวลา"),
            Medication("1 เม็ด หลังอาหาร", "วิตามินซี", "12:00", "ยืนยันแล้ว"),
            Medication("2 เม็ด ก่อนนอน", "ยานอนหลับ", "20:00", "พลาด")
        )
    )

    val caregiverUser = CaregiverUser(
        name = "น้องอ้อม",
        managedElders = listOf(
            ManagedElderly("คุณยายสมหมาย", "3/5 ยาแล้ว", "นัด 10:30"),
            ManagedElderly("คุณตาเอก", "2/4 ยาแล้ว", "นัด 15:00")
        ),
        reminders = listOf(
            ReminderItem("ตรวจความดัน", "14:00"),
            ReminderItem("นัดกายภาพ", "16:30")
        )
    )
}

data class Medication(val dosage: String, val name: String, val time: String, val status: String)
data class ElderlyUser(val name: String, val nextAppointment: String, val medications: List<Medication>)
data class ManagedElderly(val name: String, val progress: String, val nextAppointment: String)

data class CaregiverUser(val name: String, val managedElders: List<ManagedElderly>, val reminders: List<ReminderItem>)
data class ReminderItem(val title: String, val time: String)
