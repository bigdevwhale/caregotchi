package app.caregotchi

import app.caregotchi.data.Attack
import app.caregotchi.data.LongState
import app.caregotchi.data.Mark
import app.caregotchi.data.Settings
import app.caregotchi.domain.Book
import app.caregotchi.domain.STATE
import app.caregotchi.domain.SYM
import app.caregotchi.domain.States
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.time.LocalDate
import java.time.ZoneId

/** Long states (#38): symptoms several days running while it is off bring a warning; an episode, a «no» or a gap quiet it. */
class StatesTest {
    private val today = LocalDate.of(2026, 12, 11)
    private fun at(d: Long, h: Int = 20) = LocalDate.ofEpochDay(d).atTime(h, 0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()
    private val t = today.toEpochDay()
    private val st = LongState("dep", "Депрессивный эпизод", listOf("Апатия", "Туман"))
    private fun sym(d: Long, tags: String = "Апатия") = Mark(at = at(d), kind = SYM, sub = "dep", tags = tags)
    private fun book(marks: List<Mark>, attacks: List<Attack> = emptyList(), hush: Map<String, Long> = emptyMap()) =
        Book(marks, emptyList(), attacks, emptyList(), Settings(states = listOf(st), stateHush = hush), now = at(t, 21))

    @Test fun threeDaysRunningWarn() {
        val b = book(listOf(sym(t - 2), sym(t - 1), sym(t)))
        assertEquals(3, States.streak(b, st)); assertEquals("dep", States.warning(b)?.first?.id)
    }

    @Test fun todayNotYetTickedCountsUpToYesterday() = assertEquals(3, States.streak(book(listOf(sym(t - 3), sym(t - 2), sym(t - 1))), st))

    @Test fun aGapBreaksIt() = assertNull(States.warning(book(listOf(sym(t - 3), sym(t - 1), sym(t)))))

    @Test fun anEpisodeOnIsNoWarning() =
        assertNull(States.warning(book(listOf(sym(t - 2), sym(t - 1), sym(t)), listOf(Attack(start = at(t - 2, 9), kind = STATE + "dep")))))

    @Test fun noHushesUntilAfresh() {
        assertNull(States.warning(book(listOf(sym(t - 2), sym(t - 1), sym(t)), hush = mapOf("dep" to t))))
        assertEquals(2, States.streak(book(listOf(sym(t - 1), sym(t)), hush = mapOf("dep" to t - 2)), st))
    }

    @Test fun symptomsOfADay() {
        val b = book(listOf(sym(t, "Апатия,Туман")))
        assertEquals(listOf("Апатия", "Туман"), States.symptoms(b, "dep", t))
        assertEquals(listOf("Апатия" to 1, "Туман" to 1), States.often(b, "dep", (t - 6)..t))
    }
}
