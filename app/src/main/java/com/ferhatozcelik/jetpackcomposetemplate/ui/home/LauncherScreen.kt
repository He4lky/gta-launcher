package com.ferhatozcelik.jetpackcomposetemplate.ui.home

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.sin
import kotlin.random.Random

private val Mint = Color(0xFFA8E6B9)
private val Dim = Color(0xFF7F8C8D)
private val SnowflakePalette = listOf(
    Color(0xFFFF6A63), Color(0xFF73D89A), Color(0xFFFFD166),
    Color(0xFF75C9E8), Color(0xFFFF9E64)
)
private val Sections = listOf(
    "Сюжетный режим" to ("ОДИНОЧНАЯ КАМПАНИЯ" to "СЮЖЕТНЫЙ РЕЖИМ"),
    "Песочница" to ("СВОБОДНЫЙ РЕЖИМ / ПЕСОЧНИЦА" to "СВОБОДНАЯ ИГРА"),
    "Онлайн" to ("МУЛЬТИПЛЕЕР / GTA ONLINE" to "GTA ONLINE")
)

@Composable
fun LauncherScreen() {
    var selectedTab by remember { mutableIntStateOf(0) }
    var activeDialog by remember { mutableStateOf<String?>(null) }
    var selectedSave by remember { mutableStateOf("Сейв: Авто") }
    var saveMenuExpanded by remember { mutableStateOf(false) }
    var resolution by remember { mutableStateOf("614 × 270") }
    var fpsLimit by remember { mutableStateOf("Без лимита") }
    var launchInProgress by remember { mutableStateOf(false) }
    var launchProgress by remember { mutableFloatStateOf(0f) }
    val snackbarHostState = remember { SnackbarHostState() }
    val clipboard = LocalClipboardManager.current
    val scope = rememberCoroutineScope()

    LaunchedEffect(launchInProgress) {
        if (launchInProgress) {
            launchProgress = 0f
            for (step in 1..100) {
                delay(22)
                launchProgress = step / 100f
            }
            launchInProgress = false
            snackbarHostState.showSnackbar("Игра готова к запуску")
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(
        Brush.verticalGradient(
            listOf(Color(0xFF0B1212), Color(0xFF142322), Color(0xFF0A1010))
        )
    )) {
        CityAndSnow(modifier = Modifier.fillMaxSize())
        Column(modifier = Modifier.fillMaxSize()) {
            Header(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it },
                onOpenSection = { activeDialog = it }
            )
            Garland(modifier = Modifier.fillMaxWidth().height(22.dp))

            BoxWithConstraints(modifier = Modifier.weight(1f).fillMaxWidth()) {
                val compact = maxWidth < 760.dp
                Row(
                    modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier.weight(0.58f).fillMaxHeight(),
                        verticalArrangement = Arrangement.Center
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            SnowflakeIcon(Modifier.size(15.dp), Mint)
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = Sections[selectedTab].second.first,
                                color = Mint,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 2.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Spacer(Modifier.height(10.dp))
                        AnimatedContent(
                            targetState = Sections[selectedTab].second.second,
                            label = "mode-title"
                        ) { title ->
                            Text(
                                text = title,
                                color = Color.White,
                                fontSize = if (compact) 30.sp else 39.sp,
                                lineHeight = if (compact) 34.sp else 43.sp,
                                fontWeight = FontWeight.Black,
                                letterSpacing = (-1.3).sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = when (selectedTab) {
                                1 -> "Свободный город, свои правила. Исследуй Лос-Сантос без ограничений."
                                2 -> "Вместе с друзьями — ограбления, гонки и новые истории Лос-Сантоса."
                                else -> "Три героя, один город. История Майкла, Франклина и Тревора в Лос-Сантосе."
                            },
                            color = Color(0xFFB0BEC5),
                            fontSize = 13.sp,
                            lineHeight = 18.sp,
                            maxLines = 2,
                            modifier = Modifier.fillMaxWidth(0.9f)
                        )
                        Spacer(Modifier.height(19.dp))
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Pressable(
                                onClick = { launchInProgress = true },
                                modifier = Modifier.weight(1f).height(48.dp)
                                    .shadow(14.dp, RoundedCornerShape(12.dp), ambientColor = Mint)
                                    .background(Mint, RoundedCornerShape(12.dp))
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxSize(),
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    MarkIcon("play", Modifier.size(16.dp), Color(0xFF0B1212))
                                    Spacer(Modifier.width(9.dp))
                                    Text("ИГРАТЬ", color = Color(0xFF0B1212), fontSize = 14.sp, fontWeight = FontWeight.Black, letterSpacing = 1.sp)
                                }
                            }
                            Box {
                                Pressable(
                                    onClick = { saveMenuExpanded = true },
                                    modifier = Modifier.width(if (compact) 128.dp else 175.dp).height(48.dp)
                                        .background(Color(0xE6182424), RoundedCornerShape(12.dp))
                                        .border(1.dp, Color(0xFF2D3E3E), RoundedCornerShape(12.dp))
                                ) {
                                    Row(Modifier.fillMaxSize().padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                                        Text(selectedSave, color = Color.White, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                        Text("⌄", color = Color.White, fontSize = 17.sp)
                                    }
                                }
                                DropdownMenu(
                                    expanded = saveMenuExpanded,
                                    onDismissRequest = { saveMenuExpanded = false },
                                    modifier = Modifier.background(Color(0xFF182424))
                                ) {
                                    listOf("Сейв: Авто", "Слот 1 — Финал (100%)", "Слот 2 — Ограбление", "Новая игра").forEach { save ->
                                        DropdownMenuItem(
                                            text = { Text(save, color = Color.White, fontSize = 12.sp) },
                                            onClick = { selectedSave = save; saveMenuExpanded = false }
                                        )
                                    }
                                }
                            }
                        }
                    }
                    Box(
                        modifier = Modifier.weight(0.42f).fillMaxHeight(),
                        contentAlignment = Alignment.Center
                    ) {
                        FiveEmblem(modifier = Modifier.fillMaxWidth(if (compact) 0.9f else 0.82f).height(if (compact) 135.dp else 220.dp))
                    }
                }
            }
            BottomBar(
                resolution = resolution,
                fpsLimit = fpsLimit,
                onCopyPath = {
                    clipboard.setText(AnnotatedString("/sdcard/games/gtav"))
                    scope.launch { snackbarHostState.showSnackbar("Путь скопирован в буфер обмена") }
                },
                onOpenDisplay = { activeDialog = "Разрешение и FPS" }
            )
        }
        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 52.dp)
        )
    }

    activeDialog?.let { title ->
        if (title == "Разрешение и FPS") {
            DisplayDialog(
                resolution = resolution,
                fpsLimit = fpsLimit,
                onResolution = { resolution = it },
                onFps = { fpsLimit = it },
                onDismiss = { activeDialog = null }
            )
        } else {
            SectionDialog(title = title, onDismiss = { activeDialog = null })
        }
    }

    if (launchInProgress) {
        AlertDialog(
            onDismissRequest = { launchInProgress = false },
            containerColor = Color(0xFF13201F),
            title = { Text("Подготовка игры", color = Color.White, fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Загружаем Лос-Сантос…", color = Color(0xFFB0BEC5), fontSize = 13.sp)
                    LinearProgressIndicator(
                        progress = { launchProgress },
                        modifier = Modifier.fillMaxWidth().height(5.dp).clip(CircleShape),
                        color = Mint,
                        trackColor = Color(0xFF263635)
                    )
                    Text("${(launchProgress * 100).toInt()}%", color = Mint, fontSize = 11.sp)
                }
            },
            confirmButton = {
                TextButton(onClick = { launchInProgress = false }) {
                    Text("ОТМЕНА", color = Mint)
                }
            }
        )
    }
}

@Composable
private fun Header(selectedTab: Int, onTabSelected: (Int) -> Unit, onOpenSection: (String) -> Unit) {
    BoxWithConstraints(Modifier.fillMaxWidth()) {
        val compact = maxWidth < 680.dp
        Row(
            modifier = Modifier.fillMaxWidth().height(56.dp).padding(horizontal = 24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier.width(if (compact) 124.dp else 177.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("GRAND THEFT", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Black, letterSpacing = 1.6.sp, lineHeight = 11.sp)
                    Text("AUTO", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Black, letterSpacing = 1.sp, lineHeight = 19.sp)
                }
                Text("V", color = Mint, fontSize = 29.sp, fontWeight = FontWeight.Black, modifier = Modifier.padding(start = 3.dp))
                SnowflakeIcon(Modifier.padding(start = 4.dp).size(12.dp), Color.White)
            }
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(if (compact) 5.dp else 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Sections.forEachIndexed { index, (label, _) ->
                    val color by animateColorAsState(if (selectedTab == index) Color.White else Dim, label = "tab-color")
                    Column(
                        modifier = Modifier.clip(RoundedCornerShape(8.dp)).clickable { onTabSelected(index) }.padding(horizontal = 6.dp, vertical = 7.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(label, color = color, fontSize = if (compact) 10.sp else 11.sp, fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Medium, maxLines = 1)
                        Spacer(Modifier.height(4.dp))
                        Box(Modifier.width(if (selectedTab == index) 30.dp else 0.dp).height(2.dp).background(Mint, CircleShape))
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(7.dp), verticalAlignment = Alignment.CenterVertically) {
                HeaderIcon("doc", compact, onClick = { onOpenSection("Журнал заданий") })
                HeaderIcon("car", compact, highlighted = true, onClick = { onOpenSection("Гараж") })
                HeaderPill("puzzle", "Моды", "11", onOpenSection, compact)
                HeaderPill("palette", "Redux", "2", onOpenSection, compact)
                HeaderPill("settings", "Настройки", null, onOpenSection, compact)
            }
        }
    }
}

@Composable
private fun HeaderIcon(icon: String, compact: Boolean, highlighted: Boolean = false, onClick: () -> Unit) {
    Pressable(
        onClick = onClick,
        modifier = Modifier.size(34.dp).clip(RoundedCornerShape(9.dp))
            .background(if (highlighted) Color(0x3326A8E6) else Color(0x44192323))
            .border(1.dp, if (highlighted) Color(0xFF80D6B2) else Color(0x332D3E3E), RoundedCornerShape(9.dp))
    ) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            MarkIcon(icon, Modifier.size(if (compact) 15.dp else 17.dp), if (highlighted) Mint else Color(0xFFBFCBCB))
        }
    }
}

@Composable
private fun HeaderPill(icon: String, title: String, badge: String?, onOpenSection: (String) -> Unit, compact: Boolean) {
    Pressable(
        onClick = { onOpenSection(title) },
        modifier = Modifier.height(34.dp).clip(RoundedCornerShape(18.dp))
            .background(Color(0x991A2626))
            .border(1.dp, Color(0x33FFFFFF), RoundedCornerShape(18.dp))
            .padding(horizontal = if (compact) 6.dp else 10.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(if (compact) 3.dp else 6.dp)) {
            MarkIcon(icon, Modifier.size(if (compact) 12.dp else 15.dp), Color(0xFFE0E8E7))
            Text(title, color = Color.White, fontSize = if (compact) 8.sp else 10.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
            if (badge != null) {
                Box(Modifier.size(if (compact) 14.dp else 17.dp).background(Color(0xFF354141), CircleShape), contentAlignment = Alignment.Center) {
                    Text(badge, color = Color(0xFFDCE6E5), fontSize = if (compact) 8.sp else 9.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun BottomBar(resolution: String, fpsLimit: String, onCopyPath: () -> Unit, onOpenDisplay: () -> Unit) {
    Column(Modifier.fillMaxWidth().height(44.dp)) {
        Box(Modifier.fillMaxWidth().height(1.dp).background(Color(0x1FFFFFFF)))
        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(15.dp).background(Mint, CircleShape), contentAlignment = Alignment.Center) {
                    MarkIcon("check", Modifier.size(10.dp), Color(0xFF0B1212))
                }
                Spacer(Modifier.width(8.dp))
                Text("Игра установлена", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Medium)
                Spacer(Modifier.width(11.dp))
                Box(Modifier.width(1.dp).height(13.dp).background(Color(0xFF536060)))
                Spacer(Modifier.width(11.dp))
                Text(
                    "/sdcard/games/gtav",
                    color = Color(0xFF98A7A7),
                    fontSize = 10.sp,
                    fontFamily = FontFamily.Monospace,
                    modifier = Modifier.clip(RoundedCornerShape(4.dp)).clickable(onClick = onCopyPath).padding(vertical = 4.dp)
                )
            }
            Pressable(
                onClick = onOpenDisplay,
                modifier = Modifier.clip(RoundedCornerShape(8.dp)).padding(horizontal = 3.dp, vertical = 4.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    MarkIcon("monitor", Modifier.size(16.dp), Color(0xFF889696))
                    Spacer(Modifier.width(8.dp))
                    Text("$resolution · $fpsLimit", color = Color(0xFFE5EBEA), fontSize = 10.sp)
                    Spacer(Modifier.width(7.dp))
                    Text("›", color = Color(0xFFB0BEC5), fontSize = 20.sp, lineHeight = 20.sp)
                }
            }
        }
    }
}

@Composable
private fun Garland(modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "garland")
    val pulse by transition.animateFloat(
        initialValue = 0.55f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1000, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "bulb-pulse"
    )
    Canvas(modifier) {
        if (size.width <= 0f || size.height <= 0f) return@Canvas

        val y = size.height * 0.23f
        drawLine(Color(0xFF4A5552), Offset(0f, y), Offset(size.width, y), 1.dp.toPx())
        val gap = 48.dp.toPx()
        if (gap <= 0f) return@Canvas
        val count = (size.width / gap).toInt().coerceAtLeast(1)
        for (i in 0..count) {
            val x = i * size.width / count
            val drop = (i % 2) * 2.5.dp.toPx() + 5.dp.toPx()
            val color = SnowflakePalette[i % SnowflakePalette.size]
            drawLine(Color(0xFF48534F), Offset(x, y), Offset(x, y + drop), 1.dp.toPx())
            drawCircle(color.copy(alpha = 0.14f * pulse), 9.dp.toPx(), Offset(x, y + drop + 3.dp.toPx()))
            drawCircle(color.copy(alpha = 0.78f * pulse), 3.dp.toPx(), Offset(x, y + drop + 3.dp.toPx()))
        }
    }
}

@Composable
private fun CityAndSnow(modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "atmosphere")
    val drift by transition.animateFloat(
        0f, 1f,
        infiniteRepeatable(tween(5000, easing = FastOutSlowInEasing), RepeatMode.Restart),
        label = "snow-drift"
    )
    Canvas(modifier) {
        if (size.width <= 0f || size.height <= 0f) return@Canvas

        val random = Random(53)
        val buildings = 22
        val baseY = size.height * 0.82f
        val width = size.width / buildings
        repeat(buildings) { i ->
            val h = size.height * (0.12f + random.nextFloat() * 0.25f)
            val x = i * width
            drawRect(
                color = if (i % 2 == 0) Color(0xFF0E1818) else Color(0xFF111E1E),
                topLeft = Offset(x, baseY - h),
                size = Size(width + 2f, h + size.height * 0.18f)
            )
            val rows = (h / 10.dp.toPx()).toInt().coerceAtLeast(2)
            val cols = (width / 8.dp.toPx()).toInt().coerceAtLeast(1)
            repeat(rows * cols) { cell ->
                val wx = x + 3.dp.toPx() + (cell % cols) * 8.dp.toPx()
                val wy = baseY - h + 5.dp.toPx() + (cell / cols) * 10.dp.toPx()
                if (wx < x + width && wy < baseY) {
                    val lit = (cell + i * 7) % 9 == 0
                    if (lit) {
                        val tint = if ((cell + i) % 3 == 0) Color(0xFF83C8D7) else Color(0xFFFFD58A)
                        drawRect(tint.copy(alpha = 0.28f + 0.24f * (0.5f + 0.5f * sin(drift * 2 * PI + i + cell).toFloat())), Offset(wx, wy), Size(2.dp.toPx(), 2.dp.toPx()))
                    }
                }
            }
        }
        val snowRandom = Random(2026)
        repeat(78) { i ->
            val x0 = snowRandom.nextFloat() * size.width
            val y0 = snowRandom.nextFloat() * size.height
            val speed = 0.25f + snowRandom.nextFloat() * 0.75f
            val y = (y0 + drift * size.height * speed) % size.height
            val x = (x0 + sin((drift * 2 * PI + i) * 2.1).toFloat() * (3.dp.toPx() + (i % 4) * 1.5.dp.toPx()) + size.width) % size.width
            val radius = (0.7f + (i % 5) * 0.22f).dp.toPx()
            val color = if (i % 3 == 0) Color(0xFFB8E8F0) else Color.White
            drawCircle(color.copy(alpha = 0.20f + (i % 5) * 0.07f), radius, Offset(x, y))
            if (i % 8 == 0) {
                drawLine(color.copy(alpha = 0.30f), Offset(x - radius * 2, y), Offset(x + radius * 2, y), 0.7.dp.toPx(), cap = StrokeCap.Round)
                drawLine(color.copy(alpha = 0.30f), Offset(x, y - radius * 2), Offset(x, y + radius * 2), 0.7.dp.toPx(), cap = StrokeCap.Round)
                drawLine(color.copy(alpha = 0.30f), Offset(x - radius * 1.4f, y - radius * 1.4f), Offset(x + radius * 1.4f, y + radius * 1.4f), 0.7.dp.toPx(), cap = StrokeCap.Round)
            }
        }
    }
}

@Composable
private fun FiveEmblem(modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "emblem-float")
    val offset by transition.animateFloat(
        -5f, 5f,
        infiniteRepeatable(tween(2400, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "float-y"
    )
    Box(modifier, contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            if (size.width <= 0f || size.height <= 0f) return@Canvas

            drawCircle(
                Brush.radialGradient(listOf(Color(0x4478D9A5), Color.Transparent)),
                radius = size.minDimension * 0.48f,
                center = Offset(size.width * 0.52f, size.height * 0.53f + offset.dp.toPx())
            )
        }
        Column(
            modifier = Modifier.fillMaxSize().padding(vertical = 8.dp).wrapContentHeight(Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("GTA", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Black, letterSpacing = (-1).sp, style = androidx.compose.ui.text.TextStyle(shadow = androidx.compose.ui.graphics.Shadow(Color.Black, Offset(2f, 3f), 3f)))
                Spacer(Modifier.width(7.dp))
                Box(Modifier.width(2.dp).height(32.dp).background(Color(0xFFCAD4D3)))
                Spacer(Modifier.width(8.dp))
                Text("V", color = Color(0xFFE4E9E8), fontSize = 106.sp, lineHeight = 108.sp, fontWeight = FontWeight.Black, style = androidx.compose.ui.text.TextStyle(brush = Brush.verticalGradient(listOf(Color.White, Color(0xFF778381))), shadow = androidx.compose.ui.graphics.Shadow(Color(0xFF000000), Offset(4f, 5f), 5f)))
            }
            Row(
                modifier = Modifier.padding(top = (-12).dp).background(Brush.horizontalGradient(listOf(Color(0xFF4C885E), Color(0xFFB5E4B7), Color(0xFF3B7250))), RoundedCornerShape(3.dp))
                    .border(1.dp, Color(0xFFDBE9DC), RoundedCornerShape(3.dp)).padding(horizontal = 15.dp, vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("FIVE", color = Color(0xFF15221A), fontSize = 12.sp, fontWeight = FontWeight.Black, letterSpacing = 3.sp)
            }
        }
    }
}

@Composable
private fun Pressable(onClick: () -> Unit, modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.94f else 1f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "press-scale"
    )
    Box(
        modifier = modifier.clickable(interactionSource = interaction, indication = null, onClick = onClick)
            .then(Modifier)
            .graphicsScale(scale),
        contentAlignment = Alignment.Center
    ) { content() }
}

@Composable
private fun SectionDialog(title: String, onDismiss: () -> Unit) {
    var enabled by remember { mutableStateOf(true) }
    var alerts by remember { mutableStateOf(false) }
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color(0xF0172424),
        title = { Text(title, color = Color.White, fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Быстрые параметры раздела", color = Color(0xFFB0BEC5), fontSize = 13.sp)
                ToggleRow("Активировать раздел", enabled) { enabled = it }
                ToggleRow("Уведомления", alerts) { alerts = it }
                Text("Изменения применяются к текущему профилю.", color = Color(0xFF7F8C8D), fontSize = 11.sp)
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("ГОТОВО", color = Mint) } }
    )
}

@Composable
private fun DisplayDialog(
    resolution: String,
    fpsLimit: String,
    onResolution: (String) -> Unit,
    onFps: (String) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color(0xF0172424),
        title = { Text("Экран и производительность", color = Color.White, fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("РАЗРЕШЕНИЕ", color = Mint, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                    listOf("614 × 270", "1280 × 720", "Нативное").forEach { choice ->
                        ChoiceChip(choice, selected = resolution == choice) { onResolution(choice) }
                    }
                }
                Text("ЛИМИТ КАДРОВ", color = Mint, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                    listOf("30", "60", "120", "Без лимита").forEach { choice ->
                        ChoiceChip(choice, selected = fpsLimit == choice) { onFps(choice) }
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("ГОТОВО", color = Mint) } }
    )
}

@Composable
private fun ChoiceChip(text: String, selected: Boolean, onClick: () -> Unit) {
    Text(
        text,
        color = if (selected) Color(0xFF102017) else Color(0xFFD6DFDE),
        fontSize = 10.sp,
        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
        modifier = Modifier.clip(RoundedCornerShape(8.dp))
            .background(if (selected) Mint else Color(0xFF243332))
            .clickable(onClick = onClick).padding(horizontal = 8.dp, vertical = 8.dp)
    )
}

@Composable
private fun ToggleRow(title: String, checked: Boolean, onToggle: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp))
            .clickable { onToggle(!checked) }.padding(vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(title, color = Color(0xFFE5EBEA), fontSize = 12.sp)
        Box(
            Modifier.width(36.dp).height(20.dp).clip(CircleShape)
                .background(if (checked) Mint else Color(0xFF485654)).padding(3.dp),
            contentAlignment = if (checked) Alignment.CenterEnd else Alignment.CenterStart
        ) {
            Box(Modifier.size(14.dp).background(Color.White, CircleShape))
        }
    }
}

@Composable
private fun SnowflakeIcon(modifier: Modifier, color: Color) {
    Canvas(modifier) {
        val center = Offset(size.width / 2f, size.height / 2f)
        val radius = size.minDimension * 0.43f
        for (angle in 0..2) {
            val theta = angle * PI / 3
            val dx = (radius * kotlin.math.cos(theta)).toFloat()
            val dy = (radius * kotlin.math.sin(theta)).toFloat()
            drawLine(color, Offset(center.x - dx, center.y - dy), Offset(center.x + dx, center.y + dy), 1.3.dp.toPx(), cap = StrokeCap.Round)
        }
    }
}

@Composable
private fun MarkIcon(name: String, modifier: Modifier = Modifier, color: Color = Color.White) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        val stroke = (size.minDimension * 0.095f).coerceAtLeast(1.2.dp.toPx())
        fun line(x1: Float, y1: Float, x2: Float, y2: Float, width: Float = stroke) {
            drawLine(color, Offset(x1 * w, y1 * h), Offset(x2 * w, y2 * h), width, cap = StrokeCap.Round)
        }
        when (name) {
            "play" -> {
                val path = Path().apply { moveTo(w * 0.28f, h * 0.15f); lineTo(w * 0.82f, h * 0.5f); lineTo(w * 0.28f, h * 0.85f); close() }
                drawPath(path, color)
            }
            "doc" -> {
                drawRoundRect(color, Offset(w * .2f, h * .12f), Size(w * .6f, h * .76f), androidx.compose.ui.geometry.CornerRadius(w * .08f), style = Stroke(stroke))
                line(.34f, .34f, .67f, .34f); line(.34f, .5f, .67f, .5f); line(.34f, .66f, .58f, .66f)
            }
            "car" -> {
                line(.16f, .62f, .22f, .42f); line(.22f, .42f, .38f, .3f); line(.38f, .3f, .68f, .3f); line(.68f, .3f, .82f, .48f)
                line(.12f, .62f, .88f, .62f); line(.12f, .62f, .16f, .78f); line(.84f, .62f, .82f, .78f); line(.16f, .78f, .32f, .78f); line(.68f, .78f, .82f, .78f)
                drawCircle(color, w * .09f, Offset(w * .29f, h * .75f)); drawCircle(color, w * .09f, Offset(w * .7f, h * .75f))
            }
            "puzzle" -> {
                drawRoundRect(color, Offset(w * .17f, h * .18f), Size(w * .66f, h * .64f), androidx.compose.ui.geometry.CornerRadius(w * .12f), style = Stroke(stroke))
                drawCircle(Color(0xFF1A2626), w * .13f, Offset(w * .5f, h * .18f))
                drawCircle(Color(0xFF1A2626), w * .13f, Offset(w * .83f, h * .5f))
                line(.5f, .35f, .5f, .78f); line(.18f, .5f, .4f, .5f)
            }
            "palette" -> {
                val path = Path().apply { moveTo(w * .5f, h * .12f); cubicTo(w * .18f, h * .12f, w * .1f, h * .38f, w * .1f, h * .55f); cubicTo(w * .1f, h * .8f, w * .3f, h * .88f, w * .48f, h * .88f); cubicTo(w * .58f, h * .88f, w * .58f, h * .74f, w * .68f, h * .74f); cubicTo(w * .82f, h * .74f, w * .9f, h * .65f, w * .9f, h * .51f); cubicTo(w * .9f, h * .28f, w * .74f, h * .12f, w * .5f, h * .12f); close() }
                drawPath(path, color, style = Stroke(stroke))
                listOf(Offset(.32f, .36f), Offset(.52f, .28f), Offset(.7f, .41f), Offset(.34f, .59f)).forEach { drawCircle(color, w * .045f, Offset(it.x * w, it.y * h)) }
            }
            "settings" -> {
                drawCircle(color, w * .31f, Offset(w / 2f, h / 2f), style = Stroke(stroke))
                drawCircle(color, w * .11f, Offset(w / 2f, h / 2f))
                for (i in 0..7) {
                    val a = i * PI / 4
                    val x1 = .5f + .34f * kotlin.math.cos(a).toFloat()
                    val y1 = .5f + .34f * kotlin.math.sin(a).toFloat()
                    val x2 = .5f + .45f * kotlin.math.cos(a).toFloat()
                    val y2 = .5f + .45f * kotlin.math.sin(a).toFloat()
                    line(x1, y1, x2, y2, stroke * 1.6f)
                }
            }
            "check" -> { line(.17f, .52f, .42f, .75f, stroke * 1.35f); line(.42f, .75f, .84f, .24f, stroke * 1.35f) }
            "monitor" -> {
                drawRoundRect(color, Offset(w * .1f, h * .13f), Size(w * .8f, h * .58f), androidx.compose.ui.geometry.CornerRadius(w * .06f), style = Stroke(stroke))
                line(.5f, .72f, .5f, .86f); line(.32f, .88f, .68f, .88f)
            }
        }
    }
}

private fun Modifier.graphicsScale(scale: Float): Modifier = graphicsLayer {
    scaleX = scale
    scaleY = scale
}
