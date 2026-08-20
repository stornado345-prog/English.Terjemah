package com.example.presentation.screens.practice.speaking

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MicOff
import androidx.compose.material.icons.filled.Refresh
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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.presentation.components.AnimatedProgressBar
import com.example.presentation.components.AudioPlayButton
import com.example.presentation.components.LevelBadge
import com.example.presentation.viewmodel.EnglishFlowViewModel
import com.example.speech.SpeakingEvaluation
import com.example.ui.theme.CardLevelA1
import com.example.ui.theme.CardLevelA2
import com.example.ui.theme.CardLevelB1
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.IndigoPrimary
import com.example.ui.theme.StreakFireGold
import com.example.ui.theme.SuccessGreen

data class SpeakingPrompt(
    val englishText: String,
    val indonesianMeaning: String,
    val level: String,
    val topic: String
)

@Composable
fun SpeakingScreen(
    viewModel: EnglishFlowViewModel,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val isListening by viewModel.speechManager.isListening.collectAsState()
    val recognizedText by viewModel.speechManager.recognizedText.collectAsState()
    val evaluation by viewModel.speakingEvaluation.collectAsState()

    val prompts = remember {
        listOf(
            SpeakingPrompt(
                englishText = "Good morning, how can I help you today?",
                indonesianMeaning = "Selamat pagi, bagaimana saya bisa membantu Anda hari ini?",
                level = "A1",
                topic = "Greetings"
            ),
            SpeakingPrompt(
                englishText = "I would like to order a cup of cappuccino, please.",
                indonesianMeaning = "Saya ingin memesan secangkir cappuccino, tolong.",
                level = "A2",
                topic = "Ordering Coffee"
            ),
            SpeakingPrompt(
                englishText = "Could you tell me the way to the nearest train station?",
                indonesianMeaning = "Bisakah Anda memberitahu saya jalan ke stasiun kereta terdekat?",
                level = "A2",
                topic = "Directions"
            ),
            SpeakingPrompt(
                englishText = "I have been living in Jakarta for five years.",
                indonesianMeaning = "Saya sudah tinggal di Jakarta selama lima tahun.",
                level = "B1",
                topic = "Experiences"
            ),
            SpeakingPrompt(
                englishText = "I believe teamwork and clear communication are essential for our project success.",
                indonesianMeaning = "Saya percaya kerja tim dan komunikasi yang jelas sangat penting untuk keberhasilan proyek kita.",
                level = "B2",
                topic = "Professional Discussion"
            )
        )
    }

    var selectedIndex by remember { mutableIntStateOf(0) }
    val currentPrompt = prompts[selectedIndex]

    var manualSpokenInput by remember { mutableStateOf("") }
    var hasAudioPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
        )
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        hasAudioPermission = isGranted
        if (isGranted) {
            viewModel.speechManager.startListening { spoken ->
                viewModel.evaluateSpeaking(currentPrompt.englishText, spoken)
            }
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(onClick = onBack) {
                    Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
                Text(
                    text = "Speaking Practice Lab",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                LevelBadge(level = currentPrompt.level)
            }

            // Prompt Selector Chips
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                itemsIndexed(prompts) { index, p ->
                    FilterChip(
                        selected = selectedIndex == index,
                        onClick = {
                            selectedIndex = index
                            viewModel.clearSpeakingEvaluation()
                            manualSpokenInput = ""
                        },
                        label = { Text(p.topic, style = MaterialTheme.typography.labelSmall) }
                    )
                }
            }

            // Target Sentence Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = "Kalimat Sasaran",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }

                        AudioPlayButton(
                            onPlayAudio = { viewModel.speakText(currentPrompt.englishText) },
                            size = 36.dp
                        )
                    }

                    Text(
                        text = "\"${currentPrompt.englishText}\"",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Text(
                        text = currentPrompt.indonesianMeaning,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary,
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            // Microphone Recording Area
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        text = if (isListening) "Mendengarkan suara Anda..." else "Tekan Mikrofon lalu Bicara",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )

                    // Big Animated Mic Button
                    Box(
                        modifier = Modifier
                            .size(76.dp)
                            .clip(CircleShape)
                            .background(
                                if (isListening) ErrorRed else MaterialTheme.colorScheme.primary
                            )
                            .clickable {
                                if (isListening) {
                                    viewModel.speechManager.stopListening()
                                } else {
                                    if (hasAudioPermission) {
                                        viewModel.speechManager.startListening { spoken ->
                                            viewModel.evaluateSpeaking(currentPrompt.englishText, spoken)
                                        }
                                    } else {
                                        permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                    }
                                }
                            }
                            .testTag("speaking_mic_button"),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isListening) Icons.Default.GraphicEq else Icons.Default.Mic,
                            contentDescription = "Microphone",
                            tint = Color.White,
                            modifier = Modifier.size(36.dp)
                        )
                    }

                    if (recognizedText.isNotBlank()) {
                        Text(
                            text = "Terdeteksi: \"$recognizedText\"",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center
                        )
                    }

                    // Fallback input for emulator/testing
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = manualSpokenInput,
                            onValueChange = { manualSpokenInput = it },
                            placeholder = { Text("Uji ketik suara...") },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            singleLine = true
                        )
                        Button(
                            onClick = {
                                viewModel.evaluateSpeaking(currentPrompt.englishText, manualSpokenInput.ifBlank { currentPrompt.englishText })
                            },
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Uji")
                        }
                    }
                }
            }

            // Evaluation Report
            AnimatedVisibility(visible = evaluation != null) {
                evaluation?.let { eval ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Hasil Evaluasi AI",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )

                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (eval.overallScore >= 70) SuccessGreen.copy(alpha = 0.15f) else ErrorRed.copy(alpha = 0.15f)
                                ) {
                                    Text(
                                        text = "${eval.overallScore}% Skor Keseluruhan",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = if (eval.overallScore >= 70) SuccessGreen else ErrorRed,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }
                            }

                            // Score Breakdown Bars
                            ScoreRow(label = "Pronunciation (Pelafalan)", score = eval.pronunciationScore)
                            ScoreRow(label = "Grammar (Tata Bahasa)", score = eval.grammarScore)
                            ScoreRow(label = "Vocabulary (Ketepatan Kata)", score = eval.vocabularyScore)

                            // Feedback & Tips
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        text = "Umpan Balik Guru:",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = eval.explanation ?: "Bagus sekali!",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun ScoreRow(label: String, score: Int) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, style = MaterialTheme.typography.bodySmall)
            Text(
                text = "$score%",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Bold,
                color = if (score >= 70) SuccessGreen else MaterialTheme.colorScheme.error
            )
        }
        AnimatedProgressBar(
            progress = score / 100f,
            color = if (score >= 70) SuccessGreen else MaterialTheme.colorScheme.error,
            height = 6.dp
        )
    }
}
