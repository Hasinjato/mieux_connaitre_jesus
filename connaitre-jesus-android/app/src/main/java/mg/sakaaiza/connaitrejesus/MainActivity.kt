package mg.sakaaiza.connaitrejesus

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.core.content.ContextCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import mg.sakaaiza.connaitrejesus.data.preferences.UserPreferencesRepository
import mg.sakaaiza.connaitrejesus.ui.MainScreen
import mg.sakaaiza.connaitrejesus.ui.theme.ConnaitreJesusTheme
import mg.sakaaiza.connaitrejesus.widget.WidgetUpdater

class MainActivity : ComponentActivity() {

    private val requestNotificationPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { _: Boolean ->
            // Permission accordée ou refusée pour les notifications sur Android 13+
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Vérifier permission POST_NOTIFICATIONS sur Android 13+
        checkNotificationPermission()

        // Mettre à jour les widgets au démarrage de l'appli
        WidgetUpdater.updateAllWidgets(this)

        val initialMeditationId = extractMeditationIdFromIntent(intent)
        val preferencesRepository = UserPreferencesRepository(this)

        setContent {
            val prefs by preferencesRepository.userPreferencesFlow.collectAsState(
                initial = mg.sakaaiza.connaitrejesus.data.preferences.UserPreferences()
            )

            val darkTheme = when (prefs.themeMode) {
                "LIGHT" -> false
                "DARK" -> true
                else -> isSystemInDarkTheme()
            }

            // Gestion dynamique du mode plein écran
            SideEffect {
                val insetsController = WindowCompat.getInsetsController(window, window.decorView)
                if (prefs.isFullscreenEnabled) {
                    insetsController.hide(WindowInsetsCompat.Type.systemBars())
                    insetsController.systemBarsBehavior =
                        WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
                } else {
                    insetsController.show(WindowInsetsCompat.Type.systemBars())
                }
            }

            ConnaitreJesusTheme(darkTheme = darkTheme) {
                MainScreen(initialMeditationId = initialMeditationId)
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
    }

    private fun checkNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                requestNotificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
    }

    private fun extractMeditationIdFromIntent(intent: Intent?): String? {
        if (intent == null) return null
        val data = intent.data
        if (data != null && (data.scheme == "connaitrejesus" || data.scheme == "ouvrezletresor") && data.host == "meditation") {
            return data.getQueryParameter("id")
        }
        return intent.getStringExtra("MEDITATION_ID")
    }
}
