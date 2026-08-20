package com.example.presentation.navigation

sealed class NavRoutes(val route: String) {
    object Onboarding : NavRoutes("onboarding")
    object PlacementTest : NavRoutes("placement_test")
    object Home : NavRoutes("home")
    object LearnHub : NavRoutes("learn_hub")
    object LearningPath : NavRoutes("learning_path")
    object Vocabulary : NavRoutes("vocabulary")
    object Flashcards : NavRoutes("flashcards/{category}") {
        fun createRoute(category: String = "All") = "flashcards/$category"
    }
    object Grammar : NavRoutes("grammar")
    object GrammarDetail : NavRoutes("grammar_detail/{lessonId}") {
        fun createRoute(lessonId: Int) = "grammar_detail/$lessonId"
    }
    object Reading : NavRoutes("reading")
    object ReadingDetail : NavRoutes("reading_detail/{readingId}") {
        fun createRoute(readingId: Int) = "reading_detail/$readingId"
    }
    object Listening : NavRoutes("listening")
    object PracticeHub : NavRoutes("practice_hub")
    object Quiz : NavRoutes("quiz/{category}") {
        fun createRoute(category: String = "All") = "quiz/$category"
    }
    object Speaking : NavRoutes("speaking")
    object Conversation : NavRoutes("conversation")
    object ConversationDetail : NavRoutes("conversation_detail/{scenarioId}") {
        fun createRoute(scenarioId: Int) = "conversation_detail/$scenarioId"
    }
    object Translate : NavRoutes("translate")
    object Profile : NavRoutes("profile")
    object MyWords : NavRoutes("my_words")
    object Favorites : NavRoutes("favorites")
    object Search : NavRoutes("search")
    object DailyLesson : NavRoutes("daily_lesson/{day}") {
        fun createRoute(day: Int = 1) = "daily_lesson/$day"
    }
}
