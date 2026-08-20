package com.example.presentation.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.TextToSpeechManager
import com.example.data.local.database.AppDatabase
import com.example.data.local.database.entity.AchievementEntity
import com.example.data.local.database.entity.ConversationScenarioEntity
import com.example.data.local.database.entity.CustomWordEntity
import com.example.data.local.database.entity.DailyLessonEntity
import com.example.data.local.database.entity.GrammarLessonEntity
import com.example.data.local.database.entity.QuizQuestionEntity
import com.example.data.local.database.entity.QuizResultEntity
import com.example.data.local.database.entity.ReadingLessonEntity
import com.example.data.local.database.entity.TranslationHistoryEntity
import com.example.data.local.database.entity.UserProfileEntity
import com.example.data.local.database.entity.VocabularyEntity
import com.example.data.repository.EnglishFlowRepository
import com.example.speech.SpeakingEvaluation
import com.example.speech.SpeechRecognizerManager
import com.example.translation.SmartTranslationResult
import com.example.translation.TranslationEngine
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class EnglishFlowViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: EnglishFlowRepository
    val ttsManager: TextToSpeechManager
    val speechManager: SpeechRecognizerManager

    init {
        val db = AppDatabase.getInstance(application)
        repository = EnglishFlowRepository(db.appDao())
        ttsManager = TextToSpeechManager(application)
        speechManager = SpeechRecognizerManager(application)

        viewModelScope.launch {
            repository.checkAndSeedDatabaseIfEmpty()
        }
    }

    // User Profile
    val userProfile: StateFlow<UserProfileEntity?> = repository.userProfile
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    // Vocabularies
    val allVocabularies: StateFlow<List<VocabularyEntity>> = repository.allVocabularies
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favoriteVocabularies: StateFlow<List<VocabularyEntity>> = repository.favoriteVocabularies
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val vocabularyCategories: StateFlow<List<String>> = repository.vocabularyCategories
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Grammar Lessons
    val allGrammarLessons: StateFlow<List<GrammarLessonEntity>> = repository.allGrammarLessons
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favoriteGrammarLessons: StateFlow<List<GrammarLessonEntity>> = repository.favoriteGrammarLessons
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Reading Lessons
    val allReadingLessons: StateFlow<List<ReadingLessonEntity>> = repository.allReadingLessons
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Conversation Scenarios
    val allConversations: StateFlow<List<ConversationScenarioEntity>> = repository.allConversations
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Quizzes
    val allQuizQuestions: StateFlow<List<QuizQuestionEntity>> = repository.allQuizQuestions
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val recentQuizResults: StateFlow<List<QuizResultEntity>> = repository.recentQuizResults
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Translation Histories
    val translationHistories: StateFlow<List<TranslationHistoryEntity>> = repository.translationHistories
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Custom Words
    val customWords: StateFlow<List<CustomWordEntity>> = repository.customWords
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Daily Lessons
    val allDailyLessons: StateFlow<List<DailyLessonEntity>> = repository.allDailyLessons
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Achievements
    val allAchievements: StateFlow<List<AchievementEntity>> = repository.allAchievements
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Statistics counts
    val masteredVocabCount: StateFlow<Int> = repository.masteredVocabCount
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val completedGrammarCount: StateFlow<Int> = repository.completedGrammarCount
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val completedReadingCount: StateFlow<Int> = repository.completedReadingCount
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val completedConversationCount: StateFlow<Int> = repository.completedConversationCount
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    // Translation Active State
    private val _translationInput = MutableStateFlow("")
    val translationInput: StateFlow<String> = _translationInput.asStateFlow()

    private val _isIdToEn = MutableStateFlow(true)
    val isIdToEn: StateFlow<Boolean> = _isIdToEn.asStateFlow()

    private val _currentTranslationResult = MutableStateFlow<SmartTranslationResult?>(null)
    val currentTranslationResult: StateFlow<SmartTranslationResult?> = _currentTranslationResult.asStateFlow()

    // Speaking Active State
    private val _speakingEvaluation = MutableStateFlow<SpeakingEvaluation?>(null)
    val speakingEvaluation: StateFlow<SpeakingEvaluation?> = _speakingEvaluation.asStateFlow()

    // Global Search State
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    // Onboarding Actions
    fun completeOnboarding(name: String, level: String, goal: String, minutes: Int) {
        viewModelScope.launch {
            val updated = (userProfile.value ?: UserProfileEntity()).copy(
                name = name.ifBlank { "Siswa EnglishFlow" },
                level = level,
                targetGoal = goal,
                dailyGoalMinutes = minutes,
                isOnboarded = true
            )
            repository.saveUserProfile(updated)
        }
    }

    // TTS Audio
    fun speakText(text: String, rate: Float = 1.0f) {
        ttsManager.speak(text, rate)
    }

    fun stopSpeaking() {
        ttsManager.stop()
    }

    // Vocabulary Actions
    fun toggleVocabularyFavorite(id: Int, isFavorite: Boolean) {
        viewModelScope.launch {
            repository.toggleVocabularyFavorite(id, isFavorite)
        }
    }

    fun markVocabularyKnown(id: Int) {
        viewModelScope.launch {
            repository.updateVocabularyMastery(id, 2)
            repository.addXpAndMinutes(10, 1)
        }
    }

    fun markVocabularyNeedPractice(id: Int) {
        viewModelScope.launch {
            repository.updateVocabularyMastery(id, 1)
        }
    }

    // Grammar Actions
    fun toggleGrammarFavorite(id: Int, isFavorite: Boolean) {
        viewModelScope.launch {
            repository.toggleGrammarFavorite(id, isFavorite)
        }
    }

    fun markGrammarCompleted(id: Int) {
        viewModelScope.launch {
            repository.markGrammarLessonCompleted(id)
        }
    }

    // Reading Actions
    fun markReadingCompleted(id: Int) {
        viewModelScope.launch {
            repository.markReadingLessonCompleted(id)
        }
    }

    // Conversation Actions
    fun markConversationCompleted(id: Int) {
        viewModelScope.launch {
            repository.markConversationCompleted(id)
        }
    }

    // Quiz Actions
    fun submitQuizResult(category: String, score: Int, total: Int) {
        viewModelScope.launch {
            val xp = (score.toFloat() / total * 50).toInt() + 10
            repository.saveQuizResult(category, score, total, xp)
        }
    }

    // Translation Actions
    fun updateTranslationInput(input: String) {
        _translationInput.value = input
    }

    fun toggleTranslationDirection() {
        _isIdToEn.value = !_isIdToEn.value
        if (_translationInput.value.isNotBlank()) {
            executeTranslation()
        }
    }

    fun executeTranslation() {
        val input = _translationInput.value
        if (input.isBlank()) return
        val result = TranslationEngine.translate(input, _isIdToEn.value)
        _currentTranslationResult.value = result

        // Save to Room history
        viewModelScope.launch {
            repository.saveTranslation(
                TranslationHistoryEntity(
                    sourceText = result.sourceText,
                    translatedText = result.directTranslation,
                    naturalText = result.naturalTranslation,
                    grammarExplanation = result.grammarExplanation,
                    keyVocabulary = result.keyVocabulary,
                    alternativeSentences = result.alternativeSentences.joinToString("|"),
                    direction = if (_isIdToEn.value) "ID_TO_EN" else "EN_TO_ID",
                    isFavorite = false
                )
            )
            repository.addXpAndMinutes(15, 2)
        }
    }

    fun toggleTranslationFavorite(id: Int, isFavorite: Boolean) {
        viewModelScope.launch {
            repository.toggleTranslationFavorite(id, isFavorite)
        }
    }

    fun deleteTranslation(id: Int) {
        viewModelScope.launch {
            repository.deleteTranslation(id)
        }
    }

    // Custom Words (My Words)
    fun addCustomWord(word: String, translation: String, notes: String, category: String = "My Words") {
        viewModelScope.launch {
            repository.addCustomWord(word, translation, notes, category)
        }
    }

    fun deleteCustomWord(id: Int) {
        viewModelScope.launch {
            repository.deleteCustomWord(id)
        }
    }

    // Daily Lesson Actions
    fun markDailyLessonCompleted(id: Int) {
        viewModelScope.launch {
            repository.markDailyLessonCompleted(id)
        }
    }

    // Speaking Practice Evaluation
    fun evaluateSpeaking(targetText: String, spokenText: String) {
        val evaluation = speechManager.evaluateSpokenSentence(targetText, spokenText)
        _speakingEvaluation.value = evaluation
        if (evaluation.overallScore >= 70) {
            viewModelScope.launch {
                repository.addXpAndMinutes(35, 5)
                if (evaluation.overallScore >= 85) {
                    repository.unlockAchievement("speaking_hero")
                }
            }
        }
    }

    fun clearSpeakingEvaluation() {
        _speakingEvaluation.value = null
    }

    // Search
    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    // Settings
    fun updateDailyGoal(minutes: Int) {
        viewModelScope.launch {
            val profile = userProfile.value ?: UserProfileEntity()
            repository.saveUserProfile(profile.copy(dailyGoalMinutes = minutes))
        }
    }

    fun updateLevel(level: String) {
        viewModelScope.launch {
            repository.updateLevel(level)
        }
    }

    fun setSoundEnabled(enabled: Boolean) {
        viewModelScope.launch {
            repository.setSoundEnabled(enabled)
        }
    }

    fun setTtsSpeed(speed: Float) {
        viewModelScope.launch {
            repository.setTtsSpeed(speed)
            ttsManager.setSpeechRate(speed)
        }
    }

    fun resetProgress() {
        viewModelScope.launch {
            val db = AppDatabase.getInstance(getApplication())
            db.clearAllTables()
            AppDatabase.populateInitialData(db.appDao())
        }
    }

    override fun onCleared() {
        super.onCleared()
        ttsManager.shutdown()
        speechManager.stopListening()
    }
}
