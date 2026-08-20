package com.example.presentation.screens.placement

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.presentation.components.AnimatedProgressBar
import com.example.presentation.components.LevelBadge
import com.example.ui.theme.SuccessGreen

data class PlacementQuestion(
    val levelTested: String,
    val questionText: String,
    val options: List<String>,
    val correctIndex: Int
)

@Composable
fun PlacementTestScreen(
    onTestFinished: (recommendedLevel: String) -> Unit,
    onBack: () -> Unit
) {
    val questions = remember {
        listOf(
            PlacementQuestion(
                levelTested = "A1",
                questionText = "Complete the sentence: 'She _____ coffee every morning.'",
                options = listOf("drink", "drinks", "drinking", "is drink"),
                correctIndex = 1
            ),
            PlacementQuestion(
                levelTested = "A2",
                questionText = "Choose the correct past form: 'We _____ to the cinema last night.'",
                options = listOf("go", "went", "gone", "going"),
                correctIndex = 1
            ),
            PlacementQuestion(
                levelTested = "B1",
                questionText = "Choose the correct sentence in Present Perfect:",
                options = listOf(
                    "I lived in Bali since 2021.",
                    "I have lived in Bali since 2021.",
                    "I am living in Bali since 2021.",
                    "I had live in Bali since 2021."
                ),
                correctIndex = 1
            ),
            PlacementQuestion(
                levelTested = "B2",
                questionText = "If I had known about the schedule change, I _____ you earlier.",
                options = listOf(
                    "will notify",
                    "would notify",
                    "would have notified",
                    "notified"
                ),
                correctIndex = 2
            ),
            PlacementQuestion(
                levelTested = "C1",
                questionText = "Select the sentence featuring correct grammatical inversion:",
                options = listOf(
                    "Rarely I have seen such remarkable dedication.",
                    "Rarely have I seen such remarkable dedication.",
                    "Rarely I saw such remarkable dedication.",
                    "Rarely did I saw such remarkable dedication."
                ),
                correctIndex = 1
            )
        )
    }

    var currentIndex by remember { mutableIntStateOf(0) }
    var selectedOptionIndex by remember { mutableIntStateOf(-1) }
    var score by remember { mutableIntStateOf(0) }
    var isFinished by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        if (isFinished) {
            val recommendedLevel = when (score) {
                0, 1 -> "A1"
                2 -> "A2"
                3 -> "B1"
                4 -> "B2"
                else -> "C1"
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(SuccessGreen.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.EmojiEvents,
                        contentDescription = null,
                        tint = SuccessGreen,
                        modifier = Modifier.size(44.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Tes Penempatan Selesai!",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Skor Anda: $score / ${questions.size}",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(24.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Rekomendasi Level Belajar:",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            LevelBadge(level = recommendedLevel)
                            Text(
                                text = when (recommendedLevel) {
                                    "A1" -> "A1 — Beginner"
                                    "A2" -> "A2 — Elementary"
                                    "B1" -> "B1 — Intermediate"
                                    "B2" -> "B2 — Upper Intermediate"
                                    else -> "C1 — Advanced"
                                },
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        Text(
                            text = "Learning Path dan pelajaran harian Anda telah disesuaikan agar Anda belajar secara optimal tanpa materi yang terlalu mudah atau terlalu rumit.",
                            style = MaterialTheme.typography.bodySmall,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = { onTestFinished(recommendedLevel) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("Terapkan & Mulai Belajar", style = MaterialTheme.typography.titleMedium)
                }
            }
        } else {
            val q = questions[currentIndex]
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
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Kembali"
                            )
                        }
                        Text(
                            text = "Soal ${currentIndex + 1} dari ${questions.size}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        LevelBadge(level = q.levelTested)
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    AnimatedProgressBar(
                        progress = (currentIndex + 1).toFloat() / questions.size,
                        height = 6.dp
                    )
                }

                // Question Card
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                        )
                    ) {
                        Text(
                            text = q.questionText,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(20.dp)
                        )
                    }

                    // Options
                    q.options.forEachIndexed { index, option ->
                        val isSelected = selectedOptionIndex == index
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { selectedOptionIndex = index },
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface
                            ),
                            border = if (isSelected) androidx.compose.foundation.BorderStroke(2.dp, MaterialTheme.colorScheme.primary) else null
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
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
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Text(
                                    text = option,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }

                // Next Button
                Button(
                    onClick = {
                        if (selectedOptionIndex == q.correctIndex) {
                            score++
                        }
                        if (currentIndex < questions.size - 1) {
                            currentIndex++
                            selectedOptionIndex = -1
                        } else {
                            isFinished = true
                        }
                    },
                    enabled = selectedOptionIndex != -1,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        text = if (currentIndex == questions.size - 1) "Lihat Hasil" else "Pertanyaan Berikutnya",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}
