package app.caregotchi.ui.home

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import app.caregotchi.BuildConfig
import app.caregotchi.ui.components.resId
import kotlin.math.cos
import kotlin.math.sin

/** The round window of every room (#40), as parts of the room's width and height: the centre and the glass radius. */
private const val WX = .497f
private const val WY = .236f
private const val WR = .152f

/**
 * A bought view in the round window (#40): the painted landscape with a little life in it – drifting clouds,
 * twinkling stars, falling petals or leaves, sparkles on the sea – and the window bars drawn back over it.
 */
@Composable
fun WindowView(view: String, w: Dp, h: Dp) {
    val id = resId(view)
    if (id == 0) return
    val img = ImageBitmap.imageResource(id)
    val t = rememberInfiniteTransition(label = "view")
    val k by t.animateFloat(0f, 1f, infiniteRepeatable(tween(24_000, easing = LinearEasing), RepeatMode.Restart), label = "k")
    val time = if (BuildConfig.SHOTS) .3f else k
    val d = w * WR * 2
    Canvas(Modifier.offset(w * WX - w * WR, h * WY - w * WR).size(d).clip(CircleShape)) {
        val s = size.width
        drawImage(img, IntOffset.Zero, IntSize(img.width, img.height), IntOffset.Zero, IntSize(s.toInt(), s.toInt()), filterQuality = FilterQuality.None)
        val px = s / 64f // one "pixel" of the little moving things
        when (view) {
            "view_sea" -> { clouds(time, px, s); sparkles(time, px, s) }
            "view_mountains", "view_meadow" -> clouds(time, px, s)
            "view_autumn" -> falling(time, px, s, listOf(Color(0xFFD9822B), Color(0xFFB5532A), Color(0xFFE8B04A)))
            "view_cherry" -> falling(time, px, s, listOf(Color(0xFFF4B6C8), Color(0xFFFFD9E3), Color(0xFFE79AB2)))
            "view_aurora" -> stars(time, px, s)
        }
        // the window bars, back over the view
        val bar = s * .075f
        val outline = Color(0xFF3A1E0E); val wood = Color(0xFFC4683A)
        drawRect(outline, Offset(s / 2 - bar / 2, 0f), Size(bar, s))
        drawRect(outline, Offset(0f, s / 2 - bar / 2), Size(s, bar))
        drawRect(wood, Offset(s / 2 - bar / 2 + px, 0f), Size(bar - 2 * px, s))
        drawRect(wood, Offset(0f, s / 2 - bar / 2 + px), Size(s, bar - 2 * px))
    }
}

private fun DrawScope.blob(x: Float, y: Float, px: Float, c: Color, cells: List<Pair<Int, Int>>) {
    for ((i, j) in cells) drawRect(c, Offset(x + i * px, y + j * px), Size(px, px))
}

private val CLOUD = buildList {
    for (i in 2..9) add(i to 0); for (i in 0..13) add(i to 1); for (i in 0..15) add(i to 2); for (i in 1..14) add(i to 3)
}

/** Two little clouds sailing slowly across the sky. */
private fun DrawScope.clouds(t: Float, px: Float, s: Float) {
    val c = Color.White.copy(alpha = .85f)
    for ((n, y) in listOf(0 to .10f, 1 to .22f)) {
        val x = ((t + n * .5f) % 1f) * (s + 18 * px) - 16 * px
        blob(x, s * y, px, c, CLOUD)
    }
}

/** Glints running over the water. */
private fun DrawScope.sparkles(t: Float, px: Float, s: Float) {
    for (i in 0 until 9) {
        val ph = (t * 6 + i * .37f) % 1f
        val a = sin(ph * Math.PI).toFloat()
        val x = ((i * 0.618f) % 1f) * s
        val y = s * (.62f + (i % 4) * .08f)
        drawRect(Color.White.copy(alpha = a * .8f), Offset(x, y), Size(px * 2, px))
    }
}

/** Petals or leaves drifting down, swaying. */
private fun DrawScope.falling(t: Float, px: Float, s: Float, colors: List<Color>) {
    for (i in 0 until 12) {
        val sp = .7f + (i % 3) * .25f
        val y = ((t * 3 * sp + i * .083f) % 1f) * (s + 4 * px) - 2 * px
        val x = ((i * 0.618f) % 1f) * s + sin((y / s + i) * 6.28f) * 3 * px
        drawRect(colors[i % colors.size], Offset(x, y), Size(px * 1.5f, px * 1.5f))
    }
}

/** Stars twinkling in the night sky. */
private fun DrawScope.stars(t: Float, px: Float, s: Float) {
    for (i in 0 until 14) {
        val a = (.4f + .6f * ((sin((t * 8 + i * .53f) * 6.28f) + 1) / 2)).coerceIn(0f, 1f)
        val x = ((i * 0.618f) % 1f) * s
        val y = ((i * 0.381f) % 1f) * s * .45f
        drawRect(Color(0xFFFFF6D8).copy(alpha = a), Offset(x, y), Size(px, px))
    }
}

/** The pet in a bought colouring (#40); null – its own colours. */
fun coatFilter(coat: String): ColorFilter? = when (coat) {
    "coat_moon" -> matrix(0f, .25f, 1.05f, b = 1.1f)
    "coat_mint" -> matrix(100f, .33f, 1.05f)
    "coat_lilac" -> matrix(250f, .35f, 1.05f)
    "coat_caramel" -> matrix(0f, .45f, 1.02f, r = 1.1f, b = .82f)
    "coat_rose" -> matrix(330f, .45f, 1.05f)
    "coat_snow" -> matrix(0f, .1f, 1.22f)
    else -> null
}?.let { ColorFilter.colorMatrix(it) }

/** A hue turn, then saturation, then brightness (with a little extra red or blue). */
private fun matrix(deg: Float, sat: Float, bright: Float, r: Float = 1f, b: Float = 1f): ColorMatrix {
    val a = Math.toRadians(deg.toDouble()); val c = cos(a).toFloat(); val sn = sin(a).toFloat()
    val lr = .213f; val lg = .715f; val lb = .072f
    val hue = ColorMatrix(floatArrayOf(
        lr + c * (1 - lr) - sn * lr, lg - c * lg - sn * lg, lb - c * lb + sn * (1 - lb), 0f, 0f,
        lr - c * lr + sn * .143f, lg + c * (1 - lg) + sn * .140f, lb - c * lb - sn * .283f, 0f, 0f,
        lr - c * lr - sn * (1 - lr), lg - c * lg + sn * lg, lb + c * (1 - lb) + sn * lb, 0f, 0f,
        0f, 0f, 0f, 1f, 0f,
    ))
    val satM = ColorMatrix().apply { setToSaturation(sat) }
    val scale = ColorMatrix().apply { setToScale(bright * r, bright, bright * b, 1f) }
    satM.timesAssign(hue)
    scale.timesAssign(satM)
    return scale
}
