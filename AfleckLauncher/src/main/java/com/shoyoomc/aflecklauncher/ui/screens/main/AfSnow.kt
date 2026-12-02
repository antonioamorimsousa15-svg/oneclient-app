package com.shoyoomc.aflecklauncher.ui.screens.main

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import kotlin.math.PI
import kotlin.math.sin

private class AfFlake(val x: Float, val phase: Float, val cycles: Int, val r: Float, val sway: Float, val a: Float)

/** Neve caindo por cima do launcher (só no tema "Neve"). Não recebe toques. */
@Composable
fun AfSnow(modifier: Modifier = Modifier) {
    if (AfThemeState.themeId != "neve") return
    val flakes = remember {
        val rnd = java.util.Random(7)
        List(130) {
            AfFlake(
                x = rnd.nextFloat(), phase = rnd.nextFloat(), cycles = 2 + rnd.nextInt(4),
                r = 1.2f + rnd.nextFloat() * 2.6f, sway = 6f + rnd.nextFloat() * 18f,
                a = 0.35f + rnd.nextFloat() * 0.5f
            )
        }
    }
    val t by rememberInfiniteTransition(label = "afsnow").animateFloat(
        initialValue = 0f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(60000, easing = LinearEasing), RepeatMode.Restart),
        label = "afsnowt"
    )
    Canvas(modifier) {
        val d = density
        for (f in flakes) {
            val y = ((f.phase + t * f.cycles) % 1f) * (size.height + 20f * d) - 10f * d
            val x = (((f.x + t * f.cycles * 0.12f) % 1f) * size.width) + sin((t * f.cycles * 2f + f.phase) * 2f * PI.toFloat()) * f.sway * d
            drawCircle(Color.White.copy(alpha = f.a), f.r * d, Offset(x, y))
        }
    }
}
