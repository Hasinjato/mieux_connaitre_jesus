package mg.sakaaiza.connaitrejesus.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.RemoteViews
import mg.sakaaiza.connaitrejesus.MainActivity
import mg.sakaaiza.connaitrejesus.R
import mg.sakaaiza.connaitrejesus.data.local.AppDatabase
import mg.sakaaiza.connaitrejesus.utils.DateUtils
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.time.LocalDate

class DailyWidgetLargeProvider : AppWidgetProvider() {

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        for (appWidgetId in appWidgetIds) {
            updateAppWidget(context, appWidgetManager, appWidgetId)
        }
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        if (intent.action == "mg.sakaaiza.connaitrejesus.ACTION_REFRESH_WIDGET" ||
            intent.action == AppWidgetManager.ACTION_APPWIDGET_UPDATE
        ) {
            val appWidgetManager = AppWidgetManager.getInstance(context)
            val thisWidget = ComponentName(context, DailyWidgetLargeProvider::class.java)
            val appWidgetIds = appWidgetManager.getAppWidgetIds(thisWidget)
            onUpdate(context, appWidgetManager, appWidgetIds)
        }
    }

    companion object {
        fun updateAppWidget(
            context: Context,
            appWidgetManager: AppWidgetManager,
            appWidgetId: Int
        ) {
            CoroutineScope(Dispatchers.IO).launch {
                val db = AppDatabase.getInstance(context)
                val todayKey = DateUtils.getTodayKey()
                val meditation = db.meditationDao().getMeditationById(todayKey)

                val views = RemoteViews(context.packageName, R.layout.widget_daily_large)

                val today = LocalDate.now()
                val dateLabel = DateUtils.formatFrenchDate(today.monthValue, today.dayOfMonth).uppercase()
                views.setTextViewText(R.id.widget_date, "MÉDITATION DU JOUR")
                views.setTextViewText(R.id.widget_date2, dateLabel)


                if (meditation != null) {
                    views.setTextViewText(R.id.widget_title, meditation.title)
                    views.setTextViewText(R.id.widget_verse, "« ${meditation.verse} »")
                    views.setTextViewText(R.id.widget_reference, meditation.reference)
                    val snippet = meditation.content.replace("\n", " ").trim()
                    val snippetShort = if (snippet.length > 200) snippet.take(197) + "..." else snippet
                    views.setTextViewText(R.id.widget_snippet, snippetShort)
                } else {
                    views.setTextViewText(R.id.widget_title, "Connaitre Jesus")
                    views.setTextViewText(
                        R.id.widget_verse,
                        "« Venez à moi, vous tous qui êtes fatigués et chargés, et je vous donnerai du repos. »"
                    )
                    views.setTextViewText(R.id.widget_reference, "Matthieu 11:28")
                    views.setTextViewText(
                        R.id.widget_snippet,
                        "Touchez pour ouvrir la méditation spirituelle complète du jour."
                    )
                }

                val intent = Intent(context, MainActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                    data = Uri.parse("connaitrejesus://meditation?id=$todayKey")
                    putExtra("MEDITATION_ID", todayKey)
                }

                val pendingIntent = PendingIntent.getActivity(
                    context,
                    appWidgetId,
                    intent,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )

                views.setOnClickPendingIntent(R.id.widget_root, pendingIntent)

                appWidgetManager.updateAppWidget(appWidgetId, views)
            }
        }
    }
}
