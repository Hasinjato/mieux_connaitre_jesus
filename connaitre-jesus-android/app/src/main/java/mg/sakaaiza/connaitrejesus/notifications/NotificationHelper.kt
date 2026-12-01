package mg.sakaaiza.connaitrejesus.notifications

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.widget.RemoteViews
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import mg.sakaaiza.connaitrejesus.MainActivity
import mg.sakaaiza.connaitrejesus.R
import mg.sakaaiza.connaitrejesus.data.local.AppDatabase
import mg.sakaaiza.connaitrejesus.utils.DateUtils
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.time.LocalDate

object NotificationHelper {

    const val CHANNEL_ID = "daily_meditation_channel"
    const val NOTIFICATION_ID = 1001

    fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = context.getString(R.string.channel_reminder_name)
            val descriptionText = context.getString(R.string.channel_reminder_desc)
            val importance = NotificationManager.IMPORTANCE_DEFAULT
            val channel = NotificationChannel(CHANNEL_ID, name, importance).apply {
                description = descriptionText
                enableVibration(true)
            }
            val notificationManager: NotificationManager =
                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    fun showDailyNotification(context: Context, vibrate: Boolean = true) {
        CoroutineScope(Dispatchers.IO).launch {
            val db = AppDatabase.getInstance(context)
            val todayKey = DateUtils.getTodayKey()
            val meditation = db.meditationDao().getMeditationById(todayKey)

            val title = meditation?.title ?: context.getString(R.string.notification_title)
            val verseText = meditation?.verse?.let { "« $it »" } 
                ?: "Prenez quelques minutes avec la Parole de Dieu et découvrez la méditation d'aujourd'hui."
            val reference = meditation?.reference ?: "Connaitre Jesus"

            val contentText = if (reference.isNotEmpty()) "$verseText — $reference" else verseText

            // Intent pour ouvrir directement la méditation du jour
            val intent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                data = Uri.parse("connaitrejesus://meditation?id=$todayKey")
                putExtra("MEDITATION_ID", todayKey)
            }

            val pendingIntent = PendingIntent.getActivity(
                context,
                0,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            val today = LocalDate.now()
            val dateLabel = DateUtils.formatFrenchDate(today.monthValue, today.dayOfMonth).uppercase()

            // 1. Vue réduite personnalisée (Collapsed) avec icône Leading et Trailing
            val collapsedView = RemoteViews(context.packageName, R.layout.notification_custom_collapsed).apply {
                setImageViewResource(R.id.notification_leading_icon, R.drawable.ic_notification_leading)
                setImageViewResource(R.id.notification_trailing_icon, R.drawable.ic_arrow_forward)
                setTextViewText(R.id.notification_app_title, "CONNAÎTRE JÉSUS • $dateLabel")
                setTextViewText(R.id.notification_title, title)
                setTextViewText(R.id.notification_text, if (meditation != null) "« ${meditation.verse} »" else contentText)
                setOnClickPendingIntent(R.id.notification_trailing_icon, pendingIntent)
            }

            // 2. Vue étendue personnalisée (Expanded) avec icône Leading, Verset et Trailing
            val expandedView = RemoteViews(context.packageName, R.layout.notification_custom_expanded).apply {
                setImageViewResource(R.id.notification_leading_icon, R.drawable.ic_notification_leading)
                setImageViewResource(R.id.notification_trailing_icon, R.drawable.ic_arrow_forward)
                setTextViewText(R.id.notification_app_title, "CONNAÎTRE JÉSUS • $dateLabel")
                setTextViewText(R.id.notification_title, title)
                setTextViewText(R.id.notification_verse, if (meditation != null) "« ${meditation.verse} »" else verseText)
                setTextViewText(R.id.notification_reference, reference)
                setOnClickPendingIntent(R.id.notification_trailing_icon, pendingIntent)
            }

            val builder = NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_book_sample)
                .setSubText("Connaitre Jesus")
                .setContentTitle(title)
                .setContentText(contentText)
                .setCustomContentView(collapsedView)
                .setCustomBigContentView(expandedView)
                .setStyle(NotificationCompat.DecoratedCustomViewStyle())
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true)
                .addAction(
                    R.drawable.ic_arrow_forward,
                    context.getString(R.string.notification_action_read),
                    pendingIntent
                )

            if (vibrate) {
                builder.setVibrate(longArrayOf(0, 250, 150, 250))
            }

            try {
                val notificationManager = NotificationManagerCompat.from(context)
                notificationManager.notify(NOTIFICATION_ID, builder.build())
            } catch (e: SecurityException) {
                // Permission POST_NOTIFICATIONS non accordée sur Android 13+
                e.printStackTrace()
            }
        }
    }
}
