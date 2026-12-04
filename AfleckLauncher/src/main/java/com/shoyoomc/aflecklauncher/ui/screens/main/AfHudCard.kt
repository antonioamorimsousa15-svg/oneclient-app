package com.shoyoomc.aflecklauncher.ui.screens.main

import androidx.compose.foundation.background
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.Outline
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.unit.dp

/** Forma HUD: cantos cortados assimétricos (estilo painel aeroespacial). */
internal val AfHudShape = CutCornerShape(topStart = 16.dp, topEnd = 4.dp, bottomEnd = 16.dp, bottomStart = 4.dp)

/**
 * Cartão HUD Afleck: vidro escuro translúcido + linhas de varredura + borda neon com brilho,
 * trilho lateral com losango e colchetes nos cantos. Vale para cartões de versão e de conta.
 */
internal fun Modifier.afHudCard(selected: Boolean = false, rail: Boolean = true): Modifier = composed {
    val ac = AfAccent
    val ac2 = AfAccent2
    val base = lerp(AfThemeState.base, Color.Black, 0.6f)
    this
        .clip(AfHudShape)
        .background(
            Brush.horizontalGradient(
                listOf(
                    base.copy(alpha = if (selected) 0.70f else 0.52f),
                    base.copy(alpha = if (selected) 0.52f else 0.34f)
                )
            ),
            AfHudShape
        )
        .drawWithContent {
            var y = 0f
            val step = 5.dp.toPx()
            while (y < size.height) {
                drawLine(Color.White.copy(alpha = 0.035f), Offset(0f, y), Offset(size.width, y), 1f)
                y += step
            }
            if (selected) {
                drawRect(Brush.horizontalGradient(listOf(ac.copy(alpha = 0.22f), Color.Transparent)))
            }
            drawContent()
            val o = AfHudShape.createOutline(size, layoutDirection, this)
            for (i in 3 downTo 1) {
                afDrawOutline(
                    o,
                    Brush.linearGradient(listOf(ac.copy(alpha = (if (selected) 0.12f else 0.06f) * (4 - i)), ac2.copy(alpha = (if (selected) 0.12f else 0.06f) * (4 - i)))),
                    style = Stroke(i * 2.2.dp.toPx())
                )
            }
            afDrawOutline(o, Brush.linearGradient(listOf(ac, ac2)), style = Stroke(1.4.dp.toPx()))
            // colchetes nos cantos livres
            val b = 2.dp.toPx(); val l = 16.dp.toPx()
            drawRect(ac, Offset(size.width - l, 0f), Size(l, b))
            drawRect(ac, Offset(size.width - b, 0f), Size(b, l))
            drawRect(ac, Offset(0f, size.height - b), Size(l, b))
            drawRect(ac, Offset(0f, size.height - l), Size(b, l))
            if (rail) {
                val top = size.height * 0.2f
                val h = size.height * 0.6f
                drawRect(Brush.verticalGradient(listOf(ac, ac2), startY = top, endY = top + h), Offset(22.dp.toPx(), top), Size(3.dp.toPx(), h))
                val cx = 12.dp.toPx(); val cy = size.height * 0.5f; val r = 6.dp.toPx()
                drawPath(Path().apply {
                    moveTo(cx, cy - r); lineTo(cx + r, cy); lineTo(cx, cy + r); lineTo(cx - r, cy); close()
                }, ac)
            }
        }
}

private fun DrawScope.afDrawOutline(outline: Outline, brush: Brush, style: Stroke) {
    if (outline is Outline.Generic) drawPath(outline.path, brush, style = style)
}
