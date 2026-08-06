package com.aha.healthassistant.ui.main

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.aha.healthassistant.ui.screens.*

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.SplashConsent.route) {
        composable(Screen.SplashConsent.route) {
            SplashConsentScreen(onAccept = { navController.navigate(Screen.PhoneInput.route) })
        }
        composable(Screen.PhoneInput.route) {
            PhoneInputScreen(onNext = { navController.navigate(Screen.OtpVerify.route) })
        }
        composable(Screen.OtpVerify.route) {
            OtpVerifyScreen(onNext = { navController.navigate(Screen.PinSetup.route) })
        }
        composable(Screen.PinSetup.route) {
            PinSetupScreen(onNext = { navController.navigate(Screen.CaregiverLogin.route) })
        }
        composable(Screen.CaregiverLogin.route) {
            CaregiverLoginScreen(onLogin = { navController.navigate(Screen.ElderlyHome.route) })
        }
        composable(Screen.ElderlyHome.route) {
            ElderlyHomeScreen(
                onVoiceAssistant = { navController.navigate(Screen.VoiceListening.route) },
                onTodaySchedule = { navController.navigate(Screen.TodaySchedule.route) },
                onEmergency = { navController.navigate(Screen.Emergency.route) },
                onSettings = { navController.navigate(Screen.Settings.route) }
            )
        }
        composable(Screen.VoiceListening.route) {
            VoiceListeningScreen(onComplete = { navController.navigate(Screen.ElderlyHome.route) })
        }
        composable(Screen.TodaySchedule.route) {
            TodayScheduleScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Emergency.route) {
            EmergencyScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.CaregiverDashboard.route) {
            CaregiverDashboardScreen(
                onManageMedication = { navController.navigate(Screen.MedicationManage.route) },
                onLinkElderly = { navController.navigate(Screen.LinkElderly.route) },
                onNotificationSettings = { navController.navigate(Screen.NotificationSettings.route) },
                onSettings = { navController.navigate(Screen.Settings.route) }
            )
        }
        composable(Screen.MedicationManage.route) {
            MedicationManageScreen(onAddMedication = { navController.navigate(Screen.AddMedication.route) })
        }
        composable(Screen.AddMedication.route) {
            AddMedicationScreen(onSave = { navController.popBackStack() })
        }
        composable(Screen.LinkElderly.route) {
            LinkElderlyScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.NotificationSettings.route) {
            NotificationSettingsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Settings.route) {
            SettingsScreen(onBack = { navController.popBackStack() })
        }
    }
}

sealed class Screen(val route: String) {
    object SplashConsent : Screen("splash_consent")
    object PhoneInput : Screen("phone_input")
    object OtpVerify : Screen("otp_verify")
    object PinSetup : Screen("pin_setup")
    object CaregiverLogin : Screen("caregiver_login")
    object ElderlyHome : Screen("elderly_home")
    object VoiceListening : Screen("voice_listening")
    object TodaySchedule : Screen("today_schedule")
    object Emergency : Screen("emergency")
    object CaregiverDashboard : Screen("caregiver_dashboard")
    object MedicationManage : Screen("medication_manage")
    object AddMedication : Screen("add_medication")
    object LinkElderly : Screen("link_elderly")
    object NotificationSettings : Screen("notification_settings")
    object Settings : Screen("settings")
}
