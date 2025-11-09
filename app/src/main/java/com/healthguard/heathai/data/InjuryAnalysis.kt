package com.healthguard.heathai.data

data class InjuryAnalysis(
    val injuryType: String,
    val severity: String,
    val confidence: Float,
    val description: String,
    val firstAidSteps: List<String>,
    val whenToSeekHelp: List<String>,
    val homeRemedies: List<String>,
    val warningSign: String
)

data class ChatMessage(
    val text: String,
    val isUser: Boolean,
    val timestamp: Long = System.currentTimeMillis(),
    val imageUri: String? = null
)

data class InjuryType(
    val id: String,
    val name: String,
    val description: String,
    val severity: String,
    val firstAid: List<String>,
    val symptoms: List<String>,
    val whenToSeekHelp: List<String>,
    val homeRemedies: List<String>
)
