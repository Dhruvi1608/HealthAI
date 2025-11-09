package com.healthguard.heathai.engine

import com.healthguard.heathai.data.Disease
import com.healthguard.heathai.data.DiseaseMatch
import com.healthguard.heathai.data.DiagnosisResult
import com.healthguard.heathai.data.MedicalDatabase

object DiagnosisEngine {

    fun diagnose(selectedSymptoms: List<String>): DiagnosisResult {
        if (selectedSymptoms.isEmpty()) {
            return DiagnosisResult(emptyList())
        }

        val matchedDiseases = mutableListOf<DiseaseMatch>()

        // Analyze each disease
        for (disease in MedicalDatabase.diseases) {
            val matchedSymptoms = disease.symptoms.filter { symptom ->
                selectedSymptoms.any { selected ->
                    selected.equals(symptom, ignoreCase = true)
                }
            }

            if (matchedSymptoms.isNotEmpty()) {
                // Calculate match percentage
                val matchPercentage = (matchedSymptoms.size * 100) / disease.symptoms.size

                matchedDiseases.add(
                    DiseaseMatch(
                        disease = disease,
                        matchPercentage = matchPercentage,
                        matchedSymptoms = matchedSymptoms
                    )
                )
            }
        }

        // Sort by match percentage (highest first)
        val sortedMatches = matchedDiseases.sortedByDescending { it.matchPercentage }

        return DiagnosisResult(sortedMatches)
    }

    fun getSeverityColor(severity: com.healthguard.heathai.data.Severity): androidx.compose.ui.graphics.Color {
        return when (severity) {
            com.healthguard.heathai.data.Severity.MILD -> androidx.compose.ui.graphics.Color(
                0xFF4CAF50
            )

            com.healthguard.heathai.data.Severity.MODERATE -> androidx.compose.ui.graphics.Color(
                0xFFFF9800
            )

            com.healthguard.heathai.data.Severity.SEVERE -> androidx.compose.ui.graphics.Color(
                0xFFFF5722
            )

            com.healthguard.heathai.data.Severity.EMERGENCY -> androidx.compose.ui.graphics.Color(
                0xFFF44336
            )
        }
    }

    fun getSeverityText(severity: com.healthguard.heathai.data.Severity): String {
        return when (severity) {
            com.healthguard.heathai.data.Severity.MILD -> "Mild - Self-care usually sufficient"
            com.healthguard.heathai.data.Severity.MODERATE -> "Moderate - Medical attention may be needed"
            com.healthguard.heathai.data.Severity.SEVERE -> "Severe - Medical attention recommended"
            com.healthguard.heathai.data.Severity.EMERGENCY -> "Emergency - Seek immediate medical help"
        }
    }
}
