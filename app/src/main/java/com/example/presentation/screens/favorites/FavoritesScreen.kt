package com.example.presentation.screens.favorites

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.presentation.screens.learn.grammar.GrammarLessonCard
import com.example.presentation.screens.learn.vocabulary.VocabularyCard
import com.example.presentation.screens.translate.TranslationHistoryCard
import com.example.presentation.viewmodel.EnglishFlowViewModel

@Composable
fun FavoritesScreen(
    viewModel: EnglishFlowViewModel,
    onBack: () -> Unit,
    onGrammarSelected: (id: Int) -> Unit
) {
    val favoriteVocabs by viewModel.favoriteVocabularies.collectAsState()
    val favoriteGrammars by viewModel.favoriteGrammarLessons.collectAsState()
    val allHistories by viewModel.translationHistories.collectAsState()
    val favoriteTranslations = allHistories.filter { it.isFavorite }

    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val tabs = listOf("Kosakata (${favoriteVocabs.size})", "Grammar (${favoriteGrammars.size})", "Terjemahan (${favoriteTranslations.size})")

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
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
                    text = "Favorit & Bookmark",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            TabRow(selectedTabIndex = selectedTabIndex) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTabIndex == index,
                        onClick = { selectedTabIndex = index },
                        text = { Text(title, style = MaterialTheme.typography.labelSmall) }
                    )
                }
            }

            when (selectedTabIndex) {
                0 -> {
                    if (favoriteVocabs.isEmpty()) {
                        EmptyStateView(text = "Belum ada kosakata yang ditandai favorit.")
                    } else {
                        LazyColumn(
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            items(favoriteVocabs, key = { it.id }) { vocab ->
                                VocabularyCard(
                                    vocab = vocab,
                                    onPlayAudio = { viewModel.speakText(vocab.word) },
                                    onToggleFavorite = { viewModel.toggleVocabularyFavorite(vocab.id, false) },
                                    onMarkMastered = { viewModel.markVocabularyKnown(vocab.id) }
                                )
                            }
                        }
                    }
                }
                1 -> {
                    if (favoriteGrammars.isEmpty()) {
                        EmptyStateView(text = "Belum ada pelajaran tata bahasa yang ditandai favorit.")
                    } else {
                        LazyColumn(
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            items(favoriteGrammars, key = { it.id }) { lesson ->
                                GrammarLessonCard(
                                    lesson = lesson,
                                    onClick = { onGrammarSelected(lesson.id) },
                                    onToggleFavorite = { viewModel.toggleGrammarFavorite(lesson.id, false) }
                                )
                            }
                        }
                    }
                }
                2 -> {
                    if (favoriteTranslations.isEmpty()) {
                        EmptyStateView(text = "Belum ada kalimat terjemahan yang ditandai favorit.")
                    } else {
                        LazyColumn(
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            items(favoriteTranslations, key = { it.id }) { item ->
                                TranslationHistoryCard(
                                    history = item,
                                    onPlayAudio = { viewModel.speakText(item.translatedText) },
                                    onToggleFavorite = { viewModel.toggleTranslationFavorite(item.id, false) },
                                    onDelete = { viewModel.deleteTranslation(item.id) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyStateView(text: String) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
