package com.example.data.local.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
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

@Dao
interface AppDao {

    // User Profile
    @Query("SELECT * FROM user_profile WHERE id = 1")
    fun getUserProfile(): Flow<UserProfileEntity?>

    @Query("SELECT * FROM user_profile WHERE id = 1")
    suspend fun getUserProfileDirect(): UserProfileEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdateProfile(profile: UserProfileEntity)

    @Query("UPDATE user_profile SET xp = xp + :gainedXp, dailyMinutesLearned = dailyMinutesLearned + :minutes WHERE id = 1")
    suspend fun addXpAndMinutes(gainedXp: Int, minutes: Int)

    @Query("UPDATE user_profile SET streakDays = :newStreak, lastLearnedDateMillis = :timestamp WHERE id = 1")
    suspend fun updateStreak(newStreak: Int, timestamp: Long)

    @Query("UPDATE user_profile SET level = :level WHERE id = 1")
    suspend fun updateLevel(level: String)

    @Query("UPDATE user_profile SET soundEnabled = :enabled WHERE id = 1")
    suspend fun updateSoundEnabled(enabled: Boolean)

    @Query("UPDATE user_profile SET ttsSpeed = :speed WHERE id = 1")
    suspend fun updateTtsSpeed(speed: Float)

    // Vocabularies
    @Query("SELECT * FROM vocabularies ORDER BY id ASC")
    fun getAllVocabularies(): Flow<List<VocabularyEntity>>

    @Query("SELECT * FROM vocabularies WHERE category = :category ORDER BY id ASC")
    fun getVocabulariesByCategory(category: String): Flow<List<VocabularyEntity>>

    @Query("SELECT * FROM vocabularies WHERE level = :level ORDER BY id ASC")
    fun getVocabulariesByLevel(level: String): Flow<List<VocabularyEntity>>

    @Query("SELECT * FROM vocabularies WHERE isFavorite = 1")
    fun getFavoriteVocabularies(): Flow<List<VocabularyEntity>>

    @Query("SELECT DISTINCT category FROM vocabularies ORDER BY category ASC")
    fun getVocabularyCategories(): Flow<List<String>>

    @Query("SELECT * FROM vocabularies WHERE word LIKE '%' || :query || '%' OR indonesianTranslation LIKE '%' || :query || '%'")
    fun searchVocabularies(query: String): Flow<List<VocabularyEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVocabularies(vocabularies: List<VocabularyEntity>)

    @Update
    suspend fun updateVocabulary(vocabulary: VocabularyEntity)

    @Query("UPDATE vocabularies SET isFavorite = :isFavorite WHERE id = :id")
    suspend fun toggleVocabularyFavorite(id: Int, isFavorite: Boolean)

    @Query("UPDATE vocabularies SET masteryLevel = :mastery, lastReviewedMillis = :timestamp WHERE id = :id")
    suspend fun updateVocabularyMastery(id: Int, mastery: Int, timestamp: Long)

    // Grammar Lessons
    @Query("SELECT * FROM grammar_lessons ORDER BY id ASC")
    fun getAllGrammarLessons(): Flow<List<GrammarLessonEntity>>

    @Query("SELECT * FROM grammar_lessons WHERE id = :id")
    fun getGrammarLessonById(id: Int): Flow<GrammarLessonEntity?>

    @Query("SELECT * FROM grammar_lessons WHERE category = :category ORDER BY id ASC")
    fun getGrammarLessonsByCategory(category: String): Flow<List<GrammarLessonEntity>>

    @Query("SELECT * FROM grammar_lessons WHERE isFavorite = 1")
    fun getFavoriteGrammarLessons(): Flow<List<GrammarLessonEntity>>

    @Query("SELECT * FROM grammar_lessons WHERE title LIKE '%' || :query || '%' OR indonesianExplanation LIKE '%' || :query || '%'")
    fun searchGrammarLessons(query: String): Flow<List<GrammarLessonEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGrammarLessons(lessons: List<GrammarLessonEntity>)

    @Query("UPDATE grammar_lessons SET isCompleted = 1 WHERE id = :id")
    suspend fun markGrammarLessonCompleted(id: Int)

    @Query("UPDATE grammar_lessons SET isFavorite = :isFav WHERE id = :id")
    suspend fun toggleGrammarFavorite(id: Int, isFav: Boolean)

    // Reading Lessons
    @Query("SELECT * FROM reading_lessons ORDER BY id ASC")
    fun getAllReadingLessons(): Flow<List<ReadingLessonEntity>>

    @Query("SELECT * FROM reading_lessons WHERE id = :id")
    fun getReadingLessonById(id: Int): Flow<ReadingLessonEntity?>

    @Query("SELECT * FROM reading_lessons WHERE level = :level ORDER BY id ASC")
    fun getReadingLessonsByLevel(level: String): Flow<List<ReadingLessonEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReadingLessons(lessons: List<ReadingLessonEntity>)

    @Query("UPDATE reading_lessons SET isCompleted = 1 WHERE id = :id")
    suspend fun markReadingLessonCompleted(id: Int)

    // Conversation Scenarios
    @Query("SELECT * FROM conversation_scenarios ORDER BY id ASC")
    fun getAllConversations(): Flow<List<ConversationScenarioEntity>>

    @Query("SELECT * FROM conversation_scenarios WHERE id = :id")
    fun getConversationById(id: Int): Flow<ConversationScenarioEntity?>

    @Query("SELECT * FROM conversation_scenarios WHERE category = :category ORDER BY id ASC")
    fun getConversationsByCategory(category: String): Flow<List<ConversationScenarioEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertConversations(scenarios: List<ConversationScenarioEntity>)

    @Query("UPDATE conversation_scenarios SET isCompleted = 1 WHERE id = :id")
    suspend fun markConversationCompleted(id: Int)

    // Quiz
    @Query("SELECT * FROM quiz_questions ORDER BY id ASC")
    fun getAllQuizQuestions(): Flow<List<QuizQuestionEntity>>

    @Query("SELECT * FROM quiz_questions WHERE category = :category ORDER BY id ASC")
    fun getQuizQuestionsByCategory(category: String): Flow<List<QuizQuestionEntity>>

    @Query("SELECT * FROM quiz_questions WHERE level = :level ORDER BY id ASC")
    fun getQuizQuestionsByLevel(level: String): Flow<List<QuizQuestionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizQuestions(questions: List<QuizQuestionEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizResult(result: QuizResultEntity)

    @Query("SELECT * FROM quiz_results ORDER BY timestampMillis DESC LIMIT 20")
    fun getRecentQuizResults(): Flow<List<QuizResultEntity>>

    // Translation History
    @Query("SELECT * FROM translation_histories ORDER BY timestampMillis DESC")
    fun getTranslationHistories(): Flow<List<TranslationHistoryEntity>>

    @Query("SELECT * FROM translation_histories WHERE isFavorite = 1 ORDER BY timestampMillis DESC")
    fun getFavoriteTranslations(): Flow<List<TranslationHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTranslation(history: TranslationHistoryEntity)

    @Query("UPDATE translation_histories SET isFavorite = :isFavorite WHERE id = :id")
    suspend fun toggleTranslationFavorite(id: Int, isFavorite: Boolean)

    @Query("DELETE FROM translation_histories WHERE id = :id")
    suspend fun deleteTranslationById(id: Int)

    @Query("DELETE FROM translation_histories")
    suspend fun clearTranslationHistory()

    // Custom Words (My Words)
    @Query("SELECT * FROM custom_words ORDER BY dateAddedMillis DESC")
    fun getCustomWords(): Flow<List<CustomWordEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCustomWord(word: CustomWordEntity)

    @Query("DELETE FROM custom_words WHERE id = :id")
    suspend fun deleteCustomWord(id: Int)

    // Daily Lessons
    @Query("SELECT * FROM daily_lessons ORDER BY dayNumber ASC")
    fun getAllDailyLessons(): Flow<List<DailyLessonEntity>>

    @Query("SELECT * FROM daily_lessons WHERE id = :id")
    fun getDailyLessonById(id: Int): Flow<DailyLessonEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDailyLessons(lessons: List<DailyLessonEntity>)

    @Query("UPDATE daily_lessons SET isCompleted = 1 WHERE id = :id")
    suspend fun markDailyLessonCompleted(id: Int)

    // Achievements
    @Query("SELECT * FROM achievements ORDER BY isUnlocked DESC, id ASC")
    fun getAllAchievements(): Flow<List<AchievementEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAchievements(achievements: List<AchievementEntity>)

    @Query("UPDATE achievements SET isUnlocked = 1, unlockedDateMillis = :timestamp, progress = maxProgress WHERE id = :id")
    suspend fun unlockAchievement(id: String, timestamp: Long = System.currentTimeMillis())

    @Query("UPDATE achievements SET progress = :progress WHERE id = :id")
    suspend fun updateAchievementProgress(id: String, progress: Int)

    // Stats counts
    @Query("SELECT COUNT(*) FROM vocabularies WHERE masteryLevel >= 2")
    fun getMasteredVocabCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM grammar_lessons WHERE isCompleted = 1")
    fun getCompletedGrammarCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM reading_lessons WHERE isCompleted = 1")
    fun getCompletedReadingCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM conversation_scenarios WHERE isCompleted = 1")
    fun getCompletedConversationCount(): Flow<Int>
}
