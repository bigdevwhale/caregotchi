package app.caregotchi.ui.diary

import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import app.caregotchi.container
import app.caregotchi.data.Attack
import app.caregotchi.domain.Day
import app.caregotchi.domain.Detective
import app.caregotchi.domain.Letter
import app.caregotchi.domain.Troubles
import app.caregotchi.domain.dayShort
import app.caregotchi.domain.dur
import app.caregotchi.domain.fmt1
import app.caregotchi.domain.fmtDay
import app.caregotchi.domain.g
import app.caregotchi.domain.hhmm
import app.caregotchi.domain.minuteOf
import app.caregotchi.domain.monthName
import app.caregotchi.domain.startOf
import app.caregotchi.domain.today
import app.caregotchi.domain.tr
import app.caregotchi.domain.weekStart
import app.caregotchi.domain.weekday
import app.caregotchi.ui.Data
import app.caregotchi.ui.Nav
import app.caregotchi.ui.Screen
import app.caregotchi.ui.components.Art
import app.caregotchi.ui.components.Banner
import app.caregotchi.ui.components.Btn
import app.caregotchi.ui.components.Chip
import app.caregotchi.ui.components.Field
import app.caregotchi.ui.components.Ghost
import app.caregotchi.ui.components.Page
import app.caregotchi.ui.components.Section
import app.caregotchi.ui.components.Segments
import app.caregotchi.ui.components.Stepper
import app.caregotchi.ui.components.Head
import app.caregotchi.ui.components.HeadPicker
import app.caregotchi.ui.components.Paper
import app.caregotchi.ui.components.PaperField
import app.caregotchi.ui.components.PicGrid
import app.caregotchi.ui.components.PicTile
import app.caregotchi.ui.components.StrengthBar
import app.caregotchi.ui.components.Token
import app.caregotchi.ui.home.markText
import app.caregotchi.ui.theme.C
import app.caregotchi.ui.theme.T
import kotlinx.coroutines.launch
import java.time.LocalDate

object DiaryTab { var tab by mutableIntStateOf(0) }

@Composable
fun DiaryScreen(d: Data, nav: Nav) {
    val now = LocalDate.ofEpochDay(today())
    val spells = d.book.spells.count { LocalDate.ofEpochDay(app.caregotchi.domain.dayOf(it.start)).let { x -> x.month == now.month && x.year == now.year } }
    val good = d.book.days.count { LocalDate.ofEpochDay(it.day).let { x -> x.month == now.month && x.year == now.year } && it.good }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Banner("banner_diary", tr("Дневник", "Diary"), tr("${monthName(now.monthValue).replaceFirstChar { it.uppercase() }} · приступов $spells · хороших дней $good",
            "${monthName(now.monthValue)} · $spells spells · $good good days"))
        Column(Modifier.padding(horizontal = 14.dp)) {
            Spacer(Modifier.height(6.dp))
            Segments(listOf(tr("Одеяло", "Quilt"), tr("Сыщик", "Detective"), tr("Письмо", "Letter"), tr("Цифры", "Numbers")), DiaryTab.tab) { DiaryTab.tab = it }
            Spacer(Modifier.height(10.dp))
            when (DiaryTab.tab) { 0 -> QuiltPane(d, nav); 1 -> Board(d, nav); 2 -> Letters(d); else -> Numbers(d) }
            Spacer(Modifier.height(16.dp))
        }
    }
}

fun icon(kind: String) = when (kind) { "own" -> "icon_star"; "eat" -> "icon_eat"; "water" -> "icon_water"; "pill" -> "icon_pill"; "move" -> "icon_walk"; "sleep" -> "icon_sleep"; "wake" -> "icon_sunrise"; "bp" -> "icon_tonometer"; "caf" -> "drink_coffee"; else -> "icon_star" }

@Composable
private fun Line(time: String, icon: String, text: String, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().clickable(onClick = onClick).padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(time, style = T.smallB.copy(color = C.mute), modifier = Modifier.width(46.dp))
        Art(icon, Modifier.size(24.dp)); Spacer(Modifier.width(8.dp))
        Text(text, style = T.body, modifier = Modifier.weight(1f))
    }
}

/** The detective's cork board: clue notes to keep or strike, the doctor's report, the latest spells. */
@Composable
private fun Board(d: Data, nav: Nav) {
    val ctx = LocalContext.current
    val c = ctx.container
    val scope = rememberCoroutineScope()
    val clues = remember(d.book) { Detective.clues(d.book) }.filter { (d.s.clues[it.id] ?: 0) >= 0 }
    Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).border(5.dp, C.wood, RoundedCornerShape(12.dp))) {
        Art("banner_detective", Modifier.matchParentSize(), ContentScale.Crop)
        Column(Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 14.dp)) {
            if (clues.isEmpty()) Note(tr("Пока улик нет. Записывайте приступы и заботу – после трёх приступов сыщик начнёт искать связи: со сном, едой, водой, движением, лекарствами и погодой.",
                "No clues yet. Write down your spells and your care – after three spells the detective starts looking for links: sleep, food, water, moving, medicine and weather."), 0)
            clues.take(5).forEachIndexed { i, cl ->
                val kept = (d.s.clues[cl.id] ?: 0) > 0
                Note(cl.text, i, kept) {
                    if (!kept) Row(Modifier.padding(top = 6.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Ghost(tr("Похоже на правду", "Sounds right"), small = true) { scope.launch { c.clue(cl.id, 1) } }
                        Ghost(tr("Зачеркнуть", "Strike out"), small = true) { scope.launch { c.clue(cl.id, -1) } }
                    } else Text(tr("В деле ✓", "In the file ✓"), style = T.tiny.copy(color = Color(0xFF4C6A46)), modifier = Modifier.padding(top = 4.dp))
                }
            }
        }
    }
    Btn(tr("Отчёт для врача (PDF)", "Report for the doctor (PDF)"), Modifier.fillMaxWidth().padding(top = 12.dp), icon = "icon_doctor") { scope.launch { Report.share(ctx, d) } }
    Section(tr("Последние приступы", "Latest spells"), aside = tr("всего ${d.book.spells.size}", "${d.book.spells.size} in all"))
    if (d.book.spells.isEmpty()) Text(tr("Ни одного – и хорошо.", "None – good."), style = T.small)
    d.book.spells.take(6).forEach { a ->
        Line(fmtDay(app.caregotchi.domain.dayOf(a.start)), "icon_heart", Troubles.title(a.kind) + (if (a.pain.isNotEmpty()) " · ${a.pain}" else "") +
            (if (a.end > 0) " · " + dur(((a.end - a.start) / 1000).toInt()) else "") + when (a.relief) { 3 -> tr(" · помогло", " · helped"); 2 -> tr(" · немного", " · a little"); 1 -> tr(" · не помогло", " · didn't help"); else -> "" }) { nav.push(Screen.AttackEdit(a.id)) }
    }
}

@Composable
private fun Note(text: String, i: Int, kept: Boolean = false, extra: @Composable () -> Unit = {}) {
    Box(Modifier.fillMaxWidth().padding(horizontal = 6.dp, vertical = 7.dp).rotate(if (i % 2 == 0) -1.2f else 1f)) {
        Column(Modifier.fillMaxWidth().shadow(6.dp, RoundedCornerShape(3.dp)).clip(RoundedCornerShape(3.dp)).background(if (kept) Color(0xFFEEF4E8) else C.paper).padding(12.dp)) {
            Text(text, style = T.note); extra()
        }
        Box(Modifier.align(Alignment.TopCenter).offset(y = (-6).dp).size(13.dp).shadow(2.dp, CircleShape).clip(CircleShape).background(Color(0xFFC0392B)))
    }
}

/** A bad spell in full, to change afterwards: what it was, when, how strong, where, what helped. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AttackPage(id: Long, d: Data, nav: Nav) {
    val c = LocalContext.current.container
    val scope = rememberCoroutineScope()
    val a0 = d.attacks.firstOrNull { it.id == id } ?: return
    var a by remember(id) { mutableStateOf(a0) }
    fun upd(x: Attack) { a = x; scope.launch { c.saveAttack(x) } }
    val kinds = Troubles.kinds(d.s)
    if (a.kind == app.caregotchi.domain.PERIOD) { PeriodPage(a, nav) { upd(it) }; return }
    if (app.caregotchi.domain.isState(a.kind)) { PeriodPage(a, nav, app.caregotchi.domain.States.title(d.s, a.kind)) { upd(it) }; return }
    Page(Troubles.title(a.kind) + " · " + fmtDay(app.caregotchi.domain.dayOf(a.start)), { nav.pop() }) {
        Head("icon_${Troubles.of(a.kind).icon}", tr("Что это было", "What it was"))
        PicGrid(kinds, 4, gap = 6.dp) { k, mod -> PicTile("icon_${k.icon}", k.title, a.kind == k.id, mod, pic = 40.dp) { upd(a.copy(kind = k.id)) } }
        Head("icon_alarm", tr("Когда", "When"), if (a.end > 0) tr("длился ", "lasted ") + dur(((a.end - a.start) / 1000).toInt()) else tr("ещё идёт", "still going"))
        Text(tr("Начало", "Start"), style = T.sec, modifier = Modifier.padding(bottom = 6.dp))
        app.caregotchi.ui.components.WhenPicker(a.start) { st -> upd(a.copy(start = st, end = if (a.end > 0) a.end + (st - a.start) else 0)) }
        Spacer(Modifier.height(8.dp))
        if (a.end > 0) Stepper(tr("Конец", "End"), hhmm(minuteOf(a.end)) + if (app.caregotchi.domain.dayOf(a.end) != app.caregotchi.domain.dayOf(a.start)) "+1" else "",
            { upd(a.copy(end = (a.end - 15 * 60_000L).coerceAtLeast(a.start + 60_000))) }, { upd(a.copy(end = a.end + 15 * 60_000L)) })
        else Btn(tr("Отпустило сейчас", "It eased now"), small = true, color = C.sage, ink = Color.White) { scope.launch { c.endAttack(a); a = a.copy(end = System.currentTimeMillis()) } }
        Head("icon_thermo", tr("Сила", "Strength"), if (a.end > 0) tr("в самый тяжёлый момент", "at its worst") else null)
        StrengthBar(if (a.end > 0) a.strength else a.now) { upd(if (a.end == 0L) a.felt(it) else a.copy(strength = it)) }
        if (a.points.size > 1) Text(app.caregotchi.ui.components.curveText(a), style = T.small, modifier = Modifier.padding(top = 4.dp))
        // what was left when it eased (#49)
        if (a.end > 0) {
            Head("icon_heart", tr("Когда отпустило", "When it eased"), tr("сколько ещё оставалось", "how much was left"))
            StrengthBar(a.remains.coerceAtLeast(0)) { upd(a.copy(remains = it)) }
            Chip(tr("Совсем прошло", "All gone"), a.remains == 0, Modifier.padding(top = 8.dp)) { upd(a.copy(remains = if (a.remains == 0) -1 else 0)) }
        }
        if (a.kind == "migraine" || a.kind == "headache") {
            Head("icon_headache", tr("Где болело", "Where it hurt"))
            HeadPicker(a.side) { upd(a.copy(side = it)) }
        }
        Head("icon_compress", tr("Что ещё было", "What else"))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Troubles.symptomsFor(a.kind, a.list(a.symptoms)).forEach { (sid, w) -> val l = a.list(a.symptoms); Chip(tr(w.first, w.second), sid in l) { upd(a.copy(symptoms = (if (sid in l) l - sid else l + sid).joinToString(","))) } }
        }
        Head("icon_bottle", tr("Что принял{|а}", "What you took").let(::g))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            d.meds.filter { !it.archived || "${it.id}" in a.list(a.took) }.take(5).forEach { m -> val l = a.list(a.took)
                Token("pot_${m.herb}_2", m.name.take(10), "${m.id}" in l) { upd(a.copy(took = (if ("${m.id}" in l) l - "${m.id}" else l + "${m.id}").joinToString(","))) } }
        }
        // what isn't on the sill, in your own words (#11)
        FlowRow(Modifier.padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            val l = a.list(a.took)
            l.filter { it.toLongOrNull() == null }.forEach { name -> Chip("$name ✕", true) { upd(a.copy(took = (l - name).joinToString(","))) } }
            var other by remember { mutableStateOf(false) }
            Chip(tr("+ Другое", "+ Other"), false) { other = true }
            if (other) app.caregotchi.ui.components.TookOther({ other = false }) { name -> upd(a.copy(took = (l + name).joinToString(","))) }
        }
        if (a.took.isNotBlank()) {
            Head("icon_heart", tr("Помогло?", "Did it help?"))
            val sp = d.pet?.species ?: "fox"
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(Triple(3, tr("Да", "Yes"), 6), Triple(2, tr("Немного", "A little"), 2), Triple(1, tr("Нет", "No"), 7)).forEach { (v, l, f) ->
                    PicTile("pet_${sp}_$f", l, a.relief == v, Modifier.weight(1f), pic = 58.dp) { upd(a.copy(relief = v)) } }
            }
        }
        Head("icon_detective", tr("Похоже, из-за", "Maybe because of"), tr("сыщик сравнит это с днями без приступов", "the detective compares it with good days"))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) { Troubles.triggers.forEach { (sid, w) -> val l = a.list(a.triggers); Chip(g(tr(w.first, w.second)), sid in l) { upd(a.copy(triggers = (if (sid in l) l - sid else l + sid).joinToString(","))) } } }
        Head("icon_letter", tr("Заметка", "Note"))
        Paper { PaperField(a.note, { upd(a.copy(note = it)) }, tr("Что ещё стоит запомнить", "Anything else worth remembering")) }
        Ghost(tr("Удалить запись", "Delete"), Modifier.fillMaxWidth().padding(top = 20.dp), color = C.bad) { scope.launch { c.deleteAttack(a); nav.pop() } }
    }
}

/** The period's days: when it began and its last day (or that it still goes on), a note. */
@Composable
private fun PeriodPage(a: Attack, nav: Nav, state: String? = null, upd: (Attack) -> Unit) {
    val c = LocalContext.current.container
    val scope = rememberCoroutineScope()
    val days = if (a.end > 0) app.caregotchi.domain.dayOf(a.end) - app.caregotchi.domain.dayOf(a.start) + 1 else 0
    // a long state (#38) has the same page: its days and a note
    val st = state != null
    Page((state ?: Troubles.title(a.kind)) + " · " + fmtDay(app.caregotchi.domain.dayOf(a.start)), { nav.pop() }) {
        Head(if (st) "icon_thermo" else "icon_period", state ?: tr("Месячные", "Period"), if (a.end > 0) tr("$days ${app.caregotchi.domain.plural(days, "день", "дня", "дней")}", "$days days")
            else if (st) tr("ещё идёт", "still on") else tr("ещё идут", "still going"))
        Text(if (st) tr("Началось", "Began") else tr("Начались", "Began"), style = T.sec, modifier = Modifier.padding(bottom = 6.dp))
        app.caregotchi.ui.components.WhenPicker(a.start, dayOnly = true) { st -> upd(a.copy(start = st, end = if (a.end > 0) maxOf(a.end, st) else 0)) }
        if (a.end > 0) {
            Text(tr("Последний день", "The last day"), style = T.sec, modifier = Modifier.padding(top = 14.dp, bottom = 6.dp))
            app.caregotchi.ui.components.WhenPicker(a.end, dayOnly = true) { e -> upd(a.copy(end = maxOf(e, a.start))) }
            Ghost(if (st) tr("Нет, ещё идёт", "No, still on") else tr("Нет, ещё идут", "No, still going"), Modifier.fillMaxWidth().padding(top = 8.dp)) { upd(a.copy(end = 0)) }
        } else Row(Modifier.padding(top = 14.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            // ended yesterday and noted this morning (#36)
            val first = app.caregotchi.domain.dayOf(a.start); val now = app.caregotchi.domain.today()
            if (first < now) Btn(if (st) tr("Закончилось вчера", "Ended yesterday") else tr("Закончились вчера", "Ended yesterday"), Modifier.weight(1f), color = C.sage, ink = Color.White) { upd(a.copy(end = maxOf(a.start, app.caregotchi.domain.startOf(now - 1) + 20 * 3_600_000L))) }
            Btn(if (st) tr("Закончилось сегодня", "Ended today") else tr("Закончились сегодня", "Ended today"), Modifier.weight(1f), color = C.sage, ink = Color.White) { upd(a.copy(end = System.currentTimeMillis())) }
        }
        if (st) Text(tr("Симптомы отмечаются раз в день в «Мне плохо» – и во время состояния, и в любой другой день.",
            "Symptoms are ticked once a day in «I feel bad» – while it is on and on any other day."), style = T.tiny, modifier = Modifier.padding(top = 14.dp))
        else Text(tr("Симптомы – голова, живот, бессонница – пишутся в «Мне плохо» отдельно. Сыщик сам свяжет их с днями цикла.",
            "Symptoms – head, stomach, sleeplessness – go in «I feel bad» on their own. The detective ties them to the cycle days."), style = T.tiny, modifier = Modifier.padding(top = 14.dp))
        Head("icon_letter", tr("Заметка", "Note"))
        Paper { PaperField(a.note, { upd(a.copy(note = it)) }, tr("Что ещё стоит запомнить", "Anything else worth remembering")) }
        Ghost(tr("Удалить запись", "Delete"), Modifier.fillMaxWidth().padding(top = 20.dp), color = C.bad) { scope.launch { c.deleteAttack(a); nav.pop() } }
    }
}

private fun lerpRed(v: Int) = app.caregotchi.ui.components.lerp(Color(0xFFD9A441), Color(0xFFA33B2C), (v - 1) / 9f)

