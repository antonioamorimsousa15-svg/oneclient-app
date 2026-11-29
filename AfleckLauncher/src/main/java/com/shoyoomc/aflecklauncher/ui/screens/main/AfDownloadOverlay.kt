package com.shoyoomc.aflecklauncher.ui.screens.main

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.ImageLoader
import coil3.compose.AsyncImage
import coil3.gif.GifDecoder
import coil3.request.ImageRequest
import coil3.request.allowHardware
import coil3.request.crossfade
import com.shoyoomc.aflecklauncher.R
import com.shoyoomc.aflecklauncher.coroutine.TaskSystem
import com.shoyoomc.aflecklauncher.ui.AndroidStringText
import com.shoyoomc.aflecklauncher.utils.file.formatFileSize

/**
 * Tela de download do Afleck: enquanto houver tarefas (download, instalação),
 * o GIF cobre a tela inteira e o progresso aparece pequeno na lateral direita.
 */
@Composable
fun AfDownloadOverlay() {
    val tasks by TaskSystem.tasksFlow.collectAsStateWithLifecycle()
    var hidden by remember { mutableStateOf(false) }
    LaunchedEffect(tasks.isEmpty()) {
        if (tasks.isEmpty()) hidden = false
    }
    if (tasks.isEmpty() || hidden) return

    val context = LocalContext.current
    val loader = remember { ImageLoader.Builder(context).components { add(GifDecoder.Factory()) }.build() }
    val request = remember {
        ImageRequest.Builder(context)
            .data(R.raw.af_download_fx)
            .allowHardware(false)
            .crossfade(false)
            .build()
    }
    //força o redesenho contínuo para o GIF nunca congelar
    val tick = remember { mutableIntStateOf(0) }
    LaunchedEffect(Unit) {
        while (true) {
            androidx.compose.runtime.withFrameNanos { tick.intValue++ }
        }
    }

    Dialog(
        onDismissRequest = {},
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            dismissOnBackPress = false,
            dismissOnClickOutside = false
        )
    ) {
        Box(Modifier.fillMaxSize().background(Color.Black)) {
            AsyncImage(
                model = request,
                imageLoader = loader,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .drawWithContent {
                        tick.intValue
                        drawContent()
                    }
            )
            val ac = AfAccent
            val shape = AfCutShape(10.dp)
            Column(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(12.dp)
                    .width(170.dp)
                    .fillMaxHeight(0.6f)
                    .background(Color.Black.copy(alpha = 0.55f), shape)
                    .border(1.dp, ac.copy(alpha = 0.6f), shape)
                    .padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text("AF // DOWNLOAD", color = ac, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(tasks, key = { it.id }) { task ->
                        val progress by task.progress.collectAsStateWithLifecycle()
                        val message by task.message.collectAsStateWithLifecycle()
                        val rate by task.rateBytesPerSec.collectAsStateWithLifecycle()
                        Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            message?.let {
                                AndroidStringText(text = it, style = androidx.compose.ui.text.TextStyle(color = Color.White, fontSize = 10.sp))
                            }
                            if (progress < 0f) {
                                LinearProgressIndicator(Modifier.fillMaxWidth(), color = ac, trackColor = Color.White.copy(alpha = 0.15f))
                            } else {
                                LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth(), color = ac, trackColor = Color.White.copy(alpha = 0.15f))
                            }
                            val pct = if (progress >= 0f) "${(progress * 100).toInt()}%" else ""
                            val speed = rate?.let { "${formatFileSize(it)}/s" } ?: ""
                            Text("$pct  $speed".trim(), color = AfDim, fontSize = 9.sp)
                        }
                    }
                }
            }
            Text(
                "OCULTAR",
                color = Color.White,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(12.dp)
                    .background(Color.Black.copy(alpha = 0.55f), AfCutShape(8.dp))
                    .border(1.dp, ac.copy(alpha = 0.6f), AfCutShape(8.dp))
                    .clickable { hidden = true }
                    .padding(horizontal = 10.dp, vertical = 6.dp)
            )
        }
    }
}
