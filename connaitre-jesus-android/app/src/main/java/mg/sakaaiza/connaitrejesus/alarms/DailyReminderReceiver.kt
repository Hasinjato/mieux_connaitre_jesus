package mg.sakaaiza.connaitrejesus.alarms

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import mg.sakaaiza.connaitrejesus.notifications.NotificationHelper

class DailyReminderReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val vibrate = intent.getBooleanExtra("VIBRATE", true)
        val hour = intent.getIntExtra("HOUR", 7)
        val minute = intent.getIntExtra("MINUTE", 0)

        // 1. Déclencher la notification du jour avec la méditation correspondante
        NotificationHelper.showDailyNotification(context, vibrate)

        // 2. Reprogrammer pour le jour suivant à la même heure
        AlarmScheduler.scheduleDailyReminder(context, hour, minute, vibrate)
    }
}
