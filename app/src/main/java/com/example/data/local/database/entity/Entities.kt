package com.example.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey val id: Int = 1,
    val name: String = "Siswa EnglishFlow",
    val level: String = "A1", // A1, A2, B1, B2, C1, C2
    val targetGoal: String = "Daily Conversation",
    val dailyGoalMinutes: Int = 15,
    val dailyMinutesLearned: Int = 0,
    val xp: Int = 0,
    val streakDays: Int = 1,
    val lastLearnedDateMillis: Long = System.currentTimeMillis(),
    val isOnboarded: Boolean = false,
    val soundEnabled: Boolean = true,
    val ttsSpeed: Float = 1.0f
)

@Entity(tableName = "vocabularies")
data class VocabularyEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val word: String = "",
    val indonesianTranslation: String = "",
    val ipa: String = "",
    val partOfSpeech: String = "Noun", // Noun, Verb, Adjective, Adverb, Phrase
    val exampleEn: String = "",
    val exampleId: String = "",
    val category: String = "General",
    val level: String = "A1", // A1, A2, B1, B2, C1, C2
    val isFavorite: Boolean = false,
    val masteryLevel: Int = 0, // 0 = New, 1 = Learning, 2 = Review, 3 = Mastered
    val lastReviewedMillis: Long = 0L
)

@Entity(tableName = "grammar_lessons")
data class GrammarLessonEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String = "",
    val category: String = "Beginner", // Beginner, Intermediate, Advanced
    val level: String = "A1", // A1..C2
    val indonesianExplanation: String = "",
    val formula: String = "",
    val positiveExample: String = "",
    val negativeExample: String = "",
    val questionExample: String = "",
    val commonMistakes: String = "",
    val indonesianNotes: String = "",
    val isCompleted: Boolean = false,
    val isLocked: Boolean = false,
    val isFavorite: Boolean = false
)

@Entity(tableName = "reading_lessons")
data class ReadingLessonEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String = "",
    val level: String = "A1",
    val category: String = "General",
    val contentEn: String = "",
    val contentId: String = "",
    val keyVocabulary: String = "",
    val grammarNotes: String = "",
    val question: String = "",
    val optionA: String = "",
    val optionB: String = "",
    val optionC: String = "",
    val optionD: String = "",
    val correctAnswer: String = "",
    val isCompleted: Boolean = false
)

@Entity(tableName = "conversation_scenarios")
data class ConversationScenarioEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String = "",
    val category: String = "Daily",
    val level: String = "A1",
    val roleAi: String = "Alex",
    val roleUser: String = "You",
    val description: String = "",
    val turnsJson: String = "",
    val isCompleted: Boolean = false
)

@Entity(tableName = "quiz_questions")
data class QuizQuestionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val category: String = "General",
    val level: String = "A1",
    val questionType: String = "MULTIPLE_CHOICE",
    val question: String = "",
    val optionsJson: String = "",
    val correctAnswer: String = "",
    val explanationId: String = ""
)

@Entity(tableName = "quiz_results")
data class QuizResultEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val quizCategory: String = "General",
    val score: Int = 0,
    val totalQuestions: Int = 0,
    val xpEarned: Int = 0,
    val timestampMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "translation_histories")
data class TranslationHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val sourceText: String = "",
    val translatedText: String = "",
    val naturalText: String = "",
    val grammarExplanation: String = "",
    val keyVocabulary: String = "",
    val alternativeSentences: String = "",
    val direction: String = "ID_TO_EN",
    val isFavorite: Boolean = false,
    val timestampMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "custom_words")
data class CustomWordEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val word: String = "",
    val translation: String = "",
    val notes: String = "",
    val category: String = "My Words",
    val dateAddedMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "daily_lessons")
data class DailyLessonEntity(
    @PrimaryKey val id: Int = 1,
    val dayNumber: Int = 1,
    val title: String = "",
    val description: String = "",
    val targetMinutes: Int = 15,
    val isCompleted: Boolean = false,
    val xpRewarded: Int = 50
)

@Entity(tableName = "achievements")
data class AchievementEntity(
    @PrimaryKey val id: String = "",
    val title: String = "",
    val description: String = "",
    val iconName: String = "",
    val isUnlocked: Boolean = false,
    val progress: Int = 0,
    val maxProgress: Int = 100,
    val unlockedDateMillis: Long = 0L
)
