package com.aha.healthassistant.ui.screens

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.assertIsDisplayed
import com.aha.healthassistant.ui.theme.AHAHealthAssistantTheme
import org.junit.Rule
import org.junit.Test

class SplashConsentScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun splashConsentScreen_displaysCorrectContent() {
        composeTestRule.setContent {
            AHAHealthAssistantTheme {
                SplashConsentScreen(onAccept = {})
            }
        }

        // Check if Title is displayed
        composeTestRule.onNodeWithText("AHA - AI Health Assistant").assertIsDisplayed()

        // Check if Description is displayed
        composeTestRule.onNodeWithText("ผู้ช่วยสุขภาพสำหรับผู้สูงอายุไทย\nเตือนยา นัดหมาย และปุ่มฉุกเฉิน").assertIsDisplayed()

        // Check if Button is displayed
        composeTestRule.onNodeWithText("ยอมรับและเริ่มใช้งาน").assertIsDisplayed()
    }

    @Test
    fun splashConsentScreen_buttonClick_triggersOnAccept() {
        var onAcceptCalled = false
        composeTestRule.setContent {
            AHAHealthAssistantTheme {
                SplashConsentScreen(onAccept = { onAcceptCalled = true })
            }
        }

        // Click the button
        composeTestRule.onNodeWithText("ยอมรับและเริ่มใช้งาน").performClick()

        // Assert that the callback was called
        assert(onAcceptCalled)
    }
}
