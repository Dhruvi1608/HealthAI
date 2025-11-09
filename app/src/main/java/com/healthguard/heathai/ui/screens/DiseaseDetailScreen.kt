package com.healthguard.heathai.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.healthguard.heathai.data.Disease
import com.healthguard.heathai.engine.DiagnosisEngine
import com.healthguard.heathai.viewmodel.HealthViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DiseaseDetailScreen(
    diseaseId: String,
    viewModel: HealthViewModel,
    onNavigateBack: () -> Unit
) {
    val disease = viewModel.allDiseases.find { it.id == diseaseId }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Disease Information") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { padding ->
        if (disease == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("Disease not found")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Header Card
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp)
                        ) {
                            Text(
                                text = disease.name,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = DiagnosisEngine.getSeverityColor(disease.severity)
                                    .copy(alpha = 0.2f)
                            ) {
                                Text(
                                    text = DiagnosisEngine.getSeverityText(disease.severity),
                                    fontSize = 14.sp,
                                    color = DiagnosisEngine.getSeverityColor(disease.severity),
                                    modifier = Modifier.padding(
                                        horizontal = 12.dp,
                                        vertical = 6.dp
                                    ),
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = disease.description,
                                fontSize = 15.sp,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(
                                    alpha = 0.8f
                                ),
                                lineHeight = 22.sp
                            )
                        }
                    }
                }

                // When to See Doctor IMMEDIATELY
                if (disease.whenToSeeDoctorImmediately.isNotEmpty()) {
                    item {
                        InfoSection(
                            title = "⚠️ Seek Immediate Medical Help If:",
                            icon = Icons.Default.Warning,
                            iconColor = MaterialTheme.colorScheme.error,
                            backgroundColor = MaterialTheme.colorScheme.errorContainer,
                            items = disease.whenToSeeDoctorImmediately
                        )
                    }
                }

                // Symptoms
                item {
                    InfoSection(
                        title = "Common Symptoms",
                        icon = Icons.AutoMirrored.Filled.List,
                        iconColor = MaterialTheme.colorScheme.primary,
                        backgroundColor = MaterialTheme.colorScheme.surface,
                        items = disease.symptoms
                    )
                }

                // Possible Causes
                if (disease.possibleCauses.isNotEmpty()) {
                    item {
                        InfoSection(
                            title = "Possible Causes",
                            icon = Icons.Default.Info,
                            iconColor = Color(0xFF6366F1),
                            backgroundColor = MaterialTheme.colorScheme.surface,
                            items = disease.possibleCauses
                        )
                    }
                }

                // Self Care Tips
                if (disease.selfCareTips.isNotEmpty()) {
                    item {
                        InfoSection(
                            title = "Self-Care Tips",
                            icon = Icons.Default.Favorite,
                            iconColor = Color(0xFFEC4899),
                            backgroundColor = MaterialTheme.colorScheme.surface,
                            items = disease.selfCareTips
                        )
                    }
                }

                // Home Remedies
                if (disease.homeRemedies.isNotEmpty()) {
                    item {
                        InfoSection(
                            title = "Home Remedies",
                            icon = Icons.Default.Home,
                            iconColor = Color(0xFF10B981),
                            backgroundColor = MaterialTheme.colorScheme.surface,
                            items = disease.homeRemedies
                        )
                    }
                }

                // Medications
                if (disease.medications.isNotEmpty()) {
                    item {
                        InfoSection(
                            title = "Possible Medications",
                            icon = Icons.Default.Check,
                            iconColor = Color(0xFF8B5CF6),
                            backgroundColor = MaterialTheme.colorScheme.surface,
                            items = disease.medications
                        )
                    }
                }

                // When to See Doctor
                if (disease.whenToSeeDoctor.isNotEmpty()) {
                    item {
                        InfoSection(
                            title = "When to Consult a Doctor",
                            icon = Icons.Default.Person,
                            iconColor = Color(0xFFF59E0B),
                            backgroundColor = MaterialTheme.colorScheme.surface,
                            items = disease.whenToSeeDoctor
                        )
                    }
                }

                // Prevention Tips
                if (disease.preventionTips.isNotEmpty()) {
                    item {
                        InfoSection(
                            title = "Prevention Tips",
                            icon = Icons.Default.Check,
                            iconColor = Color(0xFF059669),
                            backgroundColor = MaterialTheme.colorScheme.surface,
                            items = disease.preventionTips
                        )
                    }
                }

                // Lifestyle Changes
                if (disease.lifestyleChanges.isNotEmpty()) {
                    item {
                        InfoSection(
                            title = "Recommended Lifestyle Changes",
                            icon = Icons.Default.Star,
                            iconColor = Color(0xFF3B82F6),
                            backgroundColor = MaterialTheme.colorScheme.surface,
                            items = disease.lifestyleChanges
                        )
                    }
                }

                // Disclaimer
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.tertiaryContainer
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = "This information is for educational purposes only. Always consult with a qualified healthcare provider for medical advice and treatment.",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                lineHeight = 18.sp
                            )
                        }
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
fun InfoSection(
    title: String,
    icon: ImageVector,
    iconColor: Color,
    backgroundColor: Color,
    items: List<String>
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            items.forEachIndexed { index, item ->
                Row(
                    modifier = Modifier.padding(vertical = 4.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = "•",
                        fontSize = 16.sp,
                        color = iconColor,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Text(
                        text = item,
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurface,
                        lineHeight = 20.sp,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}
