package mg.sakaaiza.connaitrejesus

import mg.sakaaiza.connaitrejesus.utils.DateUtils
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class DateUtilsTest {

    @Test
    fun testFrenchMonthNames() {
        assertEquals("Janvier", DateUtils.getMonthName(1))
        assertEquals("Février", DateUtils.getMonthName(2))
        assertEquals("Décembre", DateUtils.getMonthName(12))
    }

    @Test
    fun testFormatFrenchDate() {
        assertEquals("1er janvier", DateUtils.formatFrenchDate(1, 1))
        assertEquals("15 mars", DateUtils.formatFrenchDate(3, 15))
        assertEquals("31 décembre", DateUtils.formatFrenchDate(12, 31))
    }

    @Test
    fun testCircularNextDay() {
        assertEquals("01-02", DateUtils.getNextDayKey("01-01"))
        assertEquals("02-01", DateUtils.getNextDayKey("01-31"))
        assertEquals("03-01", DateUtils.getNextDayKey("02-28"))
        // Wrap around fin d'année vers début d'année
        assertEquals("01-01", DateUtils.getNextDayKey("12-31"))
    }

    @Test
    fun testCircularPreviousDay() {
        assertEquals("01-01", DateUtils.getPreviousDayKey("01-02"))
        assertEquals("01-31", DateUtils.getPreviousDayKey("02-01"))
        // Wrap around 1er janvier vers 31 décembre
        assertEquals("12-31", DateUtils.getPreviousDayKey("01-01"))
    }

    @Test
    fun testLeapYearBehavior() {
        val leapDate = LocalDate.of(2024, 2, 29)
        // Règle par défaut : prolonger le 28 février
        assertEquals("02-28", DateUtils.getTodayKey("FEB_28", leapDate))
        // Règle alternative : anticiper le 1er mars
        assertEquals("03-01", DateUtils.getTodayKey("MAR_1", leapDate))
    }

    @Test
    fun testTotalDaysCount() {
        var totalDays = 0
        for (m in 1..12) {
            totalDays += DateUtils.getDaysInMonth(m)
        }
        assertEquals(365, totalDays)
    }
}
