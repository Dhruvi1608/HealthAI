package com.healthguard.heathai.viewmodel

import android.net.Uri
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.healthguard.heathai.data.ChatMessage
import com.healthguard.heathai.data.Disease
import com.healthguard.heathai.data.DiagnosisResult
import com.healthguard.heathai.data.InjuryAnalysis
import com.healthguard.heathai.data.InjuryDatabase
import com.healthguard.heathai.data.InjuryType
import com.healthguard.heathai.data.MedicalDatabase
import com.healthguard.heathai.data.Symptom
import com.healthguard.heathai.engine.DiagnosisEngine

class HealthViewModel : ViewModel() {

    val selectedSymptoms = mutableStateListOf<String>()
    val diagnosisResult = mutableStateOf<DiagnosisResult?>(null)
    val searchQuery = mutableStateOf("")

    val allSymptoms: List<Symptom> = MedicalDatabase.symptoms
    val allDiseases: List<Disease> = MedicalDatabase.diseases

    // Injury scanning states
    val currentInjuryAnalysis = mutableStateOf<InjuryAnalysis?>(null)
    val capturedImageUri = mutableStateOf<Uri?>(null)
    val allInjuries: List<InjuryType> = InjuryDatabase.injuries

    // Chatbot states
    val chatMessages = mutableStateListOf<ChatMessage>()
    val isTyping = mutableStateOf(false)

    fun toggleSymptom(symptomName: String) {
        if (selectedSymptoms.contains(symptomName)) {
            selectedSymptoms.remove(symptomName)
        } else {
            selectedSymptoms.add(symptomName)
        }
    }

    fun performDiagnosis() {
        diagnosisResult.value = DiagnosisEngine.diagnose(selectedSymptoms.toList())
    }

    fun clearSymptoms() {
        selectedSymptoms.clear()
        diagnosisResult.value = null
    }

    fun searchSymptoms(query: String): List<Symptom> {
        return if (query.isEmpty()) {
            allSymptoms
        } else {
            MedicalDatabase.searchSymptoms(query)
        }
    }

    fun getDiseasesByCategory(category: com.healthguard.heathai.data.DiseaseCategory): List<Disease> {
        return MedicalDatabase.getDiseasesByCategory(category)
    }

    // Injury scanning functions
    fun analyzeInjury(imageLabels: List<String>) {
        currentInjuryAnalysis.value = InjuryDatabase.analyzeImage(imageLabels)
    }

    fun setCapturedImage(uri: Uri?) {
        capturedImageUri.value = uri
    }

    fun clearInjuryAnalysis() {
        currentInjuryAnalysis.value = null
        capturedImageUri.value = null
    }

    fun searchInjuries(query: String): List<InjuryType> {
        return InjuryDatabase.searchInjuries(query)
    }

    // Chatbot functions
    fun sendMessage(text: String, imageUri: String? = null) {
        // Add user message
        chatMessages.add(ChatMessage(text = text, isUser = true, imageUri = imageUri))

        // Simulate bot response
        isTyping.value = true

        // Generate response based on context
        val response = generateBotResponse(text, imageUri)

        // Add bot response after a brief delay (simulated)
        chatMessages.add(ChatMessage(text = response, isUser = false))
        isTyping.value = false
    }

    private fun generateBotResponse(userMessage: String, imageUri: String?): String {
        val messageLower = userMessage.lowercase()

        // If there's an injury analysis available, use it for context
        if (currentInjuryAnalysis.value != null && imageUri != null) {
            val analysis = currentInjuryAnalysis.value!!
            return buildString {
                appendLine("I can see you've uploaded an image. Based on the analysis:")
                appendLine()
                appendLine("🔍 **Detected:** ${analysis.injuryType}")
                appendLine("📊 **Severity:** ${analysis.severity}")
                appendLine()
                appendLine("Here's what you should do:")
                analysis.firstAidSteps.take(3).forEachIndexed { index, step ->
                    appendLine("${index + 1}. $step")
                }
                appendLine()
                appendLine("Would you like more detailed first aid instructions or have any specific questions?")
            }
        }

        // Context-aware responses
        return when {
            messageLower.contains("cut") || messageLower.contains("bleeding") -> {
                """For a cut or bleeding wound:
                
1. Apply gentle pressure with a clean cloth for 10 minutes
2. Clean the wound with cool water
3. Apply antibiotic ointment if available
4. Cover with a sterile bandage

⚠️ Seek medical help if:
- Bleeding doesn't stop after 10 minutes
- The cut is deep or wide
- You see signs of infection

Would you like more specific advice?"""
            }

            messageLower.contains("burn") -> {
                """For a burn injury:
                
1. Cool the burn under running water for 10-20 minutes
2. DO NOT use ice, butter, or ointments immediately
3. Cover with a sterile, non-stick bandage
4. Take over-the-counter pain reliever if needed

⚠️ Seek medical help if:
- Burn is larger than 3 inches
- Burn is on face, hands, feet, or genitals
- Burn appears white or charred

Is there anything specific about your burn you'd like to know?"""
            }

            messageLower.contains("sprain") || messageLower.contains("twisted") || messageLower.contains(
                "ankle"
            ) -> {
                """For a sprain or strain, follow the RICE protocol:
                
**R**est - Avoid using the injured area
**I**ce - Apply ice for 15-20 minutes every 2-3 hours
**C**ompression - Use elastic bandage (not too tight)
**E**levation - Keep above heart level

⚠️ Seek medical help if:
- Unable to bear weight
- Severe pain or swelling
- Visible deformity

Do you need information about pain management?"""
            }

            messageLower.contains("head") || messageLower.contains("concussion") -> {
                """For a head injury:
                
1. Have the person lie down and rest
2. Apply ice pack to reduce swelling
3. Monitor for signs of concussion

🚨 SEEK IMMEDIATE MEDICAL ATTENTION IF:
- Loss of consciousness
- Severe headache that worsens
- Repeated vomiting
- Confusion or slurred speech
- Unequal pupil size

Head injuries can be serious. When in doubt, always get medical help.

Do you have any specific symptoms you're concerned about?"""
            }

            messageLower.contains("pain") -> {
                """For pain management:
                
Over-the-counter options:
- Ibuprofen (Advil, Motrin) - reduces pain and inflammation
- Acetaminophen (Tylenol) - reduces pain and fever
- Always follow dosage instructions

Non-medication approaches:
- Ice packs for acute injuries (first 48 hours)
- Heat for chronic pain or after 48 hours
- Rest and elevation
- Gentle stretching (after acute phase)

⚠️ Consult a doctor if pain is severe or persists.

What type of pain are you experiencing?"""
            }

            messageLower.contains("infection") || messageLower.contains("pus") -> {
                """Signs of infection to watch for:
                
🔴 Redness spreading from the wound
🔥 Warmth around the area
💧 Pus or drainage
🤒 Fever
😣 Increased pain or swelling

If you see these signs, seek medical attention promptly. Infections can become serious quickly.

Treatment may require antibiotics, which only a doctor can prescribe.

Are you seeing any of these symptoms?"""
            }

            messageLower.contains("doctor") || messageLower.contains("hospital") || messageLower.contains(
                "emergency"
            ) -> {
                """When to seek immediate medical help:
                
🚨 CALL 911 FOR:
- Difficulty breathing
- Chest pain
- Severe bleeding that won't stop
- Loss of consciousness
- Suspected broken bones
- Head injuries with confusion
- Severe burns

🏥 GO TO DOCTOR FOR:
- Wounds showing signs of infection
- Pain that worsens or doesn't improve
- Injuries that don't heal properly
- Any injury you're concerned about

Remember: It's always better to be safe. If you're unsure, seek medical help.

What's your specific situation?"""
            }

            messageLower.contains("thank") || messageLower.contains("thanks") -> {
                "You're welcome! Remember, I'm here to provide general guidance, but always prioritize professional medical advice. Stay safe and take care! 💚"
            }

            messageLower.contains("hello") || messageLower.contains("hi") -> {
                """Hello! I'm your Health AI assistant. 👋

I can help you with:
- First aid advice for injuries
- Understanding when to seek medical help
- General health information
- Analyzing injury images

What do you need help with today?"""
            }

            else -> {
                """I'm here to help with health and injury-related questions. I can provide information about:

- First aid for cuts, burns, sprains, and other injuries
- When to seek medical attention
- General wound care
- Pain management

Could you tell me more about what you need help with?"""
            }
        }
    }

    fun clearChat() {
        chatMessages.clear()
        isTyping.value = false
    }

    fun sendInjuryToChatbot() {
        currentInjuryAnalysis.value?.let { analysis ->
            val message = "I just scanned an injury. Can you help me with ${analysis.injuryType}?"
            sendMessage(message, capturedImageUri.value?.toString())
        }
    }
}
