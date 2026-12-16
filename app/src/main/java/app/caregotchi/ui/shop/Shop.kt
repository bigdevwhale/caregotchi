package app.caregotchi.ui.shop

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import app.caregotchi.container
import app.caregotchi.domain.Item
import app.caregotchi.domain.Shop
import app.caregotchi.domain.tr
import app.caregotchi.ui.Data
import app.caregotchi.ui.Nav
import app.caregotchi.ui.components.Art
import app.caregotchi.ui.components.Banner
import app.caregotchi.ui.components.Btn
import app.caregotchi.ui.components.Ghost
import app.caregotchi.ui.components.Leaves
import app.caregotchi.ui.components.Segments
import app.caregotchi.ui.components.Section
import app.caregotchi.ui.components.Sheet
import app.caregotchi.ui.components.lip
import app.caregotchi.ui.components.lerp
import app.caregotchi.ui.theme.C
import app.caregotchi.ui.theme.T
import kotlinx.coroutines.launch

@Composable
fun ShopScreen(d: Data, nav: Nav) {
    val c = LocalContext.current.container
    val scope = rememberCoroutineScope()
    var tab by remember { mutableIntStateOf(0) }
    var pick by remember { mutableStateOf<Item?>(null) }
    val lvl = d.level.first
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Banner("banner_shop", tr("Лавка Барсука", "Badger's shop"), tr("Листики – за каждую заботу о себе", "Leaves come with every bit of self-care")) {
            Box(Modifier.align(Alignment.TopEnd).statusBarsPadding().padding(10.dp).shadow(2.dp, RoundedCornerShape(50)).clip(RoundedCornerShape(50)).background(C.paper).padding(horizontal = 10.dp, vertical = 4.dp)) {
                Leaves(d.s.leaves, color = C.inkPaper)
            }
        }
        Column(Modifier.padding(horizontal = 14.dp)) {
            Spacer(Modifier.height(6.dp))
            Segments(listOf(tr("Уют", "Cozy"), tr("Комнаты", "Rooms"), tr("Особое", "Special"), tr("В дупле", "In the hollow")), tab) { tab = it }
            Spacer(Modifier.height(10.dp))
            // other rooms with the same layout (#25): bought things keep their places in each
            val items = when (tab) { 0 -> Shop.cozy.filter { it.id !in d.s.items }; 1 -> listOf(Shop.home) + Shop.rooms; 2 -> Shop.special; else -> Shop.cozy.filter { it.id in d.s.items } }
            if (tab == 1) Text(tr("Та же обстановка, другое настроение. Все вещи переезжают вместе с вами.", "The same layout, another mood. All your things move with you."), style = T.small, modifier = Modifier.padding(bottom = 8.dp))
            // things stand where you like (#37)
            if (tab == 3 && items.isNotEmpty()) {
                Text(tr("Вещи в дупле можно двигать: удержи палец на вещи и тащи куда хочешь.", "Things in the hollow can be moved: hold one and drag it anywhere."), style = T.small, modifier = Modifier.padding(bottom = 4.dp))
                if (d.s.spots.isNotEmpty()) Ghost(tr("Вернуть всё на свои места", "Put everything back in its place"), Modifier.fillMaxWidth().padding(bottom = 8.dp), small = true) { scope.launch { c.unplaceAll() } }
                // an empty hollow, if the things feel like too much (#40)
                if (items.any { it.id !in d.s.hidden }) Ghost(tr("Убрать всё в чулан", "Put everything away"), Modifier.fillMaxWidth().padding(bottom = 8.dp), small = true) { scope.launch { c.hideAll() } }
            }
            if (items.isEmpty()) Text(if (tab == 3) tr("Пока ничего не куплено.", "Nothing bought yet.") else tr("Всё уже куплено – дупло полное!", "All bought – the hollow is full!"), style = T.small, modifier = Modifier.padding(vertical = 18.dp))
            items.chunked(3).forEach { row ->
                Row(Modifier.fillMaxWidth().padding(bottom = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    row.forEach { it -> Tile(it, d, lvl, Modifier.weight(1f)) { pick = it } }
                    repeat(3 - row.size) { Spacer(Modifier.weight(1f)) }
                }
            }
            // the window and the pet's colours (#40)
            val extra = when (tab) { 1 -> Shop.views; 2 -> Shop.coats; else -> emptyList() }
            if (extra.isNotEmpty()) {
                Section(if (tab == 1) tr("Вид из окна", "The view from the window") else tr("Окрас питомца", "The pet's colours"))
                Text(if (tab == 1) tr("Пейзаж в круглом окне – с облаками, звёздами или лепестками.", "A landscape in the round window – with clouds, stars or petals.")
                    else tr("Тот же питомец в других красках. Свои цвета можно вернуть в любой момент.", "The same pet in other colours. Its own colours come back any time."), style = T.small, modifier = Modifier.padding(bottom = 8.dp))
                extra.chunked(3).forEach { row ->
                    Row(Modifier.fillMaxWidth().padding(bottom = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        row.forEach { it -> Tile(it, d, lvl, Modifier.weight(1f)) { pick = it } }
                        repeat(3 - row.size) { Spacer(Modifier.weight(1f)) }
                    }
                }
            }
            if (tab == 2) Text(tr("Пледов в запасе: ${d.s.plaids}. Плед сам укроет день без отметок, чтобы серия не порвалась.", "Blankets in store: ${d.s.plaids}. A blanket covers a day without marks so the streak holds."), style = T.small)
            Spacer(Modifier.height(16.dp))
        }
    }
    pick?.let { it ->
        val owned = (it.id in d.s.items || it.id == Shop.home.id) && !it.special
        val room = Shop.isRoom(it.id)
        val view = Shop.isView(it.id); val coat = Shop.isCoat(it.id)
        val worn = (view && d.s.view == it.id) || (coat && d.s.coat == it.id)
        Sheet({ pick = null }) {
            if (coat) Box(Modifier.fillMaxWidth().height(160.dp), contentAlignment = Alignment.Center) { PetIn(d, it.id, 150.dp) }
            else 
            if (room) Box(Modifier.fillMaxWidth().height(260.dp).clip(RoundedCornerShape(16.dp))) { Art(it.picture, Modifier.fillMaxSize(), ContentScale.Crop) }
            else Box(Modifier.fillMaxWidth().height(140.dp).clip(RoundedCornerShape(16.dp)).background(Brush.radialGradient(listOf(Color(0xFFFFF3D6), C.bg))), contentAlignment = Alignment.Center) {
                Art(it.picture, Modifier.size(120.dp))
            }
            Text(it.title, style = T.h2, modifier = Modifier.padding(top = 8.dp))
            Text(when { it.id == "plaid" -> tr("Укроет день, когда некогда было отмечаться. Серия не порвётся.", "Covers a day you had no time to mark. The streak won't break.")
                it.id == "egg" -> tr("Яйцо случайного жильца, которого у вас ещё нет.", "An egg of a random pet you don't have yet.")
                it.id == "chest" -> tr("Листики, а может, вещь для дупла или плед.", "Leaves, maybe a thing for the hollow or a blanket.")
                room && Shop.roomPic(d.s) == it.picture -> tr("Вы живёте здесь.", "You live here.")
                room && owned -> tr("Уже ваша – можно переехать в любой момент.", "Yours already – move in any time.")
                room -> tr("Переедете сразу после покупки, а вернуться в старую комнату можно в любой момент.", "You move in as soon as it's bought, and can go back to the old room any time.")
                worn && view -> tr("Сейчас в окне.", "In the window now.")
                worn -> tr("Питомец сейчас в этом окрасе.", "The pet wears it now.")
                view && owned -> tr("Ваш вид – можно поставить в окно.", "Your view – put it in the window any time.")
                coat && owned -> tr("Ваш окрас – можно надеть.", "Your coat – put it on any time.")
                view -> tr("Встанет в круглое окно сразу после покупки.", "Goes into the round window as soon as it's bought.")
                coat -> tr("Питомец перекрасится сразу после покупки, а свои цвета можно вернуть.", "The pet changes colour at once, and its own colours can come back.")
                owned -> tr("Стоит в дупле.", "Stands in the hollow.")
                else -> tr("Встанет в дупле – питомец будет рад.", "It will stand in the hollow – the pet will be glad.") }, style = T.small)
            when {
                room && owned && Shop.roomPic(d.s) == it.picture -> {}
                room && owned -> Btn(tr("Переехать сюда", "Move in"), Modifier.fillMaxWidth().padding(top = 14.dp)) { scope.launch { c.moveTo(it.id) }; pick = null; nav.tab = 2 }
                worn -> Ghost(if (view) tr("Вернуть прежний вид", "Back to the old view") else tr("Вернуть свои цвета", "Back to its own colours"), Modifier.fillMaxWidth().padding(top = 14.dp)) {
                    scope.launch { if (view) c.wearView("") else c.wearCoat("") }; pick = null }
                owned && view -> Btn(tr("Поставить в окно", "Put in the window"), Modifier.fillMaxWidth().padding(top = 14.dp)) { scope.launch { c.wearView(it.id) }; pick = null; nav.tab = 2 }
                owned && coat -> Btn(tr("Надеть окрас", "Put it on"), Modifier.fillMaxWidth().padding(top = 14.dp)) { scope.launch { c.wearCoat(it.id) }; pick = null; nav.tab = 2 }
                owned -> Ghost(if (it.id in d.s.hidden) tr("Поставить обратно", "Put it back") else tr("Убрать в чулан", "Put it away"), Modifier.fillMaxWidth().padding(top = 14.dp)) { scope.launch { c.toggleItem(it.id) }; pick = null }
                lvl < it.level -> Text(tr("Откроется на ${it.level} уровне.", "Opens at level ${it.level}."), style = T.bodyB, modifier = Modifier.padding(top = 14.dp))
                else -> Btn(tr("Купить за ${it.price}", "Buy for ${it.price}"), Modifier.fillMaxWidth().padding(top = 14.dp), enabled = d.s.leaves >= it.price, icon = "icon_leaf") {
                    scope.launch { if (c.buy(it.id) && !it.special && !coat) nav.tab = 2 }; pick = null
                }
            }
        }
    }
}

@Composable
private fun Tile(it: Item, d: Data, lvl: Int, modifier: Modifier, onClick: () -> Unit) {
    val locked = lvl < it.level
    val owned = (it.id in d.s.items || it.id == Shop.home.id) && !it.special
    val room = Shop.isRoom(it.id)
    Column(modifier.lip(if (owned) C.okSoft else C.card2, lerp(if (owned) C.okSoft else C.card2, Color.Black, .12f), 14.dp).clickable(onClick = onClick).padding(6.dp),
        horizontalAlignment = Alignment.CenterHorizontally) {
        if (room) Box(Modifier.size(width = 64.dp, height = 84.dp).clip(RoundedCornerShape(10.dp))) { Art(it.picture, Modifier.fillMaxSize(), ContentScale.Crop, alpha = if (locked) .45f else 1f) }
        else if (Shop.isCoat(it.id)) Box(Modifier.size(64.dp)) { PetIn(d, it.id, 64.dp) }
        else if (Shop.isView(it.id)) Box(Modifier.size(64.dp).clip(androidx.compose.foundation.shape.CircleShape)) { Art(it.picture, Modifier.fillMaxSize(), ContentScale.Crop, alpha = if (locked) .45f else 1f) }
        else Art(it.picture, Modifier.size(64.dp), alpha = if (locked) .45f else 1f, tint = if (locked) app.caregotchi.ui.components.grey else null)
        Text(it.title, style = T.tiny.copy(color = C.ink), textAlign = TextAlign.Center, maxLines = 2, modifier = Modifier.height(30.dp).padding(top = 2.dp))
        when {
            room && owned -> Text(if (Shop.roomPic(d.s) == it.picture) tr("вы здесь", "you live here") else tr("ваша", "yours"), style = T.tiny.copy(color = C.sage))
            owned && (Shop.isView(it.id) || Shop.isCoat(it.id)) -> Text(if (d.s.view == it.id || d.s.coat == it.id) tr("сейчас", "now") else tr("ваш", "yours"), style = T.tiny.copy(color = C.sage))
            owned -> Text(if (it.id in d.s.hidden) tr("в чулане", "put away") else tr("в дупле", "in the hollow"), style = T.tiny.copy(color = C.sage))
            locked -> Row(verticalAlignment = Alignment.CenterVertically) { Art("icon_lock", Modifier.size(14.dp)); Text(tr(" ${it.level} ур.", " lvl ${it.level}"), style = T.tiny) }
            else -> Leaves(it.price, size = 18.dp)
        }
    }
}


/** The pet as it would look in a coat (#40). */
@Composable
private fun PetIn(d: Data, coat: String, size: androidx.compose.ui.unit.Dp) {
    val p = d.pet ?: return
    Art("pet_${p.species}_${minOf(app.caregotchi.domain.Stage.of(p.xp), 2)}", Modifier.size(size), tint = app.caregotchi.ui.home.coatFilter(coat))
}
