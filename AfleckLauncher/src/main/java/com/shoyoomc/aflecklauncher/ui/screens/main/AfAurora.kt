package com.shoyoomc.aflecklauncher.ui.screens.main

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

/** Fundo "Céu de Vidro": gradiente azul-gelo para azul profundo, feixes de luz diagonais, reflexos de painel e brilho suave. Estático. */
@Composable
fun AfAuroraBackground(
    modifier: Modifier = Modifier,
    c1: Color = AfAccent,
    c2: Color = AfAccent2,
    animated: Boolean = false
) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        val d = density
        drawRect(
            Brush.verticalGradient(
                listOf(Color(0xFF9ED8F7), Color(0xFF4F9AD8), Color(0xFF1F5BA6), Color(0xFF123F82)),
                startY = 0f,
                endY = h
            )
        )
        // sol/brilho no canto superior esquerdo (janela do céu)
        drawCircle(
            Brush.radialGradient(listOf(Color.White.copy(alpha = 0.55f), Color.Transparent), center = Offset(w * 0.10f, h * 0.02f), radius = w * 0.55f),
            radius = w * 0.55f, center = Offset(w * 0.10f, h * 0.02f)
        )
        drawCircle(
            Brush.radialGradient(listOf(c1.copy(alpha = 0.30f), Color.Transparent), center = Offset(w * 0.95f, h * 0.95f), radius = w * 0.55f),
            radius = w * 0.55f, center = Offset(w * 0.95f, h * 0.95f)
        )
        // feixes de luz diagonais (reflexos no piso de vidro)
        for (k in 0..3) {
            val x0 = w * (0.05f + k * 0.26f)
            val beam = androidx.compose.ui.graphics.Path().apply {
                moveTo(x0, h); lineTo(x0 + w * 0.10f, h); lineTo(x0 + w * 0.10f + h * 0.55f, 0f); lineTo(x0 + h * 0.55f, 0f); close()
            }
            drawPath(beam, Color.White.copy(alpha = 0.05f))
        }
        // faixas de luz em degrau, no alto à direita
        val strips = androidx.compose.ui.graphics.Path()
        for (k in 0..3) {
            val o = k * 9f * d
            strips.moveTo(w * 0.62f + o, 18f * d + o)
            strips.lineTo(w * 0.82f + o, 18f * d + o)
            strips.lineTo(w * 0.90f + o, 46f * d + o)
        }
        drawPath(strips, Color.White.copy(alpha = 0.35f), style = androidx.compose.ui.graphics.drawscope.Stroke(1.5f * d))
        // vinheta leve nas bordas
        drawRect(Brush.radialGradient(listOf(Color.Transparent, Color(0xFF0A2E66).copy(alpha = 0.35f)), center = Offset(w / 2f, h / 2f), radius = maxOf(w, h) * 0.8f))
    }
}
