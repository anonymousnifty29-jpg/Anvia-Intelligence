package com.wangzan101.mika.voicecall.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.graphicsLayer
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.wangzan101.mika.ui.theme.MikaTheme
import com.wangzan101.mika.ui.theme.MikaType
import kotlinx.coroutines.delay

private val bitColors = listOf(
    Color(0xFFFFC94A),
    Color(0xFF55B8F2),
    Color(0xFF64C995),
    Color(0xFFB58AF4),
    Color(0xFFFF916A),
)
private val bitNames = listOf("Sunny", "Blue", "Sprout", "Nova", "Ember")

/** Five lightweight animated companions that react to the active voice-call state. */
@Composable
fun AnviaBitsCompanions(
    level: Float,
    speaking: Boolean,
    working: Boolean,
    modifier: Modifier = Modifier,
) {
    var active by remember { mutableIntStateOf(0) }
    LaunchedEffect(working) {
        while (true) {
            delay(if (working) 1050 else 1650)
            active = (active + 1) % bitColors.size
        }
    }
    Row(
        modifier = modifier.padding(vertical = 7.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        bitColors.indices.forEach { index ->
            val selected = index == active
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(horizontal = 5.dp),
            ) {
                BitCharacter(
                    color = bitColors[index],
                    active = selected,
                    mouthOpen = selected && speaking && level > 0.025f,
                    modifier = Modifier.size(43.dp),
                )
                Text(
                    bitNames[index],
                    style = MikaType.Micro,
                    color = if (selected) MikaTheme.colors.ink else MikaTheme.colors.ink3,
                )
            }
        }
    }
}

@Composable
private fun BitCharacter(
    color: Color,
    active: Boolean,
    mouthOpen: Boolean,
    modifier: Modifier = Modifier,
) {
    val scale by animateFloatAsState(
        targetValue = if (active) 1.13f else 0.91f,
        animationSpec = spring(dampingRatio = 0.48f, stiffness = 360f),
        label = "bit-bounce",
    )
    val outline = MikaTheme.colors.ink.copy(alpha = 0.16f)
    Canvas(modifier.graphicsLayer { scaleX = scale; scaleY = scale }) {
        val unit = size.minDimension
        val center = Offset(size.width / 2f, size.height / 2f)
        val radius = unit * 0.37f
        if (active) drawCircle(color.copy(alpha = 0.16f), radius = radius * 1.28f, center = center)
        drawCircle(color = color, radius = radius, center = center)
        drawCircle(color = outline, radius = radius, center = center, style = Stroke(width = unit * 0.025f))
        val eyeY = center.y - radius * 0.16f
        val eyeRadius = unit * 0.035f
        drawCircle(Color(0xFF20232B), eyeRadius, Offset(center.x - radius * 0.34f, eyeY))
        drawCircle(Color(0xFF20232B), eyeRadius, Offset(center.x + radius * 0.34f, eyeY))
        val mouthWidth = radius * if (mouthOpen) 0.48f else 0.62f
        val mouthHeight = if (mouthOpen) radius * 0.42f else radius * 0.25f
        val mouthTop = center.y + radius * 0.20f
        if (mouthOpen) {
            drawOval(
                Color(0xFF34252B),
                topLeft = Offset(center.x - mouthWidth / 2f, mouthTop),
                size = Size(mouthWidth, mouthHeight),
            )
        } else {
            drawArc(
                color = Color(0xFF34252B),
                startAngle = 20f,
                sweepAngle = 140f,
                useCenter = false,
                topLeft = Offset(center.x - mouthWidth / 2f, mouthTop - mouthHeight * 0.35f),
                size = Size(mouthWidth, mouthHeight),
                style = Stroke(width = unit * 0.045f, cap = StrokeCap.Round),
            )
        }
        if (active) {
            drawCircle(Color.White.copy(alpha = 0.9f), unit * 0.025f, Offset(center.x - radius * 0.48f, center.y - radius * 0.48f))
        }
    }
}
