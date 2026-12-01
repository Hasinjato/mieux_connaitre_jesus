package mg.sakaaiza.connaitrejesus

import android.app.Application
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import mg.sakaaiza.connaitrejesus.data.local.AppDatabase
import mg.sakaaiza.connaitrejesus.notifications.NotificationHelper

class ConnaitreJesusApp : Application() {

    override fun onCreate() {
        super.onCreate()

        // 1. Initialiser les canaux de notification
        NotificationHelper.createNotificationChannel(this)

        // 2. Pré-charger la base de données Room en arrière-plan
        CoroutineScope(Dispatchers.IO).launch {
            AppDatabase.getInstance(this@ConnaitreJesusApp).meditationDao().getCount()
        }
    }
}
