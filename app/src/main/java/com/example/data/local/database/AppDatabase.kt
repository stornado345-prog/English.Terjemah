package com.example.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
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
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        UserProfileEntity::class,
        VocabularyEntity::class,
        GrammarLessonEntity::class,
        ReadingLessonEntity::class,
        ConversationScenarioEntity::class,
        QuizQuestionEntity::class,
        QuizResultEntity::class,
        TranslationHistoryEntity::class,
        CustomWordEntity::class,
        DailyLessonEntity::class,
        AchievementEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun appDao(): AppDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "englishflow_database"
                )
                    .addCallback(object : Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            // Prepopulate on background coroutine
                            INSTANCE?.let { database ->
                                CoroutineScope(Dispatchers.IO).launch {
                                    populateInitialData(database.appDao())
                                }
                            }
                        }
                    })
                    .build()
                INSTANCE = instance
                instance
            }
        }

        suspend fun populateInitialData(dao: AppDao) {
            dao.insertOrUpdateProfile(InitialContentData.getDefaultProfile())
            dao.insertVocabularies(InitialContentData.getInitialVocabularies())
            dao.insertGrammarLessons(InitialContentData.getInitialGrammarLessons())
            dao.insertReadingLessons(InitialContentData.getInitialReadingLessons())
            dao.insertConversations(InitialContentData.getInitialConversations())
            dao.insertQuizQuestions(InitialContentData.getInitialQuizQuestions())
            dao.insertDailyLessons(InitialContentData.getInitialDailyLessons())
            dao.insertAchievements(InitialContentData.getInitialAchievements())

            // Initial translation history item
            dao.insertTranslation(
                TranslationHistoryEntity(
                    sourceText = "Saya sudah tinggal di Jakarta selama lima tahun.",
                    translatedText = "I have lived in Jakarta for five years.",
                    naturalText = "I've been living in Jakarta for five years now.",
                    grammarExplanation = "'have lived' menggunakan Present Perfect Tense karena kegiatan dimulai di masa lalu dan masih berlangsung hingga saat ini.",
                    keyVocabulary = "lived (tinggal), for five years (selama lima tahun)",
                    alternativeSentences = "I have been residing in Jakarta for 5 years.|I moved to Jakarta five years ago.",
                    direction = "ID_TO_EN",
                    isFavorite = true
                )
            )
        }
    }
}
