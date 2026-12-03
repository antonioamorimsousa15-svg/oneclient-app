package com.shoyoomc.aflecklauncher.ui.screens.main

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

/** Fundo padrão do launcher: engrenagens e quadrados em grafite escuro. */
@Composable
fun AfAuroraBackground(
    modifier: Modifier = Modifier,
    c1: Color = AfAccent,
    c2: Color = AfAccent2,
    animated: Boolean = false
) {
    androidx.compose.foundation.layout.Box(modifier) {
        androidx.compose.foundation.Image(
            painter = androidx.compose.ui.res.painterResource(com.shoyoomc.aflecklauncher.R.drawable.af_bg_storm),
            contentDescription = null,
            contentScale = androidx.compose.ui.layout.ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        if (AfThemeState.themeId == "afleck") {
            androidx.compose.foundation.layout.Box(
                Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.68f))
            )
        }
    }
}
