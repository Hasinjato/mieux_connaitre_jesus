package mg.sakaaiza.connaitrejesus.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = DeepBlue,                  // #0C4767
    onPrimary = CardWhite,               // Blanc pur pour contraste optimal
    primaryContainer = Color(0xFFD6E8F2),
    onPrimaryContainer = DeepBlue,
    secondary = OliveGreen,              // #566E3D
    onSecondary = CardWhite,
    secondaryContainer = Color(0xFFE2EDD9),
    onSecondaryContainer = OliveGreen,
    tertiary = RadiantOrange,            // #FA7921
    onTertiary = CardWhite,
    tertiaryContainer = Color(0xFFFFECE0),
    onTertiaryContainer = Color(0xFF753205),
    background = CreamBackground,        // #FAF8F5
    onBackground = TextPrimaryLight,
    surface = CreamSurface,
    onSurface = TextPrimaryLight,
    surfaceVariant = CardWhite,
    onSurfaceVariant = TextSecondaryLight,
    outline = DividerLight
)

private val DarkColorScheme = darkColorScheme(
    primary = DeepBlueDarkTheme,
    onPrimary = DarkBackground,
    primaryContainer = DeepBlue,
    onPrimaryContainer = TextPrimaryDark,
    secondary = OliveGreenDarkTheme,
    onSecondary = DarkBackground,
    secondaryContainer = OliveGreen,
    onSecondaryContainer = Color(0xFFD3E7C3),
    tertiary = BrightAmber,              // #FE9920
    onTertiary = DarkBackground,
    tertiaryContainer = Color(0xFF5A3102),
    onTertiaryContainer = BrightAmber,
    background = DarkBackground,         // #07151E
    onBackground = TextPrimaryDark,
    surface = DarkSurface,               // #0D222F
    onSurface = TextPrimaryDark,
    surfaceVariant = DarkCard,           // #132B3A
    onSurfaceVariant = TextSecondaryDark,
    outline = DividerDark
)

@Composable
fun ConnaitreJesusTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.setDecorFitsSystemWindows(window, true)
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        content = content
    )
}
