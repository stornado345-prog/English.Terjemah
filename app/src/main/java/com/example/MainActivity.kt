package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.outlined.Chat
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.presentation.navigation.NavRoutes
import com.example.presentation.screens.daily.DailyLessonScreen
import com.example.presentation.screens.favorites.FavoritesScreen
import com.example.presentation.screens.home.HomeScreen
import com.example.presentation.screens.learn.LearnHubScreen
import com.example.presentation.screens.learn.grammar.GrammarDetailScreen
import com.example.presentation.screens.learn.grammar.GrammarScreen
import com.example.presentation.screens.learn.listening.ListeningScreen
import com.example.presentation.screens.learn.path.LearningPathScreen
import com.example.presentation.screens.learn.reading.ReadingDetailScreen
import com.example.presentation.screens.learn.reading.ReadingScreen
import com.example.presentation.screens.learn.vocabulary.FlashcardScreen
import com.example.presentation.screens.learn.vocabulary.VocabularyScreen
import com.example.presentation.screens.mywords.MyWordsScreen
import com.example.presentation.screens.onboarding.OnboardingScreen
import com.example.presentation.screens.onboarding.PlacementTestScreen
import com.example.presentation.screens.practice.PracticeHubScreen
import com.example.presentation.screens.practice.conversation.ConversationDetailScreen
import com.example.presentation.screens.practice.conversation.ConversationScreen
import com.example.presentation.screens.practice.quiz.QuizScreen
import com.example.presentation.screens.practice.speaking.SpeakingScreen
import com.example.presentation.screens.profile.ProfileScreen
import com.example.presentation.screens.search.SearchScreen
import com.example.presentation.screens.translate.TranslateScreen
import com.example.presentation.viewmodel.EnglishFlowViewModel
import com.example.ui.theme.EnglishFlowTheme

data class BottomNavItem(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EnglishFlowTheme {
                val viewModel: EnglishFlowViewModel = viewModel()
                val navController = rememberNavController()
                val userProfile by viewModel.userProfile.collectAsState()

                val bottomNavItems = listOf(
                    BottomNavItem(NavRoutes.Home.route, "Home", Icons.Filled.Home, Icons.Outlined.Home, "bottom_nav_home"),
                    BottomNavItem(NavRoutes.LearnHub.route, "Learn", Icons.Filled.School, Icons.Outlined.School, "bottom_nav_learn"),
                    BottomNavItem(NavRoutes.PracticeHub.route, "Practice", Icons.Filled.Chat, Icons.Outlined.Chat, "bottom_nav_practice"),
                    BottomNavItem(NavRoutes.Translate.route, "Translate", Icons.Filled.Translate, Icons.Outlined.Translate, "bottom_nav_translate"),
                    BottomNavItem(NavRoutes.Profile.route, "Profile", Icons.Filled.Person, Icons.Outlined.Person, "bottom_nav_profile")
                )

                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                val isBottomBarVisible = bottomNavItems.any { it.route == currentRoute }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        AnimatedVisibility(
                            visible = isBottomBarVisible,
                            enter = fadeIn(),
                            exit = fadeOut()
                        ) {
                            NavigationBar(
                                containerColor = MaterialTheme.colorScheme.surface,
                                tonalElevation = 8.dp
                            ) {
                                bottomNavItems.forEach { item ->
                                    val selected = currentRoute == item.route
                                    NavigationBarItem(
                                        selected = selected,
                                        onClick = {
                                            if (currentRoute != item.route) {
                                                navController.navigate(item.route) {
                                                    popUpTo(navController.graph.findStartDestination().id) {
                                                        saveState = true
                                                    }
                                                    launchSingleTop = true
                                                    restoreState = true
                                                }
                                            }
                                        },
                                        icon = {
                                            Icon(
                                                imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                                contentDescription = item.label
                                            )
                                        },
                                        label = {
                                            Text(
                                                text = item.label,
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
                                            )
                                        },
                                        colors = NavigationBarItemDefaults.colors(
                                            selectedIconColor = MaterialTheme.colorScheme.primary,
                                            selectedTextColor = MaterialTheme.colorScheme.primary,
                                            indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                        ),
                                        modifier = Modifier.testTag(item.testTag)
                                    )
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = if (userProfile?.isOnboarded == true) NavRoutes.Home.route else NavRoutes.Onboarding.route,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        // Onboarding
                        composable(NavRoutes.Onboarding.route) {
                            OnboardingScreen(
                                onComplete = { name, level, goal, minutes ->
                                    viewModel.completeOnboarding(name, level, goal, minutes)
                                    navController.navigate(NavRoutes.Home.route) {
                                        popUpTo(NavRoutes.Onboarding.route) { inclusive = true }
                                    }
                                },
                                onTakePlacementTest = {
                                    navController.navigate(NavRoutes.PlacementTest.route)
                                }
                            )
                        }

                        // Placement Test
                        composable(NavRoutes.PlacementTest.route) {
                            PlacementTestScreen(
                                onTestFinished = { diagnosedLevel ->
                                    viewModel.completeOnboarding(
                                        name = userProfile?.name ?: "Siswa EnglishFlow",
                                        level = diagnosedLevel,
                                        goal = userProfile?.targetGoal ?: "Daily Conversation",
                                        minutes = userProfile?.dailyGoalMinutes ?: 15
                                    )
                                    navController.navigate(NavRoutes.Home.route) {
                                        popUpTo(NavRoutes.PlacementTest.route) { inclusive = true }
                                    }
                                },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        // Home Tab
                        composable(NavRoutes.Home.route) {
                            HomeScreen(
                                viewModel = viewModel,
                                onNavigateToLearn = { navController.navigate(NavRoutes.LearnHub.route) },
                                onNavigateToPractice = { navController.navigate(NavRoutes.PracticeHub.route) },
                                onNavigateToTranslate = { navController.navigate(NavRoutes.Translate.route) },
                                onNavigateToFlashcards = { category ->
                                    navController.navigate(NavRoutes.Flashcards.createRoute(category))
                                },
                                onNavigateToDailyLesson = { lessonId ->
                                    navController.navigate(NavRoutes.DailyLesson.createRoute(lessonId))
                                },
                                onNavigateToSpeaking = { navController.navigate(NavRoutes.Speaking.route) },
                                onNavigateToConversation = { navController.navigate(NavRoutes.Conversation.route) },
                                onNavigateToQuiz = { category ->
                                    navController.navigate(NavRoutes.Quiz.createRoute(category))
                                },
                                onNavigateToSearch = { navController.navigate(NavRoutes.Search.route) }
                            )
                        }

                        // Learn Hub Tab
                        composable(NavRoutes.LearnHub.route) {
                            LearnHubScreen(
                                viewModel = viewModel,
                                onNavigateToVocabulary = { navController.navigate(NavRoutes.Vocabulary.route) },
                                onNavigateToGrammar = { navController.navigate(NavRoutes.Grammar.route) },
                                onNavigateToReading = { navController.navigate(NavRoutes.Reading.route) },
                                onNavigateToListening = { navController.navigate(NavRoutes.Listening.route) },
                                onNavigateToPath = { navController.navigate(NavRoutes.LearningPath.route) },
                                onNavigateToSearch = { navController.navigate(NavRoutes.Search.route) }
                            )
                        }

                        // Learning Path Roadmap
                        composable(NavRoutes.LearningPath.route) {
                            LearningPathScreen(
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() },
                                onNavigateToLesson = { navController.navigate(NavRoutes.LearnHub.route) }
                            )
                        }

                        // Vocabulary Screen
                        composable(NavRoutes.Vocabulary.route) {
                            VocabularyScreen(
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() },
                                onStartFlashcards = { category ->
                                    navController.navigate(NavRoutes.Flashcards.createRoute(category))
                                }
                            )
                        }

                        // Flashcards Screen
                        composable(
                            route = NavRoutes.Flashcards.route,
                            arguments = listOf(navArgument("category") { type = NavType.StringType; defaultValue = "All" })
                        ) { backStackEntry ->
                            val category = backStackEntry.arguments?.getString("category") ?: "All"
                            FlashcardScreen(
                                category = category,
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        // Grammar Lessons Screen
                        composable(NavRoutes.Grammar.route) {
                            GrammarScreen(
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() },
                                onLessonSelected = { lessonId ->
                                    navController.navigate(NavRoutes.GrammarDetail.createRoute(lessonId))
                                }
                            )
                        }

                        // Grammar Detail Screen
                        composable(
                            route = NavRoutes.GrammarDetail.route,
                            arguments = listOf(navArgument("lessonId") { type = NavType.IntType })
                        ) { backStackEntry ->
                            val lessonId = backStackEntry.arguments?.getInt("lessonId") ?: 1
                            GrammarDetailScreen(
                                lessonId = lessonId,
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        // Reading Screen
                        composable(NavRoutes.Reading.route) {
                            ReadingScreen(
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() },
                                onReadingSelected = { readingId ->
                                    navController.navigate(NavRoutes.ReadingDetail.createRoute(readingId))
                                }
                            )
                        }

                        // Reading Detail Screen
                        composable(
                            route = NavRoutes.ReadingDetail.route,
                            arguments = listOf(navArgument("readingId") { type = NavType.IntType })
                        ) { backStackEntry ->
                            val readingId = backStackEntry.arguments?.getInt("readingId") ?: 1
                            ReadingDetailScreen(
                                readingId = readingId,
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        // Listening Screen
                        composable(NavRoutes.Listening.route) {
                            ListeningScreen(
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        // Practice Hub Tab
                        composable(NavRoutes.PracticeHub.route) {
                            PracticeHubScreen(
                                viewModel = viewModel,
                                onNavigateToQuiz = { category ->
                                    navController.navigate(NavRoutes.Quiz.createRoute(category))
                                },
                                onNavigateToSpeaking = { navController.navigate(NavRoutes.Speaking.route) },
                                onNavigateToConversation = { navController.navigate(NavRoutes.Conversation.route) },
                                onNavigateToFlashcards = { navController.navigate(NavRoutes.Flashcards.createRoute("All")) },
                                onNavigateToSearch = { navController.navigate(NavRoutes.Search.route) }
                            )
                        }

                        // Quiz Screen
                        composable(
                            route = NavRoutes.Quiz.route,
                            arguments = listOf(navArgument("category") { type = NavType.StringType; defaultValue = "All" })
                        ) { backStackEntry ->
                            val category = backStackEntry.arguments?.getString("category") ?: "All"
                            QuizScreen(
                                category = category,
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        // Speaking Practice Screen
                        composable(NavRoutes.Speaking.route) {
                            SpeakingScreen(
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        // Conversation List Screen
                        composable(NavRoutes.Conversation.route) {
                            ConversationScreen(
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() },
                                onScenarioSelected = { scenarioId ->
                                    navController.navigate(NavRoutes.ConversationDetail.createRoute(scenarioId))
                                }
                            )
                        }

                        // Conversation Detail Screen
                        composable(
                            route = NavRoutes.ConversationDetail.route,
                            arguments = listOf(navArgument("scenarioId") { type = NavType.IntType })
                        ) { backStackEntry ->
                            val scenarioId = backStackEntry.arguments?.getInt("scenarioId") ?: 1
                            ConversationDetailScreen(
                                scenarioId = scenarioId,
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        // Translate Tab
                        composable(NavRoutes.Translate.route) {
                            TranslateScreen(
                                viewModel = viewModel,
                                onNavigateToSearch = { navController.navigate(NavRoutes.Search.route) }
                            )
                        }

                        // Profile Tab
                        composable(NavRoutes.Profile.route) {
                            ProfileScreen(
                                viewModel = viewModel,
                                onNavigateToMyWords = { navController.navigate(NavRoutes.MyWords.route) },
                                onNavigateToFavorites = { navController.navigate(NavRoutes.Favorites.route) },
                                onNavigateToSearch = { navController.navigate(NavRoutes.Search.route) }
                            )
                        }

                        // My Words Screen
                        composable(NavRoutes.MyWords.route) {
                            MyWordsScreen(
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        // Favorites Screen
                        composable(NavRoutes.Favorites.route) {
                            FavoritesScreen(
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() },
                                onGrammarSelected = { id ->
                                    navController.navigate(NavRoutes.GrammarDetail.createRoute(id))
                                }
                            )
                        }

                        // Search Screen
                        composable(NavRoutes.Search.route) {
                            SearchScreen(
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() },
                                onGrammarSelected = { id ->
                                    navController.navigate(NavRoutes.GrammarDetail.createRoute(id))
                                },
                                onConversationSelected = { id ->
                                    navController.navigate(NavRoutes.ConversationDetail.createRoute(id))
                                }
                            )
                        }

                        // Daily Lesson Screen
                        composable(
                            route = NavRoutes.DailyLesson.route,
                            arguments = listOf(navArgument("day") { type = NavType.IntType; defaultValue = 1 })
                        ) { backStackEntry ->
                            val day = backStackEntry.arguments?.getInt("day") ?: 1
                            DailyLessonScreen(
                                lessonId = day,
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
