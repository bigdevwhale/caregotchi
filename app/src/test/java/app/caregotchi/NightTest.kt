package app.caregotchi

import app.caregotchi.data.Mark
import app.caregotchi.data.Settings
import app.caregotchi.domain.Book
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate
import java.time.ZoneId

/** A broken night counts all its pieces of sleep (#39). */
class NightTest {
    private val day = LocalDate.of(2026, 12, 10)
    private fun at(d: LocalDate, h: Int, m: Int = 0) = d.atTime(h, m).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()
    private fun book(vararg ms: Mark) = Book(ms.toList(), emptyList(), emptyList(), emptyList(), Settings(), now = at(day, 20))

    @Test fun wholeNight() {
        val b = book(Mark(at = at(day.minusDays(1), 23), kind = "sleep"), Mark(at = at(day, 7), kind = "wake"))
        val d = b.care(day.toEpochDay())!!
        assertEquals(8.0, d.slept, 1e-6); assertEquals(0, d.breaks); assertEquals(7 * 60, d.wokeAt)
    }

    @Test fun brokenNightAddsUp() {
        val b = book(
            Mark(at = at(day.minusDays(1), 23), kind = "sleep"), Mark(at = at(day, 3), kind = "wake"),
            Mark(at = at(day, 4), kind = "sleep"), Mark(at = at(day, 7, 30), kind = "wake"),
        )
        val d = b.care(day.toEpochDay())!!
        assertEquals(7.5, d.slept, 1e-6); assertEquals(1, d.breaks); assertEquals(7 * 60 + 30, d.wokeAt)
    }

    @Test fun wokeBeforeMidnight() {
        val b = book(
            Mark(at = at(day.minusDays(1), 22), kind = "sleep"), Mark(at = at(day.minusDays(1), 23, 30), kind = "wake"),
            Mark(at = at(day, 0, 30), kind = "sleep"), Mark(at = at(day, 3), kind = "wake"),
            Mark(at = at(day, 3, 20), kind = "sleep"), Mark(at = at(day, 7), kind = "wake"),
        )
        val d = b.care(day.toEpochDay())!!
        assertEquals(1.5 + 2.5 + 3 + 2.0 / 3, d.slept, 1e-6); assertEquals(2, d.breaks)
    }

    @Test fun afternoonNapIsNotTheNight() {
        val b = book(
            Mark(at = at(day.minusDays(1), 23), kind = "sleep"), Mark(at = at(day, 7), kind = "wake"),
            Mark(at = at(day, 14), kind = "sleep"), Mark(at = at(day, 15), kind = "wake"),
        )
        assertEquals(8.0, b.care(day.toEpochDay())!!.slept, 1e-6)
    }
}
