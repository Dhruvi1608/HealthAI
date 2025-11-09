package com.healthguard.heathai

import android.R.attr.type
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.healthguard.heathai.navigation.Screen
import com.healthguard.heathai.ui.screens.AboutScreen
import com.healthguard.heathai.ui.screens.ChatbotScreen
import com.healthguard.heathai.ui.screens.DiagnosisResultScreen
import com.healthguard.heathai.ui.screens.DiseaseDetailScreen
import com.healthguard.heathai.ui.screens.DiseaseLibraryScreen
import com.healthguard.heathai.ui.screens.HomeScreen
import com.healthguard.heathai.ui.screens.InjuryScannerScreen
import com.healthguard.heathai.ui.screens.SymptomCheckerScreen
import com.healthguard.heathai.ui.theme.HeathAITheme
import com.healthguard.heathai.viewmodel.HealthViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HeathAITheme {
                HealthAIApp()
            }
        }
    }
}

@Composable
fun HealthAIApp() {
    val navController = rememberNavController()
    val viewModel: HealthViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        // Home Screen
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToSymptomChecker = {
                    navController.navigate(Screen.SymptomChecker.route)
                },
                onNavigateToDiseaseLibrary = {
                    navController.navigate(Screen.DiseaseLibrary.route)
                },
                onNavigateToAbout = {
                    navController.navigate(Screen.About.route)
                },
                onNavigateToInjuryScanner = {
                    navController.navigate(Screen.InjuryScanner.route)
                },
                onNavigateToChatbot = {
                    navController.navigate(Screen.Chatbot.route)
                }
            )
        }

        // Symptom Checker Screen
        composable(Screen.SymptomChecker.route) {
            SymptomCheckerScreen(
                viewModel = viewModel,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onNavigateToDiagnosis = {
                    navController.navigate(Screen.DiagnosisResult.route)
                }
            )
        }

        // Diagnosis Result Screen
        composable(Screen.DiagnosisResult.route) {
            DiagnosisResultScreen(
                viewModel = viewModel,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onNavigateToDiseaseDetail = { diseaseId ->
                    navController.navigate(Screen.DiseaseDetail.createRoute(diseaseId))
                }
            )
        }

        // Disease Detail Screen
        composable(
            route = Screen.DiseaseDetail.route,
            arguments = listOf(
                navArgument("diseaseId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val diseaseId = backStackEntry.arguments?.getString("diseaseId") ?: ""
            DiseaseDetailScreen(
                diseaseId = diseaseId,
                viewModel = viewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        // Disease Library Screen
        composable(Screen.DiseaseLibrary.route) {
            DiseaseLibraryScreen(
                viewModel = viewModel,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onNavigateToDiseaseDetail = { diseaseId ->
                    navController.navigate(Screen.DiseaseDetail.createRoute(diseaseId))
                }
            )
        }

        // About Screen
        composable(Screen.About.route) {
            AboutScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        // Injury Scanner Screen
        composable(Screen.InjuryScanner.route) {
            InjuryScannerScreen(
                viewModel = viewModel,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onNavigateToChatbot = {
                    navController.navigate(Screen.Chatbot.route)
                }
            )
        }

        // Chatbot Screen
        composable(Screen.Chatbot.route) {
            ChatbotScreen(
                viewModel = viewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}