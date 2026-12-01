package mg.sakaaiza.connaitrejesus.alarms

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import mg.sakaaiza.connaitrejesus.data.preferences.UserPreferencesRepository
import mg.sakaaiza.connaitrejesus.widget.WidgetUpdater
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class BootReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val action = intent.action
        if (action == Intent.ACTION_BOOT_COMPLETED ||
            action == Intent.ACTION_TIME_CHANGED ||
            action == Intent.ACTION_TIMEZONE_CHANGED ||
            action == Intent.ACTION_MY_PACKAGE_REPLACED
        ) {
            // Reprogrammer l'alarme selon les préférences utilisateur
            CoroutineScope(Dispatchers.IO).launch {
                val prefsRepo = UserPreferencesRepository(context)
                val prefs = prefsRepo.userPreferencesFlow.first()

                if (prefs.isReminderEnabled) {
                    AlarmScheduler.scheduleDailyReminder(
                        context = context,
                        hour = prefs.reminderHour,
                        minute = prefs.reminderMinute,
                        vibrate = prefs.vibrateEnabled
                    )
                }

                // Mettre à jour les widgets au changement de date / redémarrage
                WidgetUpdater.updateAllWidgets(context)
            }
        }
    }
}
