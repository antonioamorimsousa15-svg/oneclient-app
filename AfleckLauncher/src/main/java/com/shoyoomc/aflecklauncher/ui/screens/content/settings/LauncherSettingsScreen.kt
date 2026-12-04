/*
 * Zalith Launcher 2
 * Copyright (C) 2025-2026 MovTery <movtery228@qq.com> and contributors
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.
 * See the GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/gpl-3.0.txt>.
 */

package com.shoyoomc.aflecklauncher.ui.screens.content.settings

import com.shoyoomc.aflecklauncher.ui.screens.main.afLiquidGlass
import com.shoyoomc.aflecklauncher.ui.screens.main.afLiquidPrism
import androidx.compose.animation.core.animateFloat
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.border
import com.shoyoomc.aflecklauncher.ui.screens.main.afHud
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.layout.width
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.material3.nonInteractiveScrollbar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.materialkolor.PaletteStyle
import com.movtery.colorpicker.ColorPickerController
import com.movtery.colorpicker.components.HueBarPicker
import com.movtery.colorpicker.rememberColorPickerController
import com.shoyoomc.aflecklauncher.R
import com.shoyoomc.aflecklauncher.contract.MediaPickerContract
import com.shoyoomc.aflecklauncher.coroutine.Task
import com.shoyoomc.aflecklauncher.coroutine.TaskSystem
import com.shoyoomc.aflecklauncher.path.PathManager
import com.shoyoomc.aflecklauncher.setting.AllSettings
import com.shoyoomc.aflecklauncher.setting.enums.AppLanguage
import com.shoyoomc.aflecklauncher.setting.enums.BackgroundBlur
import com.shoyoomc.aflecklauncher.setting.enums.DarkMode
import com.shoyoomc.aflecklauncher.setting.enums.MirrorSourceType
import com.shoyoomc.aflecklauncher.setting.enums.applyLanguage
import com.shoyoomc.aflecklauncher.setting.unit.floatRange
import com.shoyoomc.aflecklauncher.ui.androidText
import com.shoyoomc.aflecklauncher.ui.base.BaseScreen
import com.shoyoomc.aflecklauncher.ui.components.AnimatedColumn
import com.shoyoomc.aflecklauncher.ui.components.IconTextButton
import com.shoyoomc.aflecklauncher.ui.components.MarqueeText
import com.shoyoomc.aflecklauncher.ui.components.RadioCard
import com.shoyoomc.aflecklauncher.ui.components.SimpleAlertDialog
import com.shoyoomc.aflecklauncher.ui.components.SimpleEditDialog
import com.shoyoomc.aflecklauncher.ui.components.TitleAndSummary
import com.shoyoomc.aflecklauncher.ui.components.animated
import com.shoyoomc.aflecklauncher.ui.components.fadeEdge
import com.shoyoomc.aflecklauncher.ui.components.rememberDialogMaxHeight
import com.shoyoomc.aflecklauncher.ui.components.toColorOrNull
import com.shoyoomc.aflecklauncher.ui.components.toHex
import com.shoyoomc.aflecklauncher.ui.components.verticalScrollWithBar
import com.shoyoomc.aflecklauncher.ui.screens.NestedNavKey
import com.shoyoomc.aflecklauncher.ui.screens.NormalNavKey
import com.shoyoomc.aflecklauncher.ui.screens.TitledNavKey
import com.shoyoomc.aflecklauncher.ui.screens.content.elements.DisabledAlpha
import com.shoyoomc.aflecklauncher.ui.screens.content.settings.layouts.CardPosition
import com.shoyoomc.aflecklauncher.ui.screens.content.settings.layouts.EnumSettingsCard
import com.shoyoomc.aflecklauncher.ui.screens.content.settings.layouts.IntSliderSettingsCard
import com.shoyoomc.aflecklauncher.ui.screens.content.settings.layouts.ListSettingsCard
import com.shoyoomc.aflecklauncher.ui.screens.content.settings.layouts.SettingsCard
import com.shoyoomc.aflecklauncher.ui.screens.content.settings.layouts.SettingsCardColumn
import com.shoyoomc.aflecklauncher.ui.screens.content.settings.layouts.SwitchSettingsCard
import com.shoyoomc.aflecklauncher.ui.systemLocaleStringResource
import com.shoyoomc.aflecklauncher.ui.theme.ColorThemeType
import com.shoyoomc.aflecklauncher.ui.theme.cardColor
import com.shoyoomc.aflecklauncher.ui.theme.onCardColor
import com.shoyoomc.aflecklauncher.utils.file.shareFile
import com.shoyoomc.aflecklauncher.utils.isChinaMainland
import com.shoyoomc.aflecklauncher.utils.logging.Logger
import com.shoyoomc.aflecklauncher.utils.string.getMessageOrToString
import com.shoyoomc.aflecklauncher.viewmodel.BackgroundViewModel
import com.shoyoomc.aflecklauncher.viewmodel.ErrorViewModel
import com.shoyoomc.aflecklauncher.viewmodel.LocalBackgroundViewModel
import kotlinx.coroutines.Dispatchers
import java.io.File

private const val TAG = "LauncherSettingsScreen"

private sealed interface CustomColorOperation {
    data object None : CustomColorOperation
    /** 展示自定义主题颜色 Dialog */
    data object Dialog: CustomColorOperation
}

/** Linha com caixa de ícone, título, resumo e seta à direita. */
@Composable
private fun AfLinkRow(iconRes: Int, title: String, summary: String, onClick: () -> Unit) {
    val ac = com.shoyoomc.aflecklauncher.ui.screens.main.AfAccent
    val shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .afLiquidPrism(shape)
            .clickable(onClick = onClick)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Box(
            Modifier.size(56.dp).clip(androidx.compose.foundation.shape.RoundedCornerShape(14.dp))
                .background(androidx.compose.ui.graphics.Brush.linearGradient(listOf(ac, com.shoyoomc.aflecklauncher.ui.screens.main.AfAccent2))),
            contentAlignment = Alignment.Center
        ) {
            Icon(painterResource(iconRes), null, tint = androidx.compose.ui.graphics.Color(0xFF020712), modifier = Modifier.size(28.dp))
        }
        Column(Modifier.weight(1f)) {
            Text(title, color = com.shoyoomc.aflecklauncher.ui.screens.main.AfText, fontSize = 18.sp, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
            Text(summary, color = com.shoyoomc.aflecklauncher.ui.screens.main.AfDim, fontSize = 12.sp)
        }
        Text("›", color = ac, fontSize = 24.sp)
    }
}

/** Linha "Estúdio de temas": ícone, texto e o tema atual à direita. */
@Composable
private fun AfThemeStudioRow(onClick: () -> Unit) {
    val ac = com.shoyoomc.aflecklauncher.ui.screens.main.AfAccent
    val themeName = com.shoyoomc.aflecklauncher.ui.screens.main.AfThemeState.themes
        .find { it.id == com.shoyoomc.aflecklauncher.ui.screens.main.AfThemeState.themeId }?.name ?: ""
    val shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .afLiquidPrism(shape)
            .clickable(onClick = onClick)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Box(
            Modifier.size(56.dp).clip(androidx.compose.foundation.shape.RoundedCornerShape(14.dp))
                .background(androidx.compose.ui.graphics.Brush.linearGradient(listOf(ac, com.shoyoomc.aflecklauncher.ui.screens.main.AfAccent2))),
            contentAlignment = Alignment.Center
        ) {
            Icon(painterResource(R.drawable.af_sym_paint), null, tint = androidx.compose.ui.graphics.Color(0xFF020712), modifier = Modifier.size(28.dp))
        }
        Column(Modifier.weight(1f)) {
            Text("Estúdio de temas", color = com.shoyoomc.aflecklauncher.ui.screens.main.AfText, fontSize = 18.sp, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
            Text("Troque o tema do Afleck com prévia da tela inicial, ajustes de cor e degradê animado.", color = com.shoyoomc.aflecklauncher.ui.screens.main.AfDim, fontSize = 12.sp)
        }
        Column(horizontalAlignment = Alignment.End) {
            Text("TEMA ATUAL", color = ac, fontSize = 10.sp, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
            Text(themeName, color = com.shoyoomc.aflecklauncher.ui.screens.main.AfText, fontSize = 16.sp, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
        }
        Text("›", color = ac, fontSize = 24.sp)
    }
}

/** Faixa do tema: 1560 x 455, retângulo de canto pequeno. A foto escolhida na galeria cobre a faixa inteira e uma luz branca vai e volta por cima. */
@Composable
private fun AfThemeBanner(onPickImage: () -> Unit) {
    val slot = com.shoyoomc.aflecklauncher.ui.screens.main.rememberAfSlot("themeBanner")
    val shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp)
    val sweep by androidx.compose.animation.core.rememberInfiniteTransition(label = "themeBannerSweep").animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = androidx.compose.animation.core.infiniteRepeatable(
            animation = androidx.compose.animation.core.tween(2600, easing = androidx.compose.animation.core.LinearEasing),
            repeatMode = androidx.compose.animation.core.RepeatMode.Reverse
        ),
        label = "themeBannerSweepX"
    )
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .aspectRatio(1560f / 455f)
            .clip(shape)
            .background(
                androidx.compose.ui.graphics.Brush.linearGradient(
                    listOf(
                        androidx.compose.ui.graphics.Color(0xFF050505),
                        androidx.compose.ui.graphics.Color(0xFF6E6E6E),
                        androidx.compose.ui.graphics.Color(0xFFEDEDED),
                        androidx.compose.ui.graphics.Color(0xFF3C3C3C),
                        androidx.compose.ui.graphics.Color(0xFF0A0A0A)
                    )
                )
            )
            .clickable { onPickImage() }
            .drawWithContent {
                drawContent()
                val band = size.width * 0.28f
                val x = (size.width + band) * sweep - band
                drawRect(
                    androidx.compose.ui.graphics.Brush.horizontalGradient(
                        listOf(
                            androidx.compose.ui.graphics.Color.Transparent,
                            androidx.compose.ui.graphics.Color.White.copy(alpha = 0.38f),
                            androidx.compose.ui.graphics.Color.Transparent
                        ),
                        startX = x, endX = x + band
                    ),
                    topLeft = androidx.compose.ui.geometry.Offset(x, 0f),
                    size = androidx.compose.ui.geometry.Size(band, size.height)
                )
            }
            .border(2.dp, com.shoyoomc.aflecklauncher.ui.screens.main.AfAccent, shape)
    ) {
        if (slot.uri != null) {
            com.shoyoomc.aflecklauncher.ui.screens.main.AfSlotImage(slot, null, Modifier.matchParentSize())
        } else {
            androidx.compose.foundation.Canvas(
                Modifier
                    .align(Alignment.Center)
                    .fillMaxHeight(0.55f)
                    .aspectRatio(1f)
            ) {
                val w = size.width
                val sw = w * 0.07f
                val white = androidx.compose.ui.graphics.Color.White
                drawRoundRect(
                    white, topLeft = androidx.compose.ui.geometry.Offset(sw / 2, sw / 2),
                    size = androidx.compose.ui.geometry.Size(w - sw, size.height - sw),
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(w * 0.14f),
                    style = androidx.compose.ui.graphics.drawscope.Stroke(sw)
                )
                drawCircle(white, radius = w * 0.09f, center = androidx.compose.ui.geometry.Offset(w * 0.32f, size.height * 0.30f))
                val p = androidx.compose.ui.graphics.Path().apply {
                    moveTo(w * 0.08f, size.height * 0.80f)
                    lineTo(w * 0.36f, size.height * 0.52f)
                    lineTo(w * 0.52f, size.height * 0.68f)
                    lineTo(w * 0.68f, size.height * 0.46f)
                    lineTo(w * 0.92f, size.height * 0.76f)
                }
                drawPath(p, white, style = androidx.compose.ui.graphics.drawscope.Stroke(sw, cap = androidx.compose.ui.graphics.StrokeCap.Round, join = androidx.compose.ui.graphics.StrokeJoin.Round))
            }
        }
    }
}

@Composable
fun LauncherSettingsScreen(
    key: NestedNavKey.Settings,
    settingsScreenKey: TitledNavKey?,
    mainScreenKey: TitledNavKey?,
    submitError: (ErrorViewModel.ThrowableMessage) -> Unit,
) {
    val context = LocalContext.current

    BaseScreen(
        Triple(key, mainScreenKey, false),
        Triple(NormalNavKey.Settings.Launcher, settingsScreenKey, false)
    ) { isVisible ->
        AnimatedColumn(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScrollWithBar(state = rememberScrollState())
                .padding(all = 12.dp),
            isVisible = isVisible
        ) {
            AnimatedItem { ctx ->
                SettingsCardColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .animated(ctx)
                ) {
                    var showThemeStudio by remember { mutableStateOf(false) }
                    if (showThemeStudio) {
                        com.shoyoomc.aflecklauncher.ui.screens.main.AfThemeStudioDialog { showThemeStudio = false }
                    }
                    var langOpen by remember { mutableStateOf(false) }
                    val currentLang = AllSettings.launcherLanguage.state
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 4.dp)
                            .clip(androidx.compose.foundation.shape.RoundedCornerShape(5.dp))
                    ) {
                        SettingsCard(
                            position = CardPosition.Top,
                            modifier = Modifier.fillMaxWidth(),
                            title = systemLocaleStringResource(R.string.settings_launcher_language),
                            summary = if (currentLang == AppLanguage.FOLLOW_SYSTEM) systemLocaleStringResource(currentLang.textRes)
                            else stringResource(currentLang.textRes),
                            onClick = { langOpen = !langOpen },
                            trailingIcon = { Text(if (langOpen) "⌃" else "⌄") }
                        )
                        if (langOpen) {
                            Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)) {
                                com.shoyoomc.aflecklauncher.ui.screens.main.AfPickGrid(AppLanguage.entries) { lang, cardModifier ->
                                    com.shoyoomc.aflecklauncher.ui.screens.main.AfPickCard(
                                        title = if (lang == AppLanguage.FOLLOW_SYSTEM) systemLocaleStringResource(lang.textRes)
                                        else stringResource(lang.textRes),
                                        selected = currentLang == lang,
                                        modifier = cardModifier,
                                        onClick = {
                                            AllSettings.launcherLanguage.save(lang)
                                            applyLanguage(lang)
                                            langOpen = false
                                        }
                                    )
                                }
                            }
                        }
                    }

                    var showBannerPicker by remember { mutableStateOf(false) }
                    if (showBannerPicker) {
                        com.shoyoomc.aflecklauncher.ui.screens.main.AfSlotDialog(
                            "Foto da faixa do tema",
                            "Escolha uma foto da galeria. Ela cobre a faixa inteira.",
                            com.shoyoomc.aflecklauncher.ui.screens.main.rememberAfSlot("themeBanner")
                        ) { showBannerPicker = false }
                    }
                    AfThemeStudioRow(onClick = { showThemeStudio = true })

                    SwitchSettingsCard(
                        modifier = Modifier.fillMaxWidth(),
                        position = CardPosition.Middle,
                        unit = AllSettings.launcherFestivalEffects,
                        title = stringResource(R.string.settings_launcher_festivals_effects_title),
                        summary = stringResource(R.string.settings_launcher_festivals_effects_summary)
                    )

                    SwitchSettingsCard(
                        modifier = Modifier.fillMaxWidth(),
                        position = CardPosition.Bottom,
                        unit = AllSettings.launcherFullScreen,
                        title = stringResource(R.string.settings_launcher_full_screen_title),
                        summary = stringResource(R.string.settings_launcher_full_screen_summary)
                    )
                }
            }

            //Wallpapers e animações do launcher (abre uma tela com as opções)
            AnimatedItem { ctx ->
                SettingsCardColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .animated(ctx)
                ) {
                    var wallpaperOpen by remember { mutableStateOf(false) }
                    AfLinkRow(
                        iconRes = R.drawable.ic_image_filled,
                        title = "Wallpaper principal e outros",
                        summary = "Wallpaper · Brilho · Animações de transição",
                        onClick = { wallpaperOpen = true }
                    )
                    if (wallpaperOpen) {
                        AfWallpaperAnimDialog(submitError = submitError, onClose = { wallpaperOpen = false })
                    }
                }
            }

            AnimatedItem { ctx ->
                SettingsCardColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .animated(ctx)
                ) {
                    //这些镜像源都是为了改善中国大陆内陆的网络环境而存在的
                    //境外不需要这些镜像源，反而可能拖慢境外的下载速度
                    //所以不应该向中国境外开放这些选项
                    val isChinaMainland = remember { isChinaMainland() }
                    if (isChinaMainland) {
                        ListSettingsCard(
                            modifier = Modifier.fillMaxWidth(),
                            position = CardPosition.Top,
                            unit = AllSettings.gameDownloadSource,
                            items = MirrorSourceType.entries,
                            title = stringResource(R.string.settings_launcher_mirror_game_source_title),
                            getItemText = { stringResource(it.textRes) }
                        )

                        ListSettingsCard(
                            modifier = Modifier.fillMaxWidth(),
                            position = CardPosition.Middle,
                            unit = AllSettings.addonPlatformSource,
                            items = MirrorSourceType.entries,
                            title = stringResource(R.string.settings_launcher_mirror_addon_platform_source_title),
                            getItemText = { stringResource(it.textRes) }
                        )
                    }

                    IntSliderSettingsCard(
                        modifier = Modifier.fillMaxWidth(),
                        position = if (isChinaMainland) {
                            CardPosition.Middle
                        } else {
                            CardPosition.Top
                        },
                        unit = AllSettings.launcherLogRetentionDays,
                        title = stringResource(R.string.settings_launcher_log_retention_days_title),
                        summary = stringResource(R.string.settings_launcher_log_retention_days_summary),
                        valueRange = AllSettings.launcherLogRetentionDays.floatRange,
                        suffix = stringResource(R.string.unit_day)
                    )

                    SettingsCard(
                        modifier = Modifier.fillMaxWidth(),
                        position = CardPosition.Bottom,
                        title = stringResource(R.string.settings_launcher_log_share_title),
                        summary = stringResource(R.string.settings_launcher_log_share_summary),
                        onClick = {
                            TaskSystem.submitTask(
                                Task.runTask(
                                    id = "ZIP_LOGS",
                                    task = { task ->
                                        task.updateProgress(-1f)
                                        task.updateMessage(androidText(R.string.settings_launcher_log_share_packing))
                                        val logsFile = File(PathManager.DIR_CACHE, "logs.zip")
                                        Logger.pack(logsFile)
                                        task.updateProgress(1f)
                                        task.updateMessage(null)
                                        //分享压缩包
                                        shareFile(
                                            context = context,
                                            file = logsFile
                                        )
                                    },
                                    onError = { e ->
                                        Logger.error(TAG, "Failed to package log files.", e)
                                    }
                                )
                            )
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun CustomColorOperation(
    customColorOperation: CustomColorOperation,
    updateOperation: (CustomColorOperation) -> Unit
) {
    when (customColorOperation) {
        is CustomColorOperation.None -> {}
        is CustomColorOperation.Dialog -> {
            var tempColor by remember {
                mutableStateOf(Color(AllSettings.launcherCustomColor.getValue()))
            }
            //配色主题临时状态
            val originalStyle = remember { AllSettings.launcherCustomPaletteStyle.getValue() }
            var paletteStyle by remember {
                mutableStateOf(originalStyle)
            }

            val colorController = rememberColorPickerController(initialColor = tempColor)
            val currentColor by remember(colorController) { colorController.color }

            CustomThemeDialog(
                colorController = colorController,
                paletteStyle = paletteStyle,
                onPaletteStyleChange = { style ->
                    paletteStyle = style
                    AllSettings.launcherCustomPaletteStyle.updateState(style)
                },
                onChangeFinished = {
                    AllSettings.launcherCustomColor.updateState(currentColor.toArgb())
                },
                onCancel = {
                    //还原颜色、配色主题
                    AllSettings.launcherCustomColor.updateState(colorController.getOriginalColor().toArgb())
                    AllSettings.launcherCustomPaletteStyle.updateState(originalStyle)
                    updateOperation(CustomColorOperation.None)
                },
                onConfirm = { selectedColor ->
                    AllSettings.launcherCustomColor.save(selectedColor.toArgb())
                    AllSettings.launcherCustomPaletteStyle.save(paletteStyle)
                    updateOperation(CustomColorOperation.None)
                },
            )
        }
    }
}

@Composable
private fun CustomThemeDialog(
    colorController: ColorPickerController,
    paletteStyle: PaletteStyle,
    onPaletteStyleChange: (PaletteStyle) -> Unit,
    onChangeFinished: () -> Unit = {},
    onCancel: () -> Unit,
    onConfirm: (Color) -> Unit,
) {
    val selectedColor by colorController.color
    val selectedHex = remember(selectedColor) {
        selectedColor.toHex()
    }

    /**
     * 是否开启编辑Hex对话框
     */
    var editHex by remember {
        mutableStateOf(false)
    }

    Dialog(
        onDismissRequest = {},
        properties = DialogProperties(
            dismissOnClickOutside = false,
            usePlatformDefaultWidth = false
        )
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth(0.55f)
                .heightIn(max = rememberDialogMaxHeight())
                .fillMaxHeight(),
            contentAlignment = Alignment.Center
        ) {
            Surface(
                modifier = Modifier
                    .padding(all = 16.dp)
                    .heightIn(max = (maxHeight - 32.dp).coerceAtMost(rememberDialogMaxHeight()))
                    .wrapContentHeight(),
                shadowElevation = 0.dp,
                color = cardColor(false),
                contentColor = onCardColor(),
                shape = MaterialTheme.shapes.extraLarge
            ) {
                Column(
                    modifier = Modifier.padding(all = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = stringResource(R.string.settings_launcher_color_theme_title),
                        style = MaterialTheme.typography.titleMedium
                    )

                    Column(
                        modifier = Modifier
                            .weight(1f, fill = false)
                            .fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .wrapContentHeight()
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            val scrollState = rememberLazyListState()
                            //颜色风格
                            LazyColumn(
                                modifier = Modifier
                                    .weight(1f)
                                    .fadeEdge(scrollState)
                                    .nonInteractiveScrollbar(
                                        state = scrollState.scrollIndicatorState!!,
                                        orientation = Orientation.Vertical,
                                    ),
                                verticalArrangement = Arrangement.spacedBy(12.dp),
                                state = scrollState,
                            ) {
                                //标题
                                item {
                                    Text(
                                        text = stringResource(R.string.settings_launcher_color_theme_style),
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                }

                                items(PaletteStyle.entries) { style ->
                                    RadioCard(
                                        selected = paletteStyle == style,
                                        text = style.name,
                                        onClick = {
                                            onPaletteStyleChange(style)
                                        }
                                    )
                                }
                            }

                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .verticalScrollWithBar(rememberScrollState()),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                HueBarPicker(
                                    modifier = Modifier
                                        .height(30.dp)
                                        .fillMaxWidth(),
                                    controller = colorController,
                                    onChangeFinished = onChangeFinished
                                )

                                //颜色预览
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    val originalColor = remember {
                                        colorController.getOriginalColor()
                                    }

                                    //初始颜色
                                    Text(
                                        text = originalColor.toHex(),
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(30.dp)
                                            .background(color = originalColor)
                                    )
                                }

                                Column(modifier = Modifier.fillMaxWidth()) {
                                    //当前颜色
                                    Text(
                                        text = selectedHex,
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .weight(1f)
                                                .height(30.dp)
                                                .background(color = selectedColor)
                                        )
                                        //手动编辑Hex
                                        IconButton(
                                            modifier = Modifier.size(36.dp),
                                            onClick = { editHex = true }
                                        ) {
                                            Icon(
                                                painter = painterResource(R.drawable.ic_edit_outlined),
                                                contentDescription = stringResource(R.string.theme_color_picker_edit_hex)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        FilledTonalButton(
                            modifier = Modifier.weight(1f),
                            onClick = {
                                onChangeFinished()
                                onCancel()
                            }
                        ) {
                            MarqueeText(text = stringResource(R.string.generic_cancel))
                        }
                        Button(
                            modifier = Modifier.weight(1f),
                            onClick = {
                                onConfirm(selectedColor)
                            }
                        ) {
                            MarqueeText(text = stringResource(R.string.generic_confirm))
                        }
                    }
                }
            }
        }
    }

    if (editHex) {
        var value by remember {
            mutableStateOf(selectedHex)
        }
        val newColor = remember(value) {
            //尝试转换为颜色对象
            value.toColorOrNull()
        }

        SimpleEditDialog(
            title = stringResource(R.string.theme_color_picker_edit_hex),
            value = value,
            onValueChange = { new ->
                value = new
            },
            isError = newColor == null,
            supportingText = {
                if (newColor == null) {
                    Text(text = stringResource(R.string.theme_color_picker_edit_hex_invalid))
                }
            },
            onDismissRequest = { editHex = false },
            onConfirm = {
                if (newColor != null) {
                    colorController.setColor(newColor.copy(alpha = 1f))
                    editHex = false
                }
            }
        )
    }
}

private sealed interface BackgroundOperation {
    data object None : BackgroundOperation
    data object PreReset : BackgroundOperation
    data object Reset : BackgroundOperation
}

@Composable
private fun CustomBackground(
    backgroundViewModel: BackgroundViewModel,
    submitError: (ErrorViewModel.ThrowableMessage) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var operation by remember { mutableStateOf<BackgroundOperation>(BackgroundOperation.None) }

    BackgroundOperation(
        operation = operation,
        changeOperation = { operation = it },
        backgroundViewModel = backgroundViewModel
    )

    val importErrorText = stringResource(R.string.error_import_image)
    val filePicker = rememberLauncherForActivityResult(
        contract = MediaPickerContract(
            allowImages = true,
            allowVideos = true,
            allowMultiple = false
        )
    ) { result ->
        if (result != null) {
            TaskSystem.submitTask(
                Task.runTask(
                    dispatcher = Dispatchers.IO,
                    task = { task ->
                        task.updateMessage(androidText(R.string.settings_launcher_background_importing))
                        backgroundViewModel.import(context, result[0] /* 取决于上面的allowMultiple，此处一定会是单个元素的列表 */)
                    },
                    onError = { th ->
                        backgroundViewModel.delete()
                        submitError(
                            ErrorViewModel.ThrowableMessage(
                                title = androidText(importErrorText),
                                message = androidText(th.getMessageOrToString())
                            )
                        )
                    }
                )
            )
        }
    }

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .clickable { filePicker.launch(Unit) }
                .padding(all = 16.dp),
        ) {
            TitleAndSummary(
                title = stringResource(R.string.settings_launcher_background_title),
                summary = stringResource(R.string.settings_launcher_background_summary),
            )
        }

        AnimatedVisibility(
            modifier = Modifier.padding(horizontal = 16.dp),
            visible = backgroundViewModel.isValid
        ) {
            IconTextButton(
                painter = painterResource(R.drawable.ic_restart_alt),
                text = stringResource(R.string.generic_reset),
                onClick = {
                    if (operation == BackgroundOperation.None) {
                        operation = BackgroundOperation.PreReset
                    }
                }
            )
        }
    }
}

@Composable
private fun BackgroundOperation(
    operation: BackgroundOperation,
    changeOperation: (BackgroundOperation) -> Unit,
    backgroundViewModel: BackgroundViewModel
) {
    when (operation) {
        is BackgroundOperation.None -> {}
        is BackgroundOperation.PreReset -> {
            SimpleAlertDialog(
                title = stringResource(R.string.generic_reset),
                text = stringResource(R.string.settings_launcher_background_reset_message),
                onConfirm = {
                    changeOperation(BackgroundOperation.Reset)
                },
                onDismiss = {
                    changeOperation(BackgroundOperation.None)
                }
            )
        }
        is BackgroundOperation.Reset -> {
            LaunchedEffect(Unit) {
                backgroundViewModel.delete()
                changeOperation(BackgroundOperation.None)
            }
        }
    }
}

/** Tela com as opções de plano de fundo e de animação do launcher. */
@Composable
private fun AfWallpaperAnimDialog(
    submitError: (ErrorViewModel.ThrowableMessage) -> Unit,
    onClose: () -> Unit
) {
    val shape = com.shoyoomc.aflecklauncher.ui.screens.main.AfCutShape(18.dp)
    Dialog(
        onDismissRequest = onClose,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(0.62f)
                .fillMaxHeight(0.9f)
                .afHud(shape)
                .clip(shape)
                .background(com.shoyoomc.aflecklauncher.ui.screens.main.AfNavy.copy(alpha = 0.92f))
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(R.drawable.ic_image_filled),
                    contentDescription = null,
                    tint = com.shoyoomc.aflecklauncher.ui.screens.main.AfText,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(Modifier.width(10.dp))
                Text(
                    "Wallpaper principal e outros",
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.titleMedium,
                    color = com.shoyoomc.aflecklauncher.ui.screens.main.AfText
                )
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .border(1.dp, com.shoyoomc.aflecklauncher.ui.screens.main.AfBorder, androidx.compose.foundation.shape.CircleShape)
                        .clip(androidx.compose.foundation.shape.CircleShape)
                        .clickable { onClose() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_close),
                        contentDescription = null,
                        tint = com.shoyoomc.aflecklauncher.ui.screens.main.AfText,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScrollWithBar(state = rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
            //启动器背景设置板块
            LocalBackgroundViewModel.current?.let { backgroundViewModel ->
                run {
                    SettingsCardColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                    ) {
                        SettingsCard(
                            modifier = Modifier.fillMaxWidth(),
                            position = CardPosition.Top
                        ) {
                            CustomBackground(
                                modifier = Modifier.fillMaxWidth(),
                                backgroundViewModel = backgroundViewModel,
                                submitError = submitError
                            )
                        }

                        IntSliderSettingsCard(
                            modifier = Modifier.fillMaxWidth(),
                            position = CardPosition.Middle,
                            unit = AllSettings.launcherBackgroundOpacity,
                            title = stringResource(R.string.settings_launcher_background_opacity_title),
                            summary = stringResource(R.string.settings_launcher_background_opacity_summary),
                            valueRange = AllSettings.launcherBackgroundOpacity.floatRange,
                            suffix = "%",
                            enabled = backgroundViewModel.isValid,
                            fineTuningControl = true
                        )

                        IntSliderSettingsCard(
                            modifier = Modifier.fillMaxWidth(),
                            position = CardPosition.Middle,
                            unit = AllSettings.videoBackgroundVolume,
                            title = stringResource(R.string.settings_launcher_background_video_volume_title),
                            summary = stringResource(R.string.settings_launcher_background_video_volume_summary),
                            valueRange = AllSettings.videoBackgroundVolume.floatRange,
                            suffix = "%",
                            enabled = backgroundViewModel.isValid && backgroundViewModel.isVideo,
                            fineTuningControl = true
                        )

                        IntSliderSettingsCard(
                            modifier = Modifier.fillMaxWidth(),
                            position = CardPosition.Bottom,
                            unit = AllSettings.backgroundBlur,
                            title = stringResource(R.string.settings_title_blur),
                            summary = stringResource(R.string.settings_launcher_background_blur_summary),
                            valueRange = AllSettings.backgroundBlur.floatRange,
                            suffix = "Dp",
                            enabled = backgroundViewModel.isValid,
                            fineTuningControl = true,
                            appendContent = {
                                val unit = AllSettings.backgroundBlurType
                                val state = unit.state
                                IconButton(
                                    modifier = Modifier
                                        .padding(start = 12.dp)
                                        .size(32.dp),
                                    colors = IconButtonDefaults.iconButtonColors(
                                        containerColor = MaterialTheme.colorScheme.primary,
                                        contentColor = MaterialTheme.colorScheme.onPrimary,
                                        disabledContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = DisabledAlpha),
                                        disabledContentColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = DisabledAlpha),
                                    ),
                                    onClick = {
                                        unit.save(state.switch())
                                    },
                                    enabled = backgroundViewModel.isValid,
                                ) {
                                    Crossfade(
                                        targetState = state
                                    ) { target ->
                                        val painter = when (target) {
                                            BackgroundBlur.Background -> painterResource(R.drawable.ic_blur_circular_outlined)
                                            BackgroundBlur.Foreground -> painterResource(R.drawable.ic_blur_circular_filled)
                                        }
                                        Icon(
                                            painter = painter,
                                            contentDescription = null
                                        )
                                    }
                                }
                            }
                        )
                    }
                }
            }

            //Formato das bordas
            run {
                val T0 = com.shoyoomc.aflecklauncher.ui.screens.main.AfThemeState
                AfGlowSwitchRow("Bordas arredondadas", "Ligado: botões em pílula e cartões bem arredondados. Desligado: retângulos de 5 dp.", T0.roundStyle) { T0.changeRoundStyle(it) }
            }
            //Brilho (neon) — igual ao padrão Afleck
            run {
                val T = com.shoyoomc.aflecklauncher.ui.screens.main.AfThemeState
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("BRILHO", style = MaterialTheme.typography.labelLarge, color = com.shoyoomc.aflecklauncher.ui.screens.main.AfAccent)
                    AfGlowSwitchRow("Brilho", "Adiciona um brilho neon nas bordas da interface e de cada botão.", T.glowOn) { T.changeGlowOn(it) }
                    AfGlowSliderRow("Nível do brilho", "Define o tamanho do brilho ao redor das bordas.", T.glowLevel, 1, 10, "", T.glowOn) { T.changeGlowLevel(it) }
                    AfGlowSliderRow("Intensidade do brilho", "Define o quão forte o brilho aparece.", T.glowStrength, 5, 100, "%", T.glowOn) { T.changeGlowStrength(it) }
                    AfGlowSwitchRow("Brilho neon animado", "Bordas com neon animado na cor do tema em todo o Launcher", T.neonAnimated, T.glowOn) { T.changeNeonAnimated(it) }
                    AfGlowSliderRow("Espessura do neon", "Define a espessura do neon nas bordas.", T.neonThickness, 1, 10, "", T.glowOn) { T.changeNeonThickness(it) }
                }
            }

            //动画设置板块
            run {
                SettingsCardColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    SwitchSettingsCard(
                        modifier = Modifier.fillMaxWidth(),
                        position = CardPosition.Top,
                        unit = AllSettings.launcherSwapAnimEnabled,
                        title = stringResource(R.string.settings_launcher_swap_anim_enabled_title),
                        summary = stringResource(R.string.settings_launcher_swap_anim_enabled_summary)
                    )

                    IntSliderSettingsCard(
                        modifier = Modifier.fillMaxWidth(),
                        position = CardPosition.Bottom,
                        unit = AllSettings.launcherAnimateSpeedLevel,
                        title = stringResource(R.string.settings_launcher_animate_speed_title),
                        summary = stringResource(R.string.settings_launcher_animate_speed_summary),
                        valueRange = AllSettings.launcherAnimateSpeedLevel.floatRange,
                        valueText = { value -> "×" + (value / 10f) },
                        enabled = AllSettings.launcherSwapAnimEnabled.state,
                    )
                }
            }

            }
        }
    }
}

@Composable
private fun AfGlowSwitchRow(title: String, summary: String, checked: Boolean, enabled: Boolean = true, onChange: (Boolean) -> Unit) {
    Row(
        Modifier.fillMaxWidth().afGlowRowBg().padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall)
            Text(summary, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
        }
        androidx.compose.material3.Switch(checked = checked, onCheckedChange = onChange, enabled = enabled)
    }
}

@Composable
private fun AfGlowSliderRow(title: String, summary: String, value: Int, min: Int, max: Int, suffix: String, enabled: Boolean, onChange: (Int) -> Unit) {
    Column(Modifier.fillMaxWidth().afGlowRowBg().padding(horizontal = 14.dp, vertical = 10.dp)) {
        Text(title, style = MaterialTheme.typography.titleSmall)
        Text(summary, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
        Row(verticalAlignment = Alignment.CenterVertically) {
            androidx.compose.material3.Slider(
                value = value.toFloat(),
                onValueChange = { onChange(it.toInt()) },
                valueRange = min.toFloat()..max.toFloat(),
                enabled = enabled,
                modifier = Modifier.weight(1f)
            )
            Text("$value$suffix", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(start = 12.dp))
        }
    }
}

@androidx.compose.runtime.Composable
private fun Modifier.afGlowRowBg(): Modifier =
    this.afHud(androidx.compose.foundation.shape.RoundedCornerShape(10.dp))
