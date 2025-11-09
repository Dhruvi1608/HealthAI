package com.healthguard.heathai.data

data class Disease(
    val id: String,
    val name: String,
    val category: DiseaseCategory,
    val symptoms: List<String>,
    val description: String,
    val severity: Severity,
    val selfCareTips: List<String>,
    val whenToSeeDoctorImmediately: List<String>,
    val whenToSeeDoctor: List<String>,
    val possibleCauses: List<String>,
    val preventionTips: List<String>,
    val homeRemedies: List<String>,
    val medications: List<String>,
    val lifestyleChanges: List<String>
)

enum class DiseaseCategory {
    RESPIRATORY,
    DIGESTIVE,
    CARDIOVASCULAR,
    NEUROLOGICAL,
    SKIN,
    INFECTIOUS,
    MUSCULOSKELETAL,
    ENDOCRINE,
    MENTAL_HEALTH,
    EYE_EAR,
    URINARY,
    GENERAL
}

enum class Severity {
    MILD,
    MODERATE,
    SEVERE,
    EMERGENCY
}

data class Symptom(
    val id: String,
    val name: String,
    val description: String,
    val category: String
)

data class DiagnosisResult(
    val matchedDiseases: List<DiseaseMatch>,
    val timestamp: Long = System.currentTimeMillis()
)

data class DiseaseMatch(
    val disease: Disease,
    val matchPercentage: Int,
    val matchedSymptoms: List<String>
)
