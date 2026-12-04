package app.caregotchi.ui.diary

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import app.caregotchi.domain.Troubles
import app.caregotchi.domain.dayOf
import app.caregotchi.domain.fmt1
import app.caregotchi.domain.today
import app.caregotchi.domain.tr
import app.caregotchi.domain.weekStart
import app.caregotchi.ui.Data
import app.caregotchi.ui.components.Art
import app.caregotchi.ui.components.Segments
import app.caregotchi.ui.theme.C
import app.caregotchi.ui.theme.T
import java.time.LocalDate

/**
 * The numbers (#32): this week or this month at a glance – how often each trouble came, how many days the water
 * was enough, the medicine, sleep, moving, and your own kinds of care.
 */
@Composable
fun Numbers(d: Data) {
    var span by rememberSaveable { mutableIntStateOf(0) }
    val now = today()
    val from = if (span == 0) weekStart(now) else LocalDate.ofEpochDay(now).withDayOfMonth(1).toEpochDay()
    val b = d.book
    val first = maxOf(from, b.days.firstOrNull()?.day ?: now)
    val days = (first..now).mapNotNull { b.care(it) }
    val n = days.size.coerceAtLeast(1)
    Segments(listOf(tr("Эта неделя", "This week"), tr("Этот месяц", "This month")), span) { span = it }
    Spacer(Modifier.height(10.dp))

    // how one felt: each trouble, how many times and on how many days
    val spells = b.spells.filter { dayOf(it.start) in from..now }
    Card(tr("Самочувствие", "How you felt")) {
        if (spells.isEmpty()) Line("icon_heart", tr("Ни одного плохого эпизода", "Not one bad spell"), "")
        else spells.groupBy { it.kind }.toList().sortedByDescending { it.second.size }.forEach { (k, l) ->
            val dd = l.map { dayOf(it.start) }.distinct().size
            Line("icon_heart", Troubles.title(k), tr("${times(l.size)} · ${daysWord(dd)}", "${l.size}× · $dd d"))
        }
    }
    Card(tr("Забота", "Care")) {
        val goal = d.s.waterGoal
        Line("icon_water", tr("Норма воды", "Water goal"), tr("${days.count { it.water >= goal }} из $n дн.", "${days.count { it.water >= goal }} of $n days") +
            tr(" · в среднем ${fmt1(days.sumOf { it.water } / n.toDouble())} стак.", " · ${fmt1(days.sumOf { it.water } / n.toDouble())} glasses a day"))
        Line("icon_eat", tr("Еда", "Meals"), tr("${fmt1(days.sumOf { it.meals } / n.toDouble())} раза в день · завтрак ${days.count { it.breakfast }} из $n", "${fmt1(days.sumOf { it.meals } / n.toDouble())} a day · breakfast ${days.count { it.breakfast }} of $n"))
        val due = days.sumOf { it.due }
        if (due > 0) Line("icon_pill", tr("Лекарства по расписанию", "Scheduled medicine"), tr("${days.sumOf { it.taken }} из $due · ${days.sumOf { it.taken } * 100 / due}%", "${days.sumOf { it.taken }} of $due · ${days.sumOf { it.taken } * 100 / due}%"))
        val slept = days.filter { it.slept >= 0 }
        if (slept.isNotEmpty()) Line("icon_sleep", tr("Сон", "Sleep"), tr("в среднем ${fmt1(slept.sumOf { it.slept } / slept.size)} ч · отмечен ${slept.size} из $n", "${fmt1(slept.sumOf { it.slept } / slept.size)} h a night · ${slept.size} of $n noted"))
        Line("icon_walk", tr("Движение", "Moving"), tr("${days.sumOf { it.moveMins }} мин · ${days.count { it.moves > 0 }} из $n дн.", "${days.sumOf { it.moveMins }} min · ${days.count { it.moves > 0 }} of $n days"))
        val over = days.count { it.caffeine > 400 }
        if (days.any { it.caffeine > 0 }) Line("drink_coffee", tr("Кофеин", "Caffeine"), tr("больше 400 мг – $over дн.", "over 400 mg on $over days"))
    }
    // your own kinds of care
    val own = (first..now).flatMap { day -> b.marksOn(day).filter { it.kind == "own" }.map { day to it.sub } }
    if (d.s.own.isNotEmpty() || own.isNotEmpty()) Card(tr("Своё", "Your own")) {
        val names = (d.s.own + own.map { it.second }).distinct()
        for (o in names) {
            val mine = own.filter { it.second == o }
            Line("icon_star", o, tr("${mine.map { it.first }.distinct().size} из $n дн. · ${times(mine.size)}", "${mine.map { it.first }.distinct().size} of $n days · ${mine.size}×"))
        }
    }
}

private fun times(k: Int) = "$k " + app.caregotchi.domain.plural(k.toLong(), "раз", "раза", "раз")
private fun daysWord(k: Int) = "$k " + app.caregotchi.domain.plural(k.toLong(), "день", "дня", "дней")

@Composable
private fun Card(title: String, content: @Composable () -> Unit) {
    Column(Modifier.fillMaxWidth().padding(bottom = 10.dp).clip(RoundedCornerShape(16.dp)).background(C.card2).padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(title, style = T.sec)
        content()
    }
}

@Composable
private fun Line(icon: String, label: String, value: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Art(icon, Modifier.size(26.dp)); Spacer(Modifier.width(8.dp))
        Column(Modifier.weight(1f)) {
            Text(label, style = T.bodyB)
            if (value.isNotEmpty()) Text(value, style = T.small)
        }
    }
}
