package app.caregotchi

import app.caregotchi.data.Attack
import app.caregotchi.data.Med
import app.caregotchi.data.Settings
import app.caregotchi.domain.Book
import app.caregotchi.domain.Lang
import app.caregotchi.domain.Letter
import app.caregotchi.domain.Troubles
import app.caregotchi.domain.startOf
import app.caregotchi.domain.today
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/** What was left of a spell (#49), the letter's names for spells (#48), a cold's symptoms (#44), breaks and longer courses (#46). */
class EasedAndBreaksTest {
    @Test fun painFromWorstToWhatWasLeft() {
        assertEquals("", Attack(start = 1).pain)
        assertEquals("7/10", Attack(start = 1, strength = 7).pain)
        assertEquals("7/10", Attack(start = 1, end = 2, strength = 7).pain)
        assertEquals("7 → 2", Attack(start = 1, end = 2, strength = 7, remains = 2).pain)
        assertEquals("7 → 0", Attack(start = 1, end = 2, strength = 7, remains = 0).pain)
    }

    @Test fun theLetterNamesEachTrouble() {
        Lang.ru = true
        assertEquals("Голова болела 2 раза.", Letter.spellWords(listOf("headache", "headache")))
        assertEquals("Нездоровилось 1 раз: спина.", Letter.spellWords(listOf("back")))
        assertEquals("Нездоровилось 3 раза: спина – 2, голова – 1.", Letter.spellWords(listOf("back", "headache", "back")))
        assertEquals("Нездоровилось 1 раз: Колено.", Letter.spellWords(listOf("Колено")))
    }

    @Test fun aColdHasItsOwnSymptoms() {
        val cold = Troubles.symptomsFor("cold", listOf("neck")).map { it.first }
        assertEquals(true, "throat" in cold && "head" in cold && "neck" in cold && "aura" !in cold)
        assertEquals(Troubles.symptoms, Troubles.symptomsFor("migraine", emptyList()))
    }

    @Test fun tenDaysOnTwentyOff() {
        val m = Med(name = "A", times = "480", from = 100, pattern = (List(10) { 2 } + List(20) { 0 }).joinToString(","))
        assertEquals(10 to 20, m.breaks())
        assertEquals(listOf(2, 0, 0, 2), listOf(109L, 110L, 129L, 130L).map { m.halvesOn(it) })
        assertNull(m.copy(pattern = "2,1,0").breaks()); assertNull(m.copy(pattern = "2,2").breaks()); assertNull(m.copy(pattern = "").breaks())
    }

    @Test fun aNewCycleLeavesThePastAlone() {
        val old = Med(id = 1, name = "A", times = "480", from = 100, perDose = 2)
        val off = (List(10) { 2 } + List(20) { 0 }).joinToString(",")
        // breaks from day 150 on, today their first day
        val m = old.withTimes("480", 150, "$off,@10")
        assertEquals(listOf(2, 2, 2, 2, 0, 0, 2), listOf(130L, 149L, 150L, 159L, 160L, 179L, 180L).map { m.halvesOn(it) })
        // the times change on day 155, then the breaks are dropped on day 200: every stretch keeps its own
        val n = m.withTimes("600", 155).withTimes("600", 200, "")
        assertEquals(listOf(2, 2, 0, 0, 2), listOf(149L, 159L, 160L, 179L, 200L).map { n.halvesOn(it) })
        assertEquals(listOf(listOf(480), listOf(480), listOf(600), listOf(600)), listOf(149L, 154L, 155L, 200L).map { n.timesOn(it) })
        // only the times changed: written as before
        assertEquals("150:480", old.withTimes("600", 150).past)
    }

    @Test fun aLongerCourseLeavesNoMissedDosesBehind() {
        val t = today()
        val old = Med(id = 1, name = "A", times = "480,1200", from = t - 20, until = t - 6, created = startOf(t - 20))
        val m = old.copy(until = t + 9).resumed(old, t)
        assertEquals(listOf(480, 1200), m.timesOn(t - 6))
        assertEquals(emptyList<Int>(), m.timesOn(t - 5)); assertEquals(emptyList<Int>(), m.timesOn(t - 1))
        assertEquals(listOf(480, 1200), m.timesOn(t))
        val b = Book(emptyList(), listOf(m), emptyList(), emptyList(), Settings(), startOf(t) + 12 * 3_600_000L)
        assertEquals(listOf(2, 0, 0, 1), listOf(t - 6, t - 5, t - 1, t).map { b.dueOn(m, it).size })
        // the times changed on the day it went on: the gap stays empty
        assertEquals(emptyList<Int>(), m.withTimes("600", t).timesOn(t - 1))
        // still running, or ended only yesterday: nothing to keep
        assertEquals("", old.copy(until = t - 1).let { o -> o.copy(until = t + 5).resumed(o, t).past })
    }
}
