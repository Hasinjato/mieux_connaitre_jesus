package mg.sakaaiza.connaitrejesus.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val selectedIcon: ImageVector, val unselectedIcon: ImageVector) {
    object Home : Screen("home", "Accueil", Icons.Filled.Home, Icons.Outlined.Home)
    object Readings : Screen("readings", "Lectures", Icons.AutoMirrored.Filled.MenuBook, Icons.AutoMirrored.Outlined.MenuBook)
    object Calendar : Screen("calendar", "Calendrier", Icons.Filled.CalendarMonth, Icons.Outlined.CalendarMonth)
    object Favorites : Screen("favorites", "Favoris", Icons.Filled.Bookmark, Icons.Outlined.BookmarkBorder)
    object Settings : Screen("settings", "Paramètres", Icons.Filled.Settings, Icons.Outlined.Settings)

    // Écrans hors barre inférieure
    object Reader : Screen("reader/{meditationId}", "Lecture", Icons.AutoMirrored.Filled.MenuBook, Icons.AutoMirrored.Outlined.MenuBook) {
        fun createRoute(meditationId: String) = "reader/$meditationId"
    }
    object Search : Screen("search", "Recherche", Icons.Filled.Search, Icons.Outlined.Search)
    object Bookmarks : Screen("bookmarks", "Marque-pages", Icons.Filled.CollectionsBookmark, Icons.Outlined.CollectionsBookmark)
}
