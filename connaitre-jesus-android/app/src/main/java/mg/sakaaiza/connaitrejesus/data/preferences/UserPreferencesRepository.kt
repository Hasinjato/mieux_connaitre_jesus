package mg.sakaaiza.connaitrejesus.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_preferences")

data class UserPreferences(
    val fontSizeSp: Float = 17f,
    val lineHeightMultiplier: Float = 1.6f,
    val marginPaddingDp: Int = 20,
    val themeMode: String = "SYSTEM", // "SYSTEM", "LIGHT", "DARK"
    val isFullscreenEnabled: Boolean = false,
    val isReminderEnabled: Boolean = false,
    val reminderHour: Int = 7,
    val reminderMinute: Int = 0,
    val vibrateEnabled: Boolean = true,
    val leapYearRule: String = "FEB_28", // "FEB_28" ou "MAR_1"
    val lastOpenedMeditationId: String? = null
)

class UserPreferencesRepository(private val context: Context) {

    private val dataStore = context.dataStore

    companion object {
        val KEY_FONT_SIZE = floatPreferencesKey("font_size_sp")
        val KEY_LINE_HEIGHT = floatPreferencesKey("line_height_multiplier")
        val KEY_MARGIN_PADDING = intPreferencesKey("margin_padding_dp")
        val KEY_THEME_MODE = stringPreferencesKey("theme_mode")
        val KEY_FULLSCREEN_ENABLED = booleanPreferencesKey("fullscreen_enabled")
        val KEY_REMINDER_ENABLED = booleanPreferencesKey("reminder_enabled")
        val KEY_REMINDER_HOUR = intPreferencesKey("reminder_hour")
        val KEY_REMINDER_MINUTE = intPreferencesKey("reminder_minute")
        val KEY_VIBRATE_ENABLED = booleanPreferencesKey("vibrate_enabled")
        val KEY_LEAP_YEAR_RULE = stringPreferencesKey("leap_year_rule")
        val KEY_LAST_OPENED_ID = stringPreferencesKey("last_opened_id")
    }

    val userPreferencesFlow: Flow<UserPreferences> = dataStore.data.map { prefs ->
        UserPreferences(
            fontSizeSp = prefs[KEY_FONT_SIZE] ?: 17f,
            lineHeightMultiplier = prefs[KEY_LINE_HEIGHT] ?: 1.6f,
            marginPaddingDp = prefs[KEY_MARGIN_PADDING] ?: 20,
            themeMode = prefs[KEY_THEME_MODE] ?: "SYSTEM",
            isFullscreenEnabled = prefs[KEY_FULLSCREEN_ENABLED] ?: false,
            isReminderEnabled = prefs[KEY_REMINDER_ENABLED] ?: false,
            reminderHour = prefs[KEY_REMINDER_HOUR] ?: 7,
            reminderMinute = prefs[KEY_REMINDER_MINUTE] ?: 0,
            vibrateEnabled = prefs[KEY_VIBRATE_ENABLED] ?: true,
            leapYearRule = prefs[KEY_LEAP_YEAR_RULE] ?: "FEB_28",
            lastOpenedMeditationId = prefs[KEY_LAST_OPENED_ID]
        )
    }

    suspend fun updateFontSize(fontSizeSp: Float) {
        dataStore.edit { it[KEY_FONT_SIZE] = fontSizeSp }
    }

    suspend fun updateLineHeight(multiplier: Float) {
        dataStore.edit { it[KEY_LINE_HEIGHT] = multiplier }
    }

    suspend fun updateMarginPadding(dp: Int) {
        dataStore.edit { it[KEY_MARGIN_PADDING] = dp }
    }

    suspend fun updateThemeMode(themeMode: String) {
        dataStore.edit { it[KEY_THEME_MODE] = themeMode }
    }

    suspend fun updateFullscreen(enabled: Boolean) {
        dataStore.edit { it[KEY_FULLSCREEN_ENABLED] = enabled }
    }

    suspend fun updateReminderSettings(enabled: Boolean, hour: Int, minute: Int, vibrate: Boolean) {
        dataStore.edit {
            it[KEY_REMINDER_ENABLED] = enabled
            it[KEY_REMINDER_HOUR] = hour
            it[KEY_REMINDER_MINUTE] = minute
            it[KEY_VIBRATE_ENABLED] = vibrate
        }
    }

    suspend fun updateLeapYearRule(rule: String) {
        dataStore.edit { it[KEY_LEAP_YEAR_RULE] = rule }
    }

    suspend fun setLastOpenedMeditationId(id: String) {
        dataStore.edit { it[KEY_LAST_OPENED_ID] = id }
    }
}
