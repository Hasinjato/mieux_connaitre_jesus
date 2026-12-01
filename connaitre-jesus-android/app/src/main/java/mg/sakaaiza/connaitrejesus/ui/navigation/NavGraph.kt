package mg.sakaaiza.connaitrejesus.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import mg.sakaaiza.connaitrejesus.data.local.AppDatabase
import mg.sakaaiza.connaitrejesus.data.preferences.UserPreferencesRepository
import mg.sakaaiza.connaitrejesus.data.repository.MeditationRepository
import mg.sakaaiza.connaitrejesus.ui.bookmarks.BookmarksScreen
import mg.sakaaiza.connaitrejesus.ui.calendar.CalendarScreen
import mg.sakaaiza.connaitrejesus.ui.favorites.FavoritesScreen
import mg.sakaaiza.connaitrejesus.ui.home.HomeScreen
import mg.sakaaiza.connaitrejesus.ui.reader.ReaderScreen
import mg.sakaaiza.connaitrejesus.ui.readings.ReadingsScreen
import mg.sakaaiza.connaitrejesus.ui.search.SearchScreen
import mg.sakaaiza.connaitrejesus.ui.settings.SettingsScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    initialMeditationId: String? = null
) {
    val context = LocalContext.current
    val database = AppDatabase.getInstance(context)
    val repository = MeditationRepository(database, context)
    val preferencesRepository = UserPreferencesRepository(context)

    val startDestination = if (initialMeditationId != null) {
        Screen.Reader.createRoute(initialMeditationId)
    } else {
        Screen.Home.route
    }

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                repository = repository,
                onNavigateToReader = { id -> navController.navigate(Screen.Reader.createRoute(id)) },
                onNavigateToSearch = { navController.navigate(Screen.Search.route) },
                onNavigateToBookmarks = { navController.navigate(Screen.Bookmarks.route) },
                onNavigateToCalendar = { navController.navigate(Screen.Calendar.route) }
            )
        }

        composable(Screen.Readings.route) {
            ReadingsScreen(
                repository = repository,
                onNavigateToReader = { id -> navController.navigate(Screen.Reader.createRoute(id)) }
            )
        }

        composable(Screen.Calendar.route) {
            CalendarScreen(
                repository = repository,
                onNavigateToReader = { id -> navController.navigate(Screen.Reader.createRoute(id)) }
            )
        }

        composable(Screen.Favorites.route) {
            FavoritesScreen(
                repository = repository,
                onNavigateToReader = { id -> navController.navigate(Screen.Reader.createRoute(id)) }
            )
        }

        composable(Screen.Settings.route) {
            SettingsScreen(preferencesRepository = preferencesRepository)
        }

        composable(
            route = Screen.Reader.route,
            arguments = listOf(navArgument("meditationId") { type = NavType.StringType })
        ) { backStackEntry ->
            val meditationId = backStackEntry.arguments?.getString("meditationId") ?: "01-01"
            ReaderScreen(
                meditationId = meditationId,
                repository = repository,
                preferencesRepository = preferencesRepository,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToMeditation = { newId ->
                    navController.navigate(Screen.Reader.createRoute(newId)) {
                        popUpTo(Screen.Reader.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Search.route) {
            SearchScreen(
                repository = repository,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToReader = { id -> navController.navigate(Screen.Reader.createRoute(id)) }
            )
        }

        composable(Screen.Bookmarks.route) {
            BookmarksScreen(
                repository = repository,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToReader = { id -> navController.navigate(Screen.Reader.createRoute(id)) }
            )
        }
    }
}
