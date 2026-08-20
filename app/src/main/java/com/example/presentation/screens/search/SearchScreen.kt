package com.example.presentation.screens.search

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.presentation.components.LevelBadge
import com.example.presentation.components.SectionHeader
import com.example.presentation.screens.learn.grammar.GrammarLessonCard
import com.example.presentation.screens.learn.vocabulary.VocabularyCard
import com.example.presentation.screens.practice.conversation.ConversationScenarioCard
import com.example.presentation.viewmodel.EnglishFlowViewModel

@Composable
fun SearchScreen(
    viewModel: EnglishFlowViewModel,
    onBack: () -> Unit,
    onGrammarSelected: (id: Int) -> Unit,
    onConversationSelected: (id: Int) -> Unit
) {
    var query by remember { mutableStateOf("") }
    val allVocabs by viewModel.allVocabularies.collectAsState()
    val allGrammars by viewModel.allGrammarLessons.collectAsState()
    val allConversations by viewModel.allConversations.collectAsState()

    val filteredVocabs = remember(query, allVocabs) {
        if (query.isBlank()) emptyList()
        else allVocabs.filter {
            it.word.contains(query, ignoreCase = true) ||
                    it.indonesianTranslation.contains(query, ignoreCase = true)
        }
    }

    val filteredGrammars = remember(query, allGrammars) {
        if (query.isBlank()) emptyList()
        else allGrammars.filter {
            it.title.contains(query, ignoreCase = true) ||
                    it.indonesianExplanation.contains(query, ignoreCase = true) ||
                    it.formula.contains(query, ignoreCase = true)
        }
    }

    val filteredConversations = remember(query, allConversations) {
        if (query.isBlank()) emptyList()
        else allConversations.filter {
            it.title.contains(query, ignoreCase = true) ||
                    it.description.contains(query, ignoreCase = true)
        }
    }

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
                    text = "Pencarian Global",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                placeholder = { Text("Cari kata, grammar, dialog...") },
                leadingIcon = {
                    Icon(imageVector = Icons.Default.Search, contentDescription = null)
                },
                trailingIcon = {
                    if (query.isNotBlank()) {
                        IconButton(onClick = { query = "" }) {
                            Icon(imageVector = Icons.Default.Clear, contentDescription = "Clear")
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                shape = RoundedCornerShape(12.dp),
                singleLine = true
            )

            if (query.isBlank()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Ketik kata kunci untuk mencari kosakata, grammar, atau dialog skenario.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    if (filteredVocabs.isNotEmpty()) {
                        item {
                            SectionHeader(title = "Kosakata (${filteredVocabs.size})")
                        }
                        items(filteredVocabs, key = { "v_${it.id}" }) { vocab ->
                            VocabularyCard(
                                vocab = vocab,
                                onPlayAudio = { viewModel.speakText(vocab.word) },
                                onToggleFavorite = { viewModel.toggleVocabularyFavorite(vocab.id, !vocab.isFavorite) },
                                onMarkMastered = { viewModel.markVocabularyKnown(vocab.id) }
                            )
                        }
                    }

                    if (filteredGrammars.isNotEmpty()) {
                        item {
                            SectionHeader(title = "Tata Bahasa (${filteredGrammars.size})")
                        }
                        items(filteredGrammars, key = { "g_${it.id}" }) { grammar ->
                            GrammarLessonCard(
                                lesson = grammar,
                                onClick = { onGrammarSelected(grammar.id) },
                                onToggleFavorite = { viewModel.toggleGrammarFavorite(grammar.id, !grammar.isFavorite) }
                            )
                        }
                    }

                    if (filteredConversations.isNotEmpty()) {
                        item {
                            SectionHeader(title = "Skenario Percakapan (${filteredConversations.size})")
                        }
                        items(filteredConversations, key = { "c_${it.id}" }) { conv ->
                            ConversationScenarioCard(
                                scenario = conv,
                                onClick = { onConversationSelected(conv.id) }
                            )
                        }
                    }

                    if (filteredVocabs.isEmpty() && filteredGrammars.isEmpty() && filteredConversations.isEmpty()) {
                        item {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(32.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("Tidak ada hasil yang sesuai dengan pencarian Anda.")
                            }
                        }
                    }
                }
            }
        }
    }
}
