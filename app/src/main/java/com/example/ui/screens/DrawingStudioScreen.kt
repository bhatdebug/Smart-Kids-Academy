package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.BookmarkAdded
import androidx.compose.material.icons.filled.CleaningServices
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.CurriculumQuizzes
import com.example.ui.AcademyUiState
import com.example.ui.components.SectionHeader
import com.example.ui.theme.BerryPurple
import com.example.ui.theme.DrawingPaletteColors
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.SunnyGoldSoft

private data class DrawStroke(
    val color: Color,
    val width: Float,
    val points: List<Offset>
)

@Composable
fun DrawingStudioScreen(
    state: AcademyUiState,
    onSaveDrawing: (String, String, Int) -> Unit,
    onDeleteDrawing: (Int) -> Unit,
    onSpeak: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val templates = CurriculumQuizzes.drawingTemplates
    var selectedTemplate by remember { mutableStateOf(templates.first()) }
    var activeColor by remember { mutableStateOf(DrawingPaletteColors[6]) }
    var brushSize by remember { mutableFloatStateOf(14f) }
    val strokes = remember { mutableStateListOf<DrawStroke>() }
    var currentPoints by remember { mutableStateOf<List<Offset>>(emptyList()) }

    // Interactive color mixer state
    var mixA by remember { mutableStateOf(Color(0xFFEF4444)) }
    var mixB by remember { mutableStateOf(Color(0xFFFACC15)) }
    val mixedResult = remember(mixA, mixB) {
        Color(
            red = (mixA.red + mixB.red) / 2f,
            green = (mixA.green + mixB.green) / 2f,
            blue = (mixA.blue + mixB.blue) / 2f
        )
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            SectionHeader(
                title = "Art & Drawing Studio",
                subtitle = "Trace cute guides, paint freely & mix magic colors!"
            )
        }

        // Template Selector
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(templates) { tmpl ->
                    FilterChip(
                        selected = selectedTemplate.id == tmpl.id,
                        onClick = {
                            selectedTemplate = tmpl
                            onSpeak("Let's draw a ${tmpl.title}!")
                        },
                        label = { Text(tmpl.title) }
                    )
                }
            }
        }

        // Step-by-step Tutorial Card
        item {
            Surface(
                color = SunnyGoldSoft,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text("Steps for ${selectedTemplate.title}:", style = MaterialTheme.typography.titleSmall)
                    selectedTemplate.steps.forEach { step ->
                        Text(step, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }

        // Interactive Canvas
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(2.dp, BerryPurple.copy(alpha = 0.35f)),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(310.dp)
                        .testTag("drawing_canvas")
                        .pointerInput(activeColor, brushSize) {
                            detectDragGestures(
                                onDragStart = { offset -> currentPoints = listOf(offset) },
                                onDrag = { change, _ ->
                                    change.consume()
                                    currentPoints = currentPoints + change.position
                                },
                                onDragEnd = {
                                    if (currentPoints.isNotEmpty()) {
                                        strokes.add(DrawStroke(activeColor, brushSize, currentPoints))
                                        currentPoints = emptyList()
                                    }
                                },
                                onDragCancel = { currentPoints = emptyList() }
                            )
                        }
                ) {
                    drawTemplateGuide(selectedTemplate.id)
                    strokes.forEach { s -> drawStrokePath(s) }
                    if (currentPoints.size > 1) {
                        drawStrokePath(DrawStroke(activeColor, brushSize, currentPoints))
                    }
                }
            }
        }

        // Color Palette
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(DrawingPaletteColors) { color ->
                    val isSelected = activeColor == color
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clickable { activeColor = color },
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(if (isSelected) 38.dp else 30.dp)
                                .clip(CircleShape)
                                .background(color)
                                .border(
                                    width = if (isSelected) 3.dp else 1.5.dp,
                                    color = if (isSelected) Color(0xFF1E293B) else Color(0xFFCBD5E1),
                                    shape = CircleShape
                                )
                        )
                    }
                }
            }
        }

        // Brush Sizes & Actions
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(8f to "Thin", 16f to "Med", 28f to "Big").forEach { (w, lbl) ->
                        FilterChip(
                            selected = brushSize == w,
                            onClick = { brushSize = w },
                            label = { Text(lbl) }
                        )
                    }
                }
                Row {
                    IconButton(onClick = { if (strokes.isNotEmpty()) strokes.removeAt(strokes.lastIndex) }) {
                        Icon(Icons.AutoMirrored.Filled.Undo, contentDescription = "Undo stroke")
                    }
                    IconButton(onClick = { strokes.clear() }) {
                        Icon(Icons.Filled.CleaningServices, contentDescription = "Clear canvas")
                    }
                }
            }
        }

        item {
            Button(
                onClick = {
                    val count = strokes.size
                    onSaveDrawing("${selectedTemplate.title} Painting", selectedTemplate.id, count)
                },
                enabled = strokes.isNotEmpty(),
                colors = ButtonDefaults.buttonColors(containerColor = MeadowGreen),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("save_drawing_button")
            ) {
                Icon(Icons.Filled.Save, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("Save My Masterpiece (+5 Stars)")
            }
        }

        // Color Mixer Mini Lab
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Magic Color Mixer", style = MaterialTheme.typography.titleMedium)
                    val primaries = listOf(Color(0xFFEF4444), Color(0xFFFACC15), Color(0xFF2563EB), Color(0xFFFFFFFF))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Color 1", style = MaterialTheme.typography.labelSmall)
                            Spacer(Modifier.height(4.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                primaries.forEach { c ->
                                    Box(
                                        modifier = Modifier
                                            .size(28.dp)
                                            .clip(CircleShape)
                                            .background(c)
                                            .border(if (mixA == c) 3.dp else 1.dp, Color.DarkGray, CircleShape)
                                            .clickable { mixA = c }
                                    )
                                }
                            }
                        }
                        Text("=", style = MaterialTheme.typography.headlineMedium)
                        Box(
                            modifier = Modifier
                                .size(52.dp)
                                .clip(CircleShape)
                                .background(mixedResult)
                                .border(2.dp, Color.DarkGray, CircleShape)
                                .clickable { activeColor = mixedResult }
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Color 2:", style = MaterialTheme.typography.labelSmall, modifier = Modifier.align(Alignment.CenterVertically))
                        primaries.forEach { c ->
                            Box(
                                modifier = Modifier
                                    .size(28.dp)
                                    .clip(CircleShape)
                                    .background(c)
                                    .border(if (mixB == c) 3.dp else 1.dp, Color.DarkGray, CircleShape)
                                    .clickable { mixB = c }
                            )
                        }
                        Spacer(Modifier.weight(1f))
                        FilledTonalButton(onClick = { activeColor = mixedResult }) {
                            Text("Use Mix")
                        }
                    }
                }
            }
        }

        // Saved Masterpieces List
        if (state.savedDrawings.isNotEmpty()) {
            item {
                Text("Saved Gallery (${state.savedDrawings.size})", style = MaterialTheme.typography.titleLarge)
            }
            items(state.savedDrawings, key = { it.id }) { art ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(Icons.Filled.BookmarkAdded, contentDescription = null, tint = MeadowGreen)
                        Column(modifier = Modifier.weight(1f)) {
                            Text(art.title, style = MaterialTheme.typography.titleMedium)
                            Text("${art.strokeCount} colorful strokes saved offline", style = MaterialTheme.typography.bodySmall)
                        }
                        IconButton(onClick = { onDeleteDrawing(art.id) }) {
                            Icon(Icons.Filled.Delete, contentDescription = "Delete drawing")
                        }
                    }
                }
            }
        }

        item { Spacer(Modifier.height(16.dp)) }
    }
}

private fun DrawScope.drawStrokePath(stroke: DrawStroke) {
    if (stroke.points.size < 2) return
    val path = Path().apply {
        moveTo(stroke.points.first().x, stroke.points.first().y)
        for (i in 1 until stroke.points.size) {
            lineTo(stroke.points[i].x, stroke.points[i].y)
        }
    }
    drawPath(
        path = path,
        color = stroke.color,
        style = Stroke(width = stroke.width, cap = StrokeCap.Round, join = StrokeJoin.Round)
    )
}

private fun DrawScope.drawTemplateGuide(templateId: String) {
    val dash = Stroke(
        width = 4f,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(14f, 12f), 0f)
    )
    val guideColor = Color(0xFFCBD5E1)
    val cx = size.width / 2f
    val cy = size.height / 2f

    when (templateId) {
        "sun" -> {
            drawCircle(guideColor, radius = 90f, center = Offset(cx, cy), style = dash)
            for (i in 0 until 8) {
                val angle = i * Math.PI / 4.0
                drawLine(
                    guideColor,
                    Offset(cx + (110f * kotlin.math.cos(angle)).toFloat(), cy + (110f * kotlin.math.sin(angle)).toFloat()),
                    Offset(cx + (155f * kotlin.math.cos(angle)).toFloat(), cy + (155f * kotlin.math.sin(angle)).toFloat()),
                    strokeWidth = 4f
                )
            }
        }
        "house" -> {
            drawRect(guideColor, Offset(cx - 110f, cy - 20f), Size(220f, 150f), style = dash)
            val roof = Path().apply {
                moveTo(cx - 135f, cy - 20f)
                lineTo(cx, cy - 135f)
                lineTo(cx + 135f, cy - 20f)
                close()
            }
            drawPath(roof, guideColor, style = dash)
            drawRect(guideColor, Offset(cx - 25f, cy + 55f), Size(50f, 75f), style = dash)
        }
        "rocket" -> {
            drawOval(guideColor, Offset(cx - 55f, cy - 130f), Size(110f, 220f), style = dash)
            drawCircle(guideColor, 26f, Offset(cx, cy - 50f), style = dash)
        }
        "flower" -> {
            drawCircle(guideColor, 36f, Offset(cx, cy - 40f), style = dash)
            for (i in 0 until 6) {
                val a = i * Math.PI / 3.0
                drawCircle(
                    guideColor,
                    32f,
                    Offset(cx + (62f * kotlin.math.cos(a)).toFloat(), cy - 40f + (62f * kotlin.math.sin(a)).toFloat()),
                    style = dash
                )
            }
            drawLine(guideColor, Offset(cx, cy + 40f), Offset(cx, cy + 160f), strokeWidth = 4f)
        }
        "fish" -> {
            drawOval(guideColor, Offset(cx - 115f, cy - 65f), Size(190f, 130f), style = dash)
            val tail = Path().apply {
                moveTo(cx + 75f, cy)
                lineTo(cx + 155f, cy - 55f)
                lineTo(cx + 155f, cy + 55f)
                close()
            }
            drawPath(tail, guideColor, style = dash)
        }
        else -> Unit
    }
}
