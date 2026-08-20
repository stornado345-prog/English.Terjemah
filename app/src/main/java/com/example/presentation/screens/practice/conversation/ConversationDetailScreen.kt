package com.example.presentation.screens.practice.conversation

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.presentation.components.AudioPlayButton
import com.example.presentation.viewmodel.EnglishFlowViewModel
import com.example.ui.theme.StreakFireGold
import com.example.ui.theme.SuccessGreen
import org.json.JSONArray

data class ParsedTurn(
    val speaker: String,
    val textEn: String,
    val textId: String,
    val options: List<String>
)

@Composable
fun ConversationDetailScreen(
    scenarioId: Int,
    viewModel: EnglishFlowViewModel,
    onBack: () -> Unit
) {
    val allScenarios by viewModel.allConversations.collectAsState()
    val scenario = allScenarios.find { it.id == scenarioId }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        if (scenario == null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Skenario percakapan tidak ditemukan.")
            }
        } else {
            // Parse JSON turns
            val allTurns = remember(scenario.turnsJson) {
                try {
                    val array = JSONArray(scenario.turnsJson)
                    val list = mutableListOf<ParsedTurn>()
                    for (i in 0 until array.length()) {
                        val obj = array.getJSONObject(i)
                        val speaker = obj.optString("speaker", "AI")
                        val textEn = obj.optString("textEn", "")
                        val textId = obj.optString("textId", "")
                        val optionsList = mutableListOf<String>()
                        if (obj.has("options")) {
                            val optsArr = obj.getJSONArray("options")
                            for (j in 0 until optsArr.length()) {
                                optionsList.add(optsArr.getString(j))
                            }
                        }
                        list.add(ParsedTurn(speaker, textEn, textId, optionsList))
                    }
                    list
                } catch (e: Exception) {
                    listOf(
                        ParsedTurn("AI", "Hello! Welcome to English practice.", "Halo! Selamat datang di latihan bahasa Inggris.", listOf("Hi! Nice to meet you.")),
                        ParsedTurn("User", "Hi! Nice to meet you.", "Hai! Senang bertemu denganmu.", emptyList())
                    )
                }
            }

            var visibleTurnsCount by remember { mutableIntStateOf(1.coerceAtMost(allTurns.size)) }
            var userInputValue by remember { mutableStateOf("") }
            var showTranslations by remember { mutableStateOf(true) }
            val isScenarioCompleted = visibleTurnsCount >= allTurns.size

            val currentAiTurn = allTurns.getOrNull(visibleTurnsCount - 1)
            val currentOptions = if (currentAiTurn != null && currentAiTurn.speaker.equals("AI", ignoreCase = true)) {
                currentAiTurn.options
            } else emptyList()

            val listState = rememberLazyListState()

            LaunchedEffect(visibleTurnsCount) {
                if (visibleTurnsCount > 0) {
                    listState.animateScrollToItem(visibleTurnsCount - 1)
                }
            }

            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Header
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            IconButton(onClick = onBack) {
                                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                            }
                            Column {
                                Text(
                                    text = scenario.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Lawan Bicara: ${scenario.roleAi}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }

                        IconButton(onClick = { showTranslations = !showTranslations }) {
                            Icon(
                                imageVector = Icons.Default.Translate,
                                contentDescription = "Terjemahan",
                                tint = if (showTranslations) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // Chat Messages Stream
                LazyColumn(
                    state = listState,
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(allTurns.take(visibleTurnsCount)) { turn ->
                        val isUser = turn.speaker.equals("User", ignoreCase = true)
                        ChatBubble(
                            turn = turn,
                            isUser = isUser,
                            showTranslation = showTranslations,
                            roleAi = scenario.roleAi,
                            roleUser = scenario.roleUser,
                            onPlayAudio = { viewModel.speakText(turn.textEn) }
                        )
                    }

                    if (isScenarioCompleted) {
                        item {
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 12.dp),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = SuccessGreen.copy(alpha = 0.12f))
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = null,
                                        tint = SuccessGreen,
                                        modifier = Modifier.size(36.dp)
                                    )
                                    Text(
                                        text = "Percakapan Selesai! 🎉",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = SuccessGreen
                                    )
                                    Text(
                                        text = "Anda berhasil menyelesaikan dialog simulasi ini (+35 XP).",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Button(
                                        onClick = {
                                            viewModel.markConversationCompleted(scenario.id)
                                            onBack()
                                        },
                                        colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen)
                                    ) {
                                        Text("Simpan Kemajuan & Kembali")
                                    }
                                }
                            }
                        }
                    }
                }

                // Interactive Response Area
                if (!isScenarioCompleted) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = MaterialTheme.colorScheme.surface,
                        tonalElevation = 6.dp,
                        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            if (currentOptions.isNotEmpty()) {
                                Text(
                                    text = "Pilih Respon Percakapan Anda:",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )

                                currentOptions.forEach { opt ->
                                    Card(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable {
                                                // Advance user response and next AI response
                                                val nextCount = (visibleTurnsCount + 2).coerceAtMost(allTurns.size)
                                                visibleTurnsCount = nextCount
                                                viewModel.speakText(opt)
                                            },
                                        shape = RoundedCornerShape(12.dp),
                                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f))
                                    ) {
                                        Text(
                                            text = "💬 $opt",
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.SemiBold,
                                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                                        )
                                    }
                                }
                            }

                            // Manual text input / advance
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                OutlinedTextField(
                                    value = userInputValue,
                                    onValueChange = { userInputValue = it },
                                    placeholder = { Text("Atau ketik respon kalimat Anda...") },
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(12.dp),
                                    singleLine = true
                                )

                                IconButton(
                                    onClick = {
                                        if (userInputValue.isNotBlank()) {
                                            viewModel.speakText(userInputValue)
                                            userInputValue = ""
                                            val nextCount = (visibleTurnsCount + 2).coerceAtMost(allTurns.size)
                                            visibleTurnsCount = nextCount
                                        } else {
                                            val nextCount = (visibleTurnsCount + 2).coerceAtMost(allTurns.size)
                                            visibleTurnsCount = nextCount
                                        }
                                    },
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.primary)
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.Send,
                                        contentDescription = "Send",
                                        tint = Color.White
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

@Composable
private fun ChatBubble(
    turn: ParsedTurn,
    isUser: Boolean,
    showTranslation: Boolean,
    roleAi: String,
    roleUser: String,
    onPlayAudio: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start,
        verticalAlignment = Alignment.Top
    ) {
        if (!isUser) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.SmartToy,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
        }

        Column(
            modifier = Modifier.weight(1f, fill = false),
            horizontalAlignment = if (isUser) Alignment.End else Alignment.Start
        ) {
            Text(
                text = if (isUser) roleUser else roleAi,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(3.dp))

            Card(
                shape = RoundedCornerShape(
                    topStart = 16.dp,
                    topEnd = 16.dp,
                    bottomStart = if (isUser) 16.dp else 4.dp,
                    bottomEnd = if (isUser) 4.dp else 16.dp
                ),
                colors = CardDefaults.cardColors(
                    containerColor = if (isUser) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = turn.textEn,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = if (isUser) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.weight(1f, fill = false)
                        )
                        AudioPlayButton(
                            onPlayAudio = onPlayAudio,
                            size = 28.dp
                        )
                    }

                    if (showTranslation && turn.textId.isNotBlank()) {
                        Text(
                            text = turn.textId,
                            style = MaterialTheme.typography.bodySmall,
                            color = if (isUser) Color.White.copy(alpha = 0.8f) else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
                        )
                    }
                }
            }
        }

        if (isUser) {
            Spacer(modifier = Modifier.width(8.dp))
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.secondaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}
