package com.example.presentation.screens.practice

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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Style
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.presentation.components.AppHeaderBar
import com.example.presentation.components.SectionHeader
import com.example.presentation.viewmodel.EnglishFlowViewModel
import com.example.ui.theme.CardLevelA1
import com.example.ui.theme.CardLevelA2
import com.example.ui.theme.CardLevelB1
import com.example.ui.theme.CardLevelB2

@Composable
fun PracticeHubScreen(
    viewModel: EnglishFlowViewModel,
    onNavigateToQuiz: (category: String) -> Unit,
    onNavigateToSpeaking: () -> Unit,
    onNavigateToConversation: () -> Unit,
    onNavigateToFlashcards: () -> Unit,
    onNavigateToSearch: () -> Unit
) {
    val userProfile by viewModel.userProfile.collectAsState()
    val level = userProfile?.level ?: "A1"
    val streak = userProfile?.streakDays ?: 1
    val xp = userProfile?.xp ?: 0

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            AppHeaderBar(
                title = "Practice Hub",
                level = level,
                streak = streak,
                xp = xp,
                onSearchClick = onNavigateToSearch
            )

            SectionHeader(title = "Pilih Mode Latihan Interaktif")

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                PracticeHubCard(
                    title = "Interactive Quizzes",
                    indonesianTitle = "Kuis & Uji Pemahaman",
                    description = "Pilihan ganda, melengkapi kalimat rumpang, menyusun kata, dan terjemahan cepat.",
                    badge = "+30-50 XP",
                    icon = Icons.Default.Quiz,
                    color = CardLevelA1,
                    testTag = "practice_quiz_hub_btn",
                    onClick = { onNavigateToQuiz("All") }
                )

                PracticeHubCard(
                    title = "Speaking & Pronunciation Lab",
                    indonesianTitle = "Latihan Bicara & Pelafalan",
                    description = "Bicara lewat mikrofon, dapatkan skor pelafalan, evaluasi tata bahasa, dan feedback instan.",
                    badge = "+35 XP",
                    icon = Icons.Default.Mic,
                    color = CardLevelA2,
                    testTag = "practice_speaking_hub_btn",
                    onClick = onNavigateToSpeaking
                )

                PracticeHubCard(
                    title = "Interactive Conversation",
                    indonesianTitle = "Simulasi Percakapan Situasional",
                    description = "Dialog dua arah di restoran, hotel, wawancara kerja, dan kehidupan sehari-hari.",
                    badge = "+40 XP",
                    icon = Icons.Default.Chat,
                    color = CardLevelB1,
                    testTag = "practice_conv_hub_btn",
                    onClick = onNavigateToConversation
                )

                PracticeHubCard(
                    title = "Spaced Repetition Flashcards",
                    indonesianTitle = "Review Cepat Kosakata",
                    description = "Ulangi kartu kata dengan algoritma memori jangka panjang.",
                    badge = "Daily Review",
                    icon = Icons.Default.Style,
                    color = CardLevelB2,
                    testTag = "practice_flashcard_hub_btn",
                    onClick = onNavigateToFlashcards
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun PracticeHubCard(
    title: String,
    indonesianTitle: String,
    description: String,
    badge: String,
    icon: ImageVector,
    color: Color,
    testTag: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable { onClick() }
            .testTag(testTag),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(CircleShape)
                    .background(color.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = color,
                    modifier = Modifier.size(28.dp)
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                Text(
                    text = indonesianTitle,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = color
                )

                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 18.sp
                )

                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = color.copy(alpha = 0.12f),
                    modifier = Modifier.padding(top = 4.dp)
                ) {
                    Text(
                        text = badge,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = color,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }

            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                modifier = Modifier.size(20.dp)
            )
        }
    }
}
