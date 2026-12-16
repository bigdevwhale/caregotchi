package app.caregotchi

import app.caregotchi.data.Mark
import app.caregotchi.data.Settings
import app.caregotchi.domain.Book
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate
import java.time.ZoneId

/** Water drunk late in the evening is not lost at midnight (#41). */
class WaterNightTest {
    private val day = LocalDate.of(2026, 12, 10)
    private fun at(d: LocalDate, h: Int, m: Int = 0) = d.atTime(h, m).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()

    @Test fun midnightKeepsTheEveningWater() {
        val s = Settings()
        val ms = (0 until s.waterGoal).map { Mark(at = at(day, 9 + it, 0).coerceAtMost(at(day, 23, 55)), kind = "water") }
        val before = Book(ms, emptyList(), emptyList(), emptyList(), s, now = at(day, 23, 58)).needs.water
        val after = Book(ms, emptyList(), emptyList(), emptyList(), s, now = at(day.plusDays(1), 0, 5)).needs.water
        assertEquals(1.0, before, 1e-6)
        assertEquals(1.0, after, 1e-6)
        // once the morning comes, a new day of water begins
        val morning = Book(ms + Mark(at = at(day.plusDays(1), 7), kind = "wake"), emptyList(), emptyList(), emptyList(), s, now = at(day.plusDays(1), 7, 5)).needs.water
        assertTrue(morning < 0.5)
    }
}
