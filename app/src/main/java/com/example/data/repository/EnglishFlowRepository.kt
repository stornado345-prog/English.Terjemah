package com.example.data.repository

import com.example.data.local.database.AppDatabase
import com.example.data.local.database.dao.AppDao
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
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull

class EnglishFlowRepository(private val dao: AppDao) {

    // User Profile
    val userProfile: Flow<UserProfileEntity?> = dao.getUserProfile()

    suspend fun checkAndSeedDatabaseIfEmpty() {
        val profile = dao.getUserProfileDirect()
        if (profile == null) {
            AppDatabase.populateInitialData(dao)
        }
    }

    suspend fun saveUserProfile(profile: UserProfileEntity) {
        dao.insertOrUpdateProfile(profile)
    }

    suspend fun addXpAndMinutes(xp: Int, minutes: Int) {
        dao.addXpAndMinutes(xp, minutes)
    }

    suspend fun updateStreak(streak: Int) {
        dao.updateStreak(streak, System.currentTimeMillis())
    }

    suspend fun updateLevel(level: String) {
        dao.updateLevel(level)
    }

    suspend fun setSoundEnabled(enabled: Boolean) {
        dao.updateSoundEnabled(enabled)
    }

    suspend fun setTtsSpeed(speed: Float) {
        dao.updateTtsSpeed(speed)
    }

    // Vocabulary
    val allVocabularies: Flow<List<VocabularyEntity>> = dao.getAllVocabularies()
    val favoriteVocabularies: Flow<List<VocabularyEntity>> = dao.getFavoriteVocabularies()
    val vocabularyCategories: Flow<List<String>> = dao.getVocabularyCategories()

    fun getVocabulariesByCategory(category: String): Flow<List<VocabularyEntity>> =
        dao.getVocabulariesByCategory(category)

    fun getVocabulariesByLevel(level: String): Flow<List<VocabularyEntity>> =
        dao.getVocabulariesByLevel(level)

    fun searchVocabularies(query: String): Flow<List<VocabularyEntity>> =
        dao.searchVocabularies(query)

    suspend fun toggleVocabularyFavorite(id: Int, isFavorite: Boolean) {
        dao.toggleVocabularyFavorite(id, isFavorite)
    }

    suspend fun updateVocabularyMastery(id: Int, mastery: Int) {
        dao.updateVocabularyMastery(id, mastery, System.currentTimeMillis())
    }

    // Grammar Lessons
    val allGrammarLessons: Flow<List<GrammarLessonEntity>> = dao.getAllGrammarLessons()
    val favoriteGrammarLessons: Flow<List<GrammarLessonEntity>> = dao.getFavoriteGrammarLessons()

    fun getGrammarLessonById(id: Int): Flow<GrammarLessonEntity?> =
        dao.getGrammarLessonById(id)

    fun getGrammarLessonsByCategory(category: String): Flow<List<GrammarLessonEntity>> =
        dao.getGrammarLessonsByCategory(category)

    fun searchGrammarLessons(query: String): Flow<List<GrammarLessonEntity>> =
        dao.searchGrammarLessons(query)

    suspend fun markGrammarLessonCompleted(id: Int) {
        dao.markGrammarLessonCompleted(id)
        dao.addXpAndMinutes(25, 5)
    }

    suspend fun toggleGrammarFavorite(id: Int, isFavorite: Boolean) {
        dao.toggleGrammarFavorite(id, isFavorite)
    }

    // Reading Lessons
    val allReadingLessons: Flow<List<ReadingLessonEntity>> = dao.getAllReadingLessons()

    fun getReadingLessonById(id: Int): Flow<ReadingLessonEntity?> =
        dao.getReadingLessonById(id)

    fun getReadingLessonsByLevel(level: String): Flow<List<ReadingLessonEntity>> =
        dao.getReadingLessonsByLevel(level)

    suspend fun markReadingLessonCompleted(id: Int) {
        dao.markReadingLessonCompleted(id)
        dao.addXpAndMinutes(30, 8)
    }

    // Conversation Scenarios
    val allConversations: Flow<List<ConversationScenarioEntity>> = dao.getAllConversations()

    fun getConversationById(id: Int): Flow<ConversationScenarioEntity?> =
        dao.getConversationById(id)

    fun getConversationsByCategory(category: String): Flow<List<ConversationScenarioEntity>> =
        dao.getConversationsByCategory(category)

    suspend fun markConversationCompleted(id: Int) {
        dao.markConversationCompleted(id)
        dao.addXpAndMinutes(40, 10)
    }

    // Quiz
    val allQuizQuestions: Flow<List<QuizQuestionEntity>> = dao.getAllQuizQuestions()
    val recentQuizResults: Flow<List<QuizResultEntity>> = dao.getRecentQuizResults()

    fun getQuizQuestionsByCategory(category: String): Flow<List<QuizQuestionEntity>> =
        dao.getQuizQuestionsByCategory(category)

    fun getQuizQuestionsByLevel(level: String): Flow<List<QuizQuestionEntity>> =
        dao.getQuizQuestionsByLevel(level)

    suspend fun saveQuizResult(category: String, score: Int, total: Int, xpEarned: Int) {
        dao.insertQuizResult(
            QuizResultEntity(
                quizCategory = category,
                score = score,
                totalQuestions = total,
                xpEarned = xpEarned
            )
        )
        dao.addXpAndMinutes(xpEarned, 5)
    }

    // Translation History
    val translationHistories: Flow<List<TranslationHistoryEntity>> = dao.getTranslationHistories()
    val favoriteTranslations: Flow<List<TranslationHistoryEntity>> = dao.getFavoriteTranslations()

    suspend fun saveTranslation(history: TranslationHistoryEntity) {
        dao.insertTranslation(history)
    }

    suspend fun toggleTranslationFavorite(id: Int, isFavorite: Boolean) {
        dao.toggleTranslationFavorite(id, isFavorite)
    }

    suspend fun deleteTranslation(id: Int) {
        dao.deleteTranslationById(id)
    }

    suspend fun clearTranslationHistory() {
        dao.clearTranslationHistory()
    }

    // Custom Words (My Words)
    val customWords: Flow<List<CustomWordEntity>> = dao.getCustomWords()

    suspend fun addCustomWord(word: String, translation: String, notes: String, category: String) {
        dao.insertCustomWord(
            CustomWordEntity(
                word = word,
                translation = translation,
                notes = notes,
                category = category
            )
        )
    }

    suspend fun deleteCustomWord(id: Int) {
        dao.deleteCustomWord(id)
    }

    // Daily Lessons
    val allDailyLessons: Flow<List<DailyLessonEntity>> = dao.getAllDailyLessons()

    fun getDailyLessonById(id: Int): Flow<DailyLessonEntity?> =
        dao.getDailyLessonById(id)

    suspend fun markDailyLessonCompleted(id: Int, xp: Int = 50) {
        dao.markDailyLessonCompleted(id)
        dao.addXpAndMinutes(xp, 15)
    }

    // Achievements
    val allAchievements: Flow<List<AchievementEntity>> = dao.getAllAchievements()

    suspend fun unlockAchievement(id: String) {
        dao.unlockAchievement(id)
    }

    // Mastery counts
    val masteredVocabCount: Flow<Int> = dao.getMasteredVocabCount()
    val completedGrammarCount: Flow<Int> = dao.getCompletedGrammarCount()
    val completedReadingCount: Flow<Int> = dao.getCompletedReadingCount()
    val completedConversationCount: Flow<Int> = dao.getCompletedConversationCount()
}
