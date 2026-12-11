package app.caregotchi.domain

import app.caregotchi.data.Attack
import app.caregotchi.data.LongState
import app.caregotchi.data.Settings

/** The kind of an episode of a long state (#38) is «st:<state id>»; the symptoms of a day are a mark «sym» with [sub] the state. */
const val STATE = "st:"
const val SYM = "sym"
fun isState(kind: String) = kind.startsWith(STATE)

object States {
    fun of(s: Settings, kind: String): LongState? = s.states.firstOrNull { STATE + it.id == kind }
    fun title(s: Settings, kind: String) = of(s, kind)?.name ?: kind.removePrefix(STATE)

    /** Its episodes, the first first. */
    fun episodes(b: Book, id: String): List<Attack> = b.attacks.filter { it.kind == STATE + id }.sortedBy { it.start }
    /** An episode's last day: its end, or today while it goes on (a long state has no usual length). */
    fun last(b: Book, a: Attack): Long = if (a.end > 0) dayOf(a.end) else b.today
    /** The episode going on now. */
    fun now(b: Book, id: String): Attack? = episodes(b, id).lastOrNull { it.end == 0L }
    fun episodeOn(b: Book, id: String, day: Long): Attack? = episodes(b, id).lastOrNull { day in dayOf(it.start)..last(b, it) }

    /** The symptoms ticked on [day]. */
    fun symptoms(b: Book, id: String, day: Long): List<String> =
        b.marksOn(day).filter { it.kind == SYM && it.sub == id }.maxByOrNull { it.at }?.tags?.split(',')?.map { it.trim() }?.filter { it.isNotEmpty() } ?: emptyList()

    /**
     * Days in a row, up to today (or up to yesterday when today has nothing yet), with some of its symptoms while it is
     * off – three or more and the pet asks whether it is back. «No» hushes it until the symptoms stop and start again.
     */
    fun streak(b: Book, st: LongState): Int {
        if (now(b, st.id) != null) return 0
        val hush = b.s.stateHush[st.id] ?: Long.MIN_VALUE
        var day = if (symptoms(b, st.id, b.today).isNotEmpty()) b.today else b.today - 1
        var n = 0
        while (day > hush && symptoms(b, st.id, day).isNotEmpty() && episodeOn(b, st.id, day) == null) { n++; day-- }
        return n
    }

    /** The first state that seems to be back: it and its streak. */
    fun warning(b: Book): Pair<LongState, Int>? = b.s.states.firstNotNullOfOrNull { st -> streak(b, st).takeIf { it >= WARN }?.let { st to it } }
    const val WARN = 3

    /** Which of its symptoms came most often over [days]. */
    fun often(b: Book, id: String, days: LongRange): List<Pair<String, Int>> =
        days.flatMap { symptoms(b, id, it) }.groupingBy { it }.eachCount().toList().sortedByDescending { it.second }
}
