package com.example.presentation.screens.onboarding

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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.Button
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.presentation.components.AnimatedProgressBar
import com.example.presentation.components.LevelBadge
import com.example.ui.theme.StreakFireGold
import com.example.ui.theme.SuccessGreen

data class PlacementQuestion(
    val levelTested: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int
)

@Composable
fun PlacementTestScreen(
    onTestFinished: (level: String) -> Unit,
    onBack: () -> Unit = {}
) {
    val questions = remember {
        listOf(
            PlacementQuestion(
                levelTested = "A1",
                question = "Choose the correct sentence to introduce yourself:",
                options = listOf(
                    "I am name is Budi.",
                    "Hello, my name is Budi. Nice to meet you.",
                    "Me is Budi from Indonesia.",
                    "My are name Budi."
                ),
                correctIndex = 1
            ),
            PlacementQuestion(
                levelTested = "A2",
                question = "Which sentence correctly describes a past action?",
                options = listOf(
                    "I go to Bali last week.",
                    "I will went to Bali yesterday.",
                    "I went to Bali last week.",
                    "I am going to Bali yesterday."
                ),
                correctIndex = 2
            ),
            PlacementQuestion(
                levelTested = "B1",
                question = "Complete the sentence: 'If I ______ enough money, I would travel around Europe.'",
                options = listOf(
                    "had",
                    "have",
                    "will have",
                    "am having"
                ),
                correctIndex = 0
            ),
            PlacementQuestion(
                levelTested = "B2",
                question = "Select the sentence with the most natural idiom meaning 'very expensive':",
                options = listOf(
                    "That designer watch cost an arm and a leg.",
                    "That designer watch cost a head and foot.",
                    "That designer watch was very money costly.",
                    "That designer watch had many high price."
                ),
                correctIndex = 0
            ),
            PlacementQuestion(
                levelTested = "C1",
                question = "Choose the grammatically sophisticated inversion sentence:",
                options = listOf(
                    "Rarely I have seen such incredible dedication.",
                    "Rarely have I seen such incredible dedication.",
                    "Rarely I saw such incredible dedication.",
                    "I have rarely saw such dedication."
                ),
                correctIndex = 1
            )
        )
    }

    var currentIndex by remember { mutableIntStateOf(0) }
    var selectedOptionIndex by remember { mutableIntStateOf(-1) }
    var correctCount by remember { mutableIntStateOf(0) }
    var isFinished by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        if (isFinished) {
            val diagnosedLevel = when (correctCount) {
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
                        .size(90.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(50.dp)
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Tes Penempatan Selesai!",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "Skor Anda: $correctCount dari ${questions.size} Pertanyaan Benar",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(24.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Level Rekomendasi Anda:",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        LevelBadge(level = diagnosedLevel)

                        Text(
                            text = when (diagnosedLevel) {
                                "A1" -> "Pemula (Beginner) — Mulai dari dasar percakapan & kosakata harian."
                                "A2" -> "Dasar (Elementary) — Pelajari kalimat past tense & situasi umum."
                                "B1" -> "Menengah (Intermediate) — Perkuat tenses & dialog interaktif."
                                "B2" -> "Menengah Atas (Upper Intermediate) — Kuasai idiom & diskusi kompleks."
                                else -> "Tingkat Lanjut (Advanced) — Perdalam nuansa bahasa formal & akademik."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = { onTestFinished(diagnosedLevel) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("placement_finish_btn"),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("Mulai Belajar di Level $diagnosedLevel", style = MaterialTheme.typography.titleMedium)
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
                        Text(
                            text = "Tes Penempatan Tingkat",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Soal ${currentIndex + 1} / ${questions.size}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    AnimatedProgressBar(
                        progress = (currentIndex + 1).toFloat() / questions.size,
                        height = 6.dp
                    )
                }

                // Question Box
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            LevelBadge(level = q.levelTested)
                            Text(
                                text = q.question,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    // Options
                    q.options.forEachIndexed { index, opt ->
                        val isSelected = selectedOptionIndex == index
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { selectedOptionIndex = index }
                                .testTag("placement_option_$index"),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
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
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Text(
                                    text = opt,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Medium,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }

                // Next Button
                Button(
                    onClick = {
                        if (selectedOptionIndex == q.correctIndex) {
                            correctCount++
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
                        .height(52.dp)
                        .testTag("placement_next_btn"),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        text = if (currentIndex == questions.size - 1) "Lihat Hasil Level" else "Lanjut ke Soal Berikutnya",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}
