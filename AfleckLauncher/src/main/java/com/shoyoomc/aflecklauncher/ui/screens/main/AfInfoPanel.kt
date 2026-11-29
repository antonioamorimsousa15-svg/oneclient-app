package com.shoyoomc.aflecklauncher.ui.screens.main

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Painel lateral do Afleck para as telas de gerenciamento da versão:
 * mostra o que a tela faz, a pasta usada e algumas dicas rápidas.
 */
@Composable
fun AfInfoPanel(
    code: String,
    title: String,
    description: String,
    folder: String,
    tips: List<String>,
    iconRes: Int,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(16.dp)
    Column(
        modifier = modifier
            .width(230.dp)
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    listOf(
                        androidx.compose.ui.graphics.lerp(AfAccent, Color(0xFF020712), 0.90f),
                        Color(0xFF020712),
                        Color(0xFF01040C)
                    )
                )
            )
            .border(2.dp, AfAccent, shape)
            .verticalScroll(rememberScrollState())
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Box(
                Modifier
                    .size(46.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Brush.linearGradient(listOf(AfAccent, AfAccent2))),
                contentAlignment = Alignment.Center
            ) {
                Icon(painterResource(iconRes), null, tint = Color.Black, modifier = Modifier.size(26.dp))
            }
            Column {
                Text(code, color = AfAccent, fontSize = 11.sp, fontFamily = AfCondensed, letterSpacing = 1.5.sp)
                Text(title, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }

        Text(description, color = Color.White.copy(alpha = 0.85f), fontSize = 13.sp, lineHeight = 18.sp)

        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(Modifier.size(8.dp).clip(RoundedCornerShape(4.dp)).background(AfAccent))
            Text(
                folder,
                color = Color.White,
                fontSize = 12.sp,
                modifier = Modifier
                    .border(1.dp, AfAccent.copy(alpha = 0.7f), RoundedCornerShape(8.dp))
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            )
        }

        val lineColor = AfAccent.copy(alpha = 0.6f)
        Canvas(Modifier.fillMaxWidth().height(2.dp)) {
            drawLine(
                lineColor, Offset(0f, 1f), Offset(size.width, 1f),
                strokeWidth = 2f,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(18f, 10f))
            )
        }

        Text("DICAS", color = AfAccent, fontSize = 12.sp, fontFamily = AfCondensed, letterSpacing = 2.sp)
        tips.forEachIndexed { i, tip ->
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("%02d".format(i + 1), color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                Text(tip, color = Color.White.copy(alpha = 0.85f), fontSize = 12.sp, lineHeight = 17.sp)
            }
        }
        Spacer(Modifier.height(2.dp))
    }
}
