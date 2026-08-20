package com.example.presentation.screens.learn.listening

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.presentation.components.AnimatedProgressBar
import com.example.presentation.components.AudioPlayButton
import com.example.presentation.components.LevelBadge
import com.example.presentation.viewmodel.EnglishFlowViewModel
import com.example.ui.theme.CardLevelA1
import com.example.ui.theme.CardLevelA2
import com.example.ui.theme.CardLevelB1
import com.example.ui.theme.CardLevelB2
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.SuccessGreen

data class ListeningExercise(
    val audioSentence: String,
    val indonesianHint: String,
    val level: String,
    val options: List<String>,
    val correctIndex: Int
)

@Composable
fun ListeningScreen(
    viewModel: EnglishFlowViewModel,
    onBack: () -> Unit
) {
    val exercises = remember {
        listOf(
            ListeningExercise(
                audioSentence = "I need to confirm my flight reservation for tomorrow morning.",
                indonesianHint = "Saya perlu mengonfirmasi reservasi penerbangan saya untuk besok pagi.",
                level = "A2",
                options = listOf(
                    "confirm my flight reservation",
                    "cancel my hotel reservation",
                    "book another flight ticket",
                    "check the train schedule"
                ),
                correctIndex = 0
            ),
            ListeningExercise(
                audioSentence = "Could you please send me the meeting minutes by email?",
                indonesianHint = "Bisakah Anda mengirimkan notula rapat melalui email?",
                level = "B1",
                options = listOf(
                    "send me the contract document",
                    "send me the meeting minutes",
                    "call me after the conference",
                    "schedule the weekly review"
                ),
                correctIndex = 1
            ),
            ListeningExercise(
                audioSentence = "The weather forecast predicts heavy rain in the afternoon.",
                indonesianHint = "Prakiraan cuaca memprediksi hujan lebat di sore hari.",
                level = "A2",
                options = listOf(
                    "sunny sky in the morning",
                    "heavy snow in the evening",
                    "heavy rain in the afternoon",
                    "strong wind along the coast"
                ),
                correctIndex = 2
            ),
            ListeningExercise(
                audioSentence = "She has been working as a software engineer for three years.",
                indonesianHint = "Dia telah bekerja sebagai insinyur perangkat lunak selama tiga tahun.",
                level = "B1",
                options = listOf(
                    "as a graphic designer",
                    "as a software engineer",
                    "as a project manager",
                    "as an accountant"
                ),
                correctIndex = 1
            )
        )
    }

    var currentIndex by remember { mutableIntStateOf(0) }
    var selectedSpeed by remember { mutableFloatStateOf(1.0f) }
    var selectedOptionIndex by remember { mutableIntStateOf(-1) }
    var isSubmitted by remember { mutableStateOf(false) }
    var score by remember { mutableIntStateOf(0) }

    val currentEx = exercises[currentIndex]

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Header
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                    Text(
                        text = "Latihan ${currentIndex + 1} dari ${exercises.size}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    LevelBadge(level = currentEx.level)
                }
                Spacer(modifier = Modifier.height(8.dp))
                AnimatedProgressBar(
                    progress = (currentIndex + 1).toFloat() / exercises.size,
                    height = 6.dp
                )
            }

            // Audio Player Box
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        text = "Dengarkan Audio dengan Seksama",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    AudioPlayButton(
                        onPlayAudio = { viewModel.speakText(currentEx.audioSentence, selectedSpeed) },
                        size = 64.dp
                    )

                    // Speed controls
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        listOf(0.75f, 1.0f, 1.25f).forEach { speed ->
                            FilterChip(
                                selected = selectedSpeed == speed,
                                onClick = { selectedSpeed = speed },
                                label = { Text("${speed}x") }
                            )
                        }
                    }

                    Text(
                        text = "Petunjuk Arti: \"${currentEx.indonesianHint}\"",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }

            // Options
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Pilih frasa yang Anda dengar:",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold
                )

                currentEx.options.forEachIndexed { index, option ->
                    val isSelected = selectedOptionIndex == index
                    val isCorrect = index == currentEx.correctIndex

                    val containerColor = when {
                        isSubmitted && isCorrect -> SuccessGreen.copy(alpha = 0.2f)
                        isSubmitted && isSelected && !isCorrect -> MaterialTheme.colorScheme.errorContainer
                        isSelected -> MaterialTheme.colorScheme.primaryContainer
                        else -> MaterialTheme.colorScheme.surface
                    }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = !isSubmitted) {
                                selectedOptionIndex = index
                            },
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = containerColor),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(28.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = ('A' + index).toString(),
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Text(
                                text = option,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Action Button
            if (!isSubmitted) {
                Button(
                    onClick = {
                        isSubmitted = true
                        if (selectedOptionIndex == currentEx.correctIndex) {
                            score++
                        }
                    },
                    enabled = selectedOptionIndex != -1,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("Periksa Jawaban", style = MaterialTheme.typography.titleMedium)
                }
            } else {
                Button(
                    onClick = {
                        if (currentIndex < exercises.size - 1) {
                            currentIndex++
                            selectedOptionIndex = -1
                            isSubmitted = false
                        } else {
                            onBack()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        text = if (currentIndex == exercises.size - 1) "Selesai (+40 XP)" else "Soal Selanjutnya",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}
