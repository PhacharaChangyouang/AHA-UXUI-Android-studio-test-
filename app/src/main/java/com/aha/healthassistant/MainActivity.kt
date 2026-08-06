package com.aha.healthassistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.aha.healthassistant.ui.theme.AHAHealthAssistantTheme
import com.aha.healthassistant.ui.main.AppNavGraph

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AHAHealthAssistantTheme {
                AppNavGraph()
            }
        }
    }
}
