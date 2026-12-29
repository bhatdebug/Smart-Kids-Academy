package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Backspace
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.curriculum.CurriculumWorld
import com.example.ui.components.AcademyAsyncImage
import com.example.ui.components.SpeakButton
import com.example.ui.theme.AcademyBlue
import com.example.ui.theme.CoralOrange
import com.example.ui.theme.CoralOrangeSoft
import com.example.ui.theme.IndigoNight
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MeadowGreenSoft
import com.example.ui.theme.RosePink
import com.example.ui.theme.RosePinkSoft
import com.example.ui.theme.SunnyGold
import com.example.ui.theme.SunnyGoldSoft
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun MathsInteractiveLab(
    onSpeak: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Tables 1–20", "Count 1–1000", "Clock", "Fractions")

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.5.dp, CoralOrange.copy(alpha = 0.35f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Interactive Maths Lab",
                style = MaterialTheme.typography.titleLarge,
                color = CoralOrange
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(tabs.indices.toList()) { i ->
                    Surface(
                        modifier = Modifier.clickable { selectedTab = i },
                        shape = RoundedCornerShape(50),
                        color = if (selectedTab == i) CoralOrange else CoralOrangeSoft
                    ) {
                        Text(
                            text = tabs[i],
                            style = MaterialTheme.typography.labelMedium,
                            color = if (selectedTab == i) Color.White else CoralOrange,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                        )
                    }
                }
            }

            when (selectedTab) {
                0 -> TimesTableExplorer(onSpeak = onSpeak)
                1 -> Counting1000Explorer(onSpeak = onSpeak)
                2 -> ClockLearner(onSpeak = onSpeak)
                else -> FractionVisualizer(onSpeak = onSpeak)
            }
        }
    }
}

@Composable
private fun TimesTableExplorer(onSpeak: (String) -> Unit) {
    var table by remember { mutableIntStateOf(2) }
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Table of $table",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { if (table > 1) table-- }) {
                    Icon(Icons.Filled.Remove, contentDescription = "Previous table")
                }
                IconButton(onClick = { if (table < 20) table++ }) {
                    Icon(Icons.Filled.Add, contentDescription = "Next table")
                }
                SpeakButton(
                    onClick = {
                        val line = (1..5).joinToString(". ") { "$table times $it is ${table * it}" }
                        onSpeak(line)
                    },
                    accentColor = CoralOrange
                )
            }
        }
        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items((1..20).toList()) { num ->
                Surface(
                    modifier = Modifier.clickable { table = num },
                    shape = CircleShape,
                    color = if (num == table) CoralOrange else CoralOrangeSoft
                ) {
                    Box(
                        modifier = Modifier.size(40.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = num.toString(),
                            style = MaterialTheme.typography.labelLarge,
                            color = if (num == table) Color.White else CoralOrange
                        )
                    }
                }
            }
        }
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            for (i in 1..10) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(CoralOrangeSoft.copy(alpha = if (i % 2 == 0) 0.45f else 0.2f))
                        .clickable { onSpeak("$table times $i equals ${table * i}") }
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("$table  ×  $i", style = MaterialTheme.typography.bodyLarge)
                    Text(
                        "=  ${table * i}",
                        style = MaterialTheme.typography.titleMedium,
                        color = CoralOrange,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun Counting1000Explorer(onSpeak: (String) -> Unit) {
    var centuryStart by remember { mutableIntStateOf(1) }
    var skip by remember { mutableIntStateOf(1) }
    val numbers = remember(centuryStart, skip) {
        val end = (centuryStart + 99).coerceAtMost(1000)
        (centuryStart..end step skip).take(25).toList()
    }
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Range: $centuryStart – ${centuryStart + 99}",
                style = MaterialTheme.typography.titleMedium
            )
            Row {
                IconButton(onClick = { if (centuryStart > 1) centuryStart -= 100 }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Previous hundred")
                }
                IconButton(onClick = { if (centuryStart < 901) centuryStart += 100 }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Next hundred")
                }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            listOf(1, 2, 5, 10).forEach { stepVal ->
                Surface(
                    modifier = Modifier.clickable { skip = stepVal },
                    shape = RoundedCornerShape(50),
                    color = if (skip == stepVal) AcademyBlue else MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = "By ${stepVal}s",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (skip == stepVal) Color.White else AcademyBlue,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            numbers.forEach { n ->
                Surface(
                    modifier = Modifier.clickable { onSpeak(n.toString()) },
                    shape = RoundedCornerShape(10.dp),
                    color = SunnyGoldSoft,
                    border = BorderStroke(1.dp, SunnyGold.copy(alpha = 0.6f))
                ) {
                    Text(
                        text = n.toString(),
                        style = MaterialTheme.typography.labelLarge,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun ClockLearner(onSpeak: (String) -> Unit) {
    var hour by remember { mutableIntStateOf(3) }
    var minute by remember { mutableIntStateOf(0) }
    val timeText = "%d:%02d".format(hour, minute)

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Canvas(modifier = Modifier.size(160.dp)) {
            val center = Offset(size.width / 2f, size.height / 2f)
            val radius = size.minDimension / 2f - 8.dp.toPx()
            drawCircle(color = SunnyGoldSoft, radius = radius, center = center)
            drawCircle(
                color = CoralOrange,
                radius = radius,
                center = center,
                style = Stroke(width = 6.dp.toPx())
            )
            // Hour tick marks
            for (i in 0 until 12) {
                val angle = (i * 30 - 90) * PI / 180.0
                val inner = radius - 14.dp.toPx()
                val outer = radius - 5.dp.toPx()
                drawLine(
                    color = Color(0xFF1E293B),
                    start = Offset(
                        center.x + (inner * cos(angle)).toFloat(),
                        center.y + (inner * sin(angle)).toFloat()
                    ),
                    end = Offset(
                        center.x + (outer * cos(angle)).toFloat(),
                        center.y + (outer * sin(angle)).toFloat()
                    ),
                    strokeWidth = if (i % 3 == 0) 4.dp.toPx() else 2.dp.toPx(),
                    cap = StrokeCap.Round
                )
            }
            // Minute hand
            val minAngle = (minute * 6 - 90) * PI / 180.0
            drawLine(
                color = AcademyBlue,
                start = center,
                end = Offset(
                    center.x + (radius * 0.72f * cos(minAngle)).toFloat(),
                    center.y + (radius * 0.72f * sin(minAngle)).toFloat()
                ),
                strokeWidth = 5.dp.toPx(),
                cap = StrokeCap.Round
            )
            // Hour hand
            val hrAngle = ((hour % 12) * 30 + minute * 0.5 - 90) * PI / 180.0
            drawLine(
                color = CoralOrange,
                start = center,
                end = Offset(
                    center.x + (radius * 0.48f * cos(hrAngle)).toFloat(),
                    center.y + (radius * 0.48f * sin(hrAngle)).toFloat()
                ),
                strokeWidth = 7.dp.toPx(),
                cap = StrokeCap.Round
            )
            drawCircle(color = Color(0xFF1E293B), radius = 6.dp.toPx(), center = center)
        }
        Text(
            text = "Time: $timeText",
            style = MaterialTheme.typography.headlineMedium,
            color = CoralOrange
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            FilledTonalButton(onClick = { hour = if (hour == 12) 1 else hour + 1 }) {
                Text("+1 Hour")
            }
            FilledTonalButton(onClick = { minute = (minute + 15) % 60 }) {
                Text("+15 Min")
            }
            SpeakButton(
                onClick = {
                    val phrase = if (minute == 0) "$hour o'clock" else "$hour $minute"
                    onSpeak("The time is $phrase")
                },
                accentColor = CoralOrange
            )
        }
    }
}

@Composable
private fun FractionVisualizer(onSpeak: (String) -> Unit) {
    var parts by remember { mutableIntStateOf(4) }
    var filled by remember { mutableIntStateOf(1) }
    val decimal = filled.toFloat() / parts.toFloat()
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Canvas(modifier = Modifier.size(140.dp)) {
            val sweep = 360f / parts
            for (i in 0 until parts) {
                drawArc(
                    color = if (i < filled) CoralOrange else CoralOrangeSoft,
                    startAngle = -90f + i * sweep,
                    sweepAngle = sweep - 3f,
                    useCenter = true
                )
            }
        }
        Text(
            text = "$filled / $parts  =  ${"%.2f".format(decimal)}  (${(decimal * 100).toInt()}%)",
            style = MaterialTheme.typography.titleLarge,
            color = CoralOrange
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilledTonalButton(onClick = { if (filled > 1) filled-- }) { Text("− Slice") }
            FilledTonalButton(onClick = { if (filled < parts) filled++ }) { Text("+ Slice") }
            FilledTonalButton(onClick = {
                parts = if (parts == 4) 8 else if (parts == 8) 2 else 4
                filled = filled.coerceAtMost(parts)
            }) { Text("Cut: $parts") }
        }
        Button(
            onClick = { onSpeak("$filled out of $parts equals ${(decimal * 100).toInt()} percent") },
            colors = ButtonDefaults.buttonColors(containerColor = CoralOrange)
        ) {
            Text("Read Fraction Aloud")
        }
    }
}

@Composable
fun ComputerTypingLab(
    onSuccess: () -> Unit,
    onSpeak: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val words = listOf("CODE", "BOOK", "MOUSE", "STAR", "HELP", "SAFE")
    var wordIdx by remember { mutableIntStateOf(0) }
    var typed by remember { mutableStateOf("") }
    val target = words[wordIdx]
    val rows = listOf("QWERTYUIOP", "ASDFGHJKL", "ZXCVBNM")

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.5.dp, IndigoNight.copy(alpha = 0.35f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Typing Practice Keyboard",
                style = MaterialTheme.typography.titleLarge,
                color = IndigoNight
            )
            Text(
                text = "Type the word: $target",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Text(
                    text = typed.ifEmpty { "Tap keys below..." },
                    style = MaterialTheme.typography.titleLarge,
                    color = IndigoNight,
                    modifier = Modifier.padding(12.dp)
                )
            }
            if (typed == target) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = MeadowGreen)
                    Text("Great typing!", color = MeadowGreen, style = MaterialTheme.typography.titleMedium)
                }
                Button(onClick = {
                    onSuccess()
                    typed = ""
                    wordIdx = (wordIdx + 1) % words.size
                }) {
                    Text("Next Word (+5 Stars)")
                }
            }
            rows.forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    row.forEach { ch ->
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable {
                                    if (typed.length < target.length + 2) {
                                        typed += ch
                                        onSpeak(ch.toString())
                                    }
                                },
                            color = MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Box(
                                modifier = Modifier.size(width = 30.dp, height = 42.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = ch.toString(),
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick = { if (typed.isNotEmpty()) typed = typed.dropLast(1) }) {
                    Icon(Icons.Filled.Backspace, contentDescription = "Backspace", modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Backspace")
                }
                FilledTonalButton(onClick = { typed = "" }) {
                    Text("Clear")
                }
            }
        }
    }
}

@Composable
fun MoralStoryBookCard(
    onSpeak: (String) -> Unit,
    onStoryComplete: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val stories = CurriculumWorld.moralStories
    var storyIndex by remember { mutableIntStateOf(0) }
    var pageIndex by remember { mutableIntStateOf(0) }
    val story = stories[storyIndex]

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.5.dp, RosePink.copy(alpha = 0.35f))
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            AcademyAsyncImage(
                resId = R.drawable.img_story_forest,
                contentDescription = "Enchanted storybook forest",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(170.dp)
            )
            Column(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(stories.indices.toList()) { i ->
                        Surface(
                            modifier = Modifier.clickable {
                                storyIndex = i
                                pageIndex = 0
                            },
                            shape = RoundedCornerShape(50),
                            color = if (i == storyIndex) RosePink else RosePinkSoft
                        ) {
                            Text(
                                text = stories[i].theme,
                                style = MaterialTheme.typography.labelMedium,
                                color = if (i == storyIndex) Color.White else RosePink,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = story.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                    SpeakButton(
                        onClick = { onSpeak("${story.title}. ${story.pages[pageIndex]}") },
                        accentColor = RosePink
                    )
                }
                Surface(
                    color = SunnyGoldSoft,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "Page ${pageIndex + 1} of ${story.pages.size}",
                            style = MaterialTheme.typography.labelSmall,
                            color = CoralOrange
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = story.pages[pageIndex],
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
                if (pageIndex == story.pages.lastIndex) {
                    Surface(
                        color = MeadowGreenSoft,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "Moral: ${story.moral}",
                                style = MaterialTheme.typography.titleSmall,
                                color = MeadowGreen
                            )
                            Text(
                                text = "Today's Habit: ${story.goodHabitTip}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    FilledTonalButton(
                        onClick = { if (pageIndex > 0) pageIndex-- },
                        enabled = pageIndex > 0
                    ) {
                        Text("Previous")
                    }
                    if (pageIndex < story.pages.lastIndex) {
                        Button(
                            onClick = { pageIndex++ },
                            colors = ButtonDefaults.buttonColors(containerColor = RosePink)
                        ) {
                            Text("Next Page")
                        }
                    } else {
                        Button(
                            onClick = { onStoryComplete(story.id) },
                            colors = ButtonDefaults.buttonColors(containerColor = MeadowGreen)
                        ) {
                            Text("Finish Story (+5 Stars)")
                        }
                    }
                }
            }
        }
    }
}
