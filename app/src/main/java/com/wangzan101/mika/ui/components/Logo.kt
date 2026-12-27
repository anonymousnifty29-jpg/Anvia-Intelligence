package com.wangzan101.mika.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import kotlin.math.pow

/**
 * Temporary ANVIA identity mark: a clean infinity symbol in the brand tile.
 * Replace the vector with the supplied original ANVIA artwork once that asset is added.
 */
@Composable
fun AnviaLogo(
    size: Dp,
    modifier: Modifier = Modifier,
    corner: Dp = size * 0.28f,
    shape: Shape = RoundedCornerShape(corner),
) {
    Box(
        modifier = modifier.size(size).clip(shape).background(
            Brush.linearGradient(listOf(Color(0xFF172554), Color(0xFF4F46E5), Color(0xFF0EA5E9)))
        ),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(Modifier.size(size * 0.72f)) {
            val w = this.size.width
            val h = this.size.height
            val p = Path().apply {
                moveTo(w * 0.50f, h * 0.50f)
                cubicTo(w * 0.25f, h * 0.08f, w * 0.04f, h * 0.25f, w * 0.04f, h * 0.50f)
                cubicTo(w * 0.04f, h * 0.76f, w * 0.27f, h * 0.92f, w * 0.50f, h * 0.50f)
                cubicTo(w * 0.73f, h * 0.08f, w * 0.96f, h * 0.24f, w * 0.96f, h * 0.50f)
                cubicTo(w * 0.96f, h * 0.76f, w * 0.73f, h * 0.92f, w * 0.50f, h * 0.50f)
            }
            drawPath(p, Color.White, style = Stroke(width = w * 0.095f, cap = StrokeCap.Round))
        }
    }
}

/** Compatibility wrapper for existing screens; renders ANVIA identity, never the legacy artwork. */
@Composable
fun MikaLogo(size: Dp, modifier: Modifier = Modifier, corner: Dp = size * 0.28f, shape: Shape = RoundedCornerShape(corner)) {
    AnviaLogo(size = size, modifier = modifier, corner = corner, shape = shape)
}

/** Kept for source compatibility. New UI must use AnviaLogo rather than a legacy bitmap. */
@Composable
fun rememberMikaLogoPainter() = androidx.compose.ui.res.painterResource(com.wangzan101.mika.R.drawable.mika_launcher_art)

/**
 * Superellipse used by the drawer brand tile.
 */
object SquircleShape : Shape {
    override fun createOutline(
        size: androidx.compose.ui.geometry.Size,
        layoutDirection: androidx.compose.ui.unit.LayoutDirection,
        density: androidx.compose.ui.unit.Density,
    ): androidx.compose.ui.graphics.Outline {
        val path = Path()
        val rx = size.width / 2
        val ry = size.height / 2
        val steps = 96
        for (i in 0 until steps) {
            val t = 2 * Math.PI * i / steps
            val c = kotlin.math.cos(t)
            val s = kotlin.math.sin(t)
            val x = rx + rx * kotlin.math.sign(c) * kotlin.math.abs(c).pow(2.0 / 5)
            val y = ry + ry * kotlin.math.sign(s) * kotlin.math.abs(s).pow(2.0 / 5)
            if (i == 0) path.moveTo(x.toFloat(), y.toFloat()) else path.lineTo(x.toFloat(), y.toFloat())
        }
        path.close()
        return androidx.compose.ui.graphics.Outline.Generic(path)
    }
}
