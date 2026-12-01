package mg.sakaaiza.connaitrejesus.utils

import java.time.LocalDate
import java.time.Month
import java.time.format.DateTimeFormatter
import java.util.Locale

object DateUtils {

    private val FRENCH_MONTH_NAMES = arrayOf(
        "Janvier", "Février", "Mars", "Avril", "Mai", "Juin",
        "Juillet", "Août", "Septembre", "Octobre", "Novembre", "Décembre"
    )

    fun getMonthName(monthNumber: Int): String {
        return if (monthNumber in 1..12) {
            FRENCH_MONTH_NAMES[monthNumber - 1]
        } else ""
    }

    /**
     * Retourne la clé de calendrier "MM-dd" pour la date courante,
     * en gérant explicitement le cas du 29 février pour les années bissextiles.
     */
    fun getTodayKey(leapYearRule: String = "FEB_28", today: LocalDate = LocalDate.now()): String {
        val month = today.monthValue
        val day = today.dayOfMonth

        if (month == 2 && day == 29) {
            return if (leapYearRule == "MAR_1") "03-01" else "02-28"
        }

        return String.format(Locale.ROOT, "%02d-%02d", month, day)
    }

    /**
     * Formate une date en chaîne française élégante : ex. "1er janvier", "12 octobre".
     */
    fun formatFrenchDate(month: Int, day: Int): String {
        val dayStr = if (day == 1) "1er" else day.toString()
        val monthName = getMonthName(month).lowercase(Locale.FRENCH)
        return "$dayStr $monthName"
    }

    fun formatFrenchDateFull(date: LocalDate): String {
        val formatter = DateTimeFormatter.ofPattern("EEEE d MMMM yyyy", Locale.FRENCH)
        val formatted = date.format(formatter)
        return formatted.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.FRENCH) else it.toString() }
    }

    /**
     * Calcule la clé du jour suivant avec transition circulaire (31 décembre -> 1er janvier).
     */
    fun getNextDayKey(currentKey: String): String {
        val parts = currentKey.split("-")
        if (parts.size != 2) return "01-01"
        val m = parts[0].toIntOrNull() ?: 1
        val d = parts[1].toIntOrNull() ?: 1

        val maxDays = getDaysInMonth(m)
        return if (d < maxDays) {
            String.format(Locale.ROOT, "%02d-%02d", m, d + 1)
        } else {
            val nextMonth = if (m == 12) 1 else m + 1
            String.format(Locale.ROOT, "%02d-01", nextMonth)
        }
    }

    /**
     * Calcule la clé du jour précédent avec transition circulaire (1er janvier -> 31 décembre).
     */
    fun getPreviousDayKey(currentKey: String): String {
        val parts = currentKey.split("-")
        if (parts.size != 2) return "01-01"
        val m = parts[0].toIntOrNull() ?: 1
        val d = parts[1].toIntOrNull() ?: 1

        return if (d > 1) {
            String.format(Locale.ROOT, "%02d-%02d", m, d - 1)
        } else {
            val prevMonth = if (m == 1) 12 else m - 1
            val prevDays = getDaysInMonth(prevMonth)
            String.format(Locale.ROOT, "%02d-%02d", prevMonth, prevDays)
        }
    }

    /**
     * Nombre de jours par mois dans le livre (année normale de 365 jours).
     */
    fun getDaysInMonth(month: Int): Int {
        return when (month) {
            1 -> 31
            2 -> 28 // Le livre contient 28 méditations en février
            3 -> 31
            4 -> 30
            5 -> 31
            6 -> 30
            7 -> 31
            8 -> 31
            9 -> 30
            10 -> 31
            11 -> 30
            12 -> 31
            else -> 30
        }
    }
}
