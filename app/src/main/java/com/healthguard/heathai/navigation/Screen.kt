package com.healthguard.heathai.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object SymptomChecker : Screen("symptom_checker")
    object DiagnosisResult : Screen("diagnosis_result")
    object DiseaseDetail : Screen("disease_detail/{diseaseId}") {
        fun createRoute(diseaseId: String) = "disease_detail/$diseaseId"
    }
    object DiseaseLibrary : Screen("disease_library")
    object About : Screen("about")
    object InjuryScanner : Screen("injury_scanner")
    object Chatbot : Screen("chatbot")
}
