package com.example.presentation.screens.learn.path

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.presentation.components.LevelBadge
import com.example.presentation.viewmodel.EnglishFlowViewModel
import com.example.ui.theme.CardLevelA1
import com.example.ui.theme.CardLevelA2
import com.example.ui.theme.CardLevelB1
import com.example.ui.theme.CardLevelB2
import com.example.ui.theme.CardLevelC1
import com.example.ui.theme.CardLevelC2
import com.example.ui.theme.StreakFireGold
import com.example.ui.theme.SuccessGreen

data class RoadmapMilestone(
    val level: String,
    val title: String,
    val indonesianSubtitle: String,
    val skillsTaught: List<String>,
    val xpRequired: Int,
    val color: Color
)

@Composable
fun LearningPathScreen(
    viewModel: EnglishFlowViewModel,
    onBack: () -> Unit,
    onNavigateToLesson: () -> Unit
) {
    val userProfile by viewModel.userProfile.collectAsState()
    val userLevel = userProfile?.level ?: "A1"
    val userXp = userProfile?.xp ?: 0

    val levelOrder = listOf("A1", "A2", "B1", "B2", "C1", "C2")
    val currentLevelIndex = levelOrder.indexOf(userLevel.uppercase()).coerceAtLeast(0)

    val milestones = listOf(
        RoadmapMilestone(
            level = "A1",
            title = "Beginner Foundations",
            indonesianSubtitle = "Dasar-dasar Pengenalan Bahasa Inggris",
            skillsTaught = listOf("Greetings & Self Introduction", "Simple Present Tense (to be & verb)", "Daily Vocabulary & Numbers", "Pronouns & Plurals"),
            xpRequired = 0,
            color = CardLevelA1
        ),
        RoadmapMilestone(
            level = "A2",
            title = "Elementary Communication",
            indonesianSubtitle = "Percakapan Praktis & Rutinitas",
            skillsTaught = listOf("Simple Past Tense & Irregular Verbs", "Directions & Travel Phrases", "Ordering Food in Restaurant", "Present Continuous Actions"),
            xpRequired = 300,
            color = CardLevelA2
        ),
        RoadmapMilestone(
            level = "B1",
            title = "Intermediate Fluency",
            indonesianSubtitle = "Pengalaman, Rencana & Opini",
            skillsTaught = listOf("Present Perfect Tense (Experience)", "Modal Verbs (Should, Could, Must)", "Job Interviews & Office Discussions", "Conditionals Type 1 & 2"),
            xpRequired = 900,
            color = CardLevelB1
        ),
        RoadmapMilestone(
            level = "B2",
            title = "Upper Intermediate",
            indonesianSubtitle = "Diskusi Kompleks & Argumen",
            skillsTaught = listOf("Past Perfect & Continuous Tenses", "Passive Voice in Business Reports", "Idioms & Natural Phrasal Verbs", "Debating & Expressing Opinions"),
            xpRequired = 1800,
            color = CardLevelB2
        ),
        RoadmapMilestone(
            level = "C1",
            title = "Advanced Mastery",
            indonesianSubtitle = "Kefasihan Profesional & Akademik",
            skillsTaught = listOf("Inversion & Emphasis Sentences", "Advanced Business Negotiation", "Academic Nuance & Essay Writing", "Cleft Sentences & Subjunctive"),
            xpRequired = 3000,
            color = CardLevelC1
        ),
        RoadmapMilestone(
            level = "C2",
            title = "Native-Level Proficiency",
            indonesianSubtitle = "Kefasihan Sempurna Tingkat Mahir",
            skillsTaught = listOf("Literary Analysis & Deep Idioms", "Native Colloquial Expressions", "Executive Public Speaking", "Cultural Nuances & Humor"),
            xpRequired = 5000,
            color = CardLevelC2
        )
    )

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(onClick = onBack) {
                    Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
                Text(
                    text = "Learning Path Roadmap",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                itemsIndexed(milestones) { index, milestone ->
                    val isUnlocked = index <= currentLevelIndex || userXp >= milestone.xpRequired
                    val isCurrent = index == currentLevelIndex

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = isUnlocked) { onNavigateToLesson() }
                            .testTag("roadmap_card_${milestone.level}"),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isUnlocked) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                        ),
                        border = if (isCurrent) androidx.compose.foundation.BorderStroke(2.dp, milestone.color) else null,
                        elevation = CardDefaults.cardElevation(defaultElevation = if (isUnlocked) 2.dp else 0.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    LevelBadge(level = milestone.level)
                                    if (isCurrent) {
                                        Surface(
                                            shape = RoundedCornerShape(6.dp),
                                            color = milestone.color.copy(alpha = 0.15f)
                                        ) {
                                            Text(
                                                text = "LEVEL AKTIF ANDA",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = milestone.color,
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                }

                                if (isUnlocked) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = "Unlocked",
                                        tint = SuccessGreen,
                                        modifier = Modifier.size(20.dp)
                                    )
                                } else {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Lock,
                                            contentDescription = "Locked",
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Text(
                                            text = "${milestone.xpRequired} XP",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }

                            Text(
                                text = milestone.title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (isUnlocked) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Text(
                                text = milestone.indonesianSubtitle,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Medium,
                                color = if (isUnlocked) milestone.color else MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                milestone.skillsTaught.forEach { skill ->
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = "•",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = if (isUnlocked) milestone.color else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        Text(
                                            text = skill,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = if (isUnlocked) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
