package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.expanded.ExpandedCurriculumProvider
import com.example.data.curriculum.expanded.ExpandedQuestion
import com.example.data.curriculum.expanded.QuizMode
import com.example.data.curriculum.expanded.TopicDef
import com.example.ui.components.SpeakButton
import com.example.ui.theme.AcademyBlue
import com.example.ui.theme.AcademyBlueSoft
import com.example.ui.theme.CoralOrange
import com.example.ui.theme.CrimsonError
import com.example.ui.theme.CrimsonSoft
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MeadowGreenSoft
import com.example.ui.theme.SunnyGold
import com.example.ui.theme.SunnyGoldDark
import com.example.ui.theme.SunnyGoldSoft

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpandedQuizScreen(
    title: String,
    topic: TopicDef,
    initialMode: QuizMode,
    initialQuestions: List<ExpandedQuestion>? = null,
    onBack: () -> Unit,
    onSpeak: (String, String) -> Unit,
    onCorrectSound: () -> Unit,
    onWrongSound: () -> Unit,
    onFinish: (score: Int, total: Int, modeLabel: String) -> Unit
) {
    BackHandler(onBack = onBack)

    var mode by remember { mutableStateOf(initialMode) }
    var questionCount by remember { mutableIntStateOf(initialQuestions?.size ?: 10) }
    var seed by remember { mutableIntStateOf(0) }
    var started by remember { mutableStateOf(initialQuestions != null) }

    val questions = remember(topic.id, questionCount, seed, initialQuestions) {
        if (initialQuestions != null && seed == 0) {
            initialQuestions
        } else {
            ExpandedCurriculumProvider.questionsForTopic(topic, count = questionCount, seedOffset = seed * 7)
        }
    }

    var currentIndex by remember(seed, started) { mutableIntStateOf(0) }
    val selectedAnswers = remember(seed, started) { mutableStateMapOf<Int, Int>() }
    var showHint by remember(seed, currentIndex) { mutableStateOf(false) }
    var finished by remember(seed, started) { mutableStateOf(false) }

    val accent = topic.subjectId.accentColor()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(title, style = MaterialTheme.typography.titleMedium, maxLines = 1)
                        Text(
                            "${mode.label} • ${topic.subjectId.shortTitle}",
                            style = MaterialTheme.typography.labelSmall,
                            color = accent
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("quiz_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { pad ->
        if (!started) {
            // Setup screen: pick Practice vs Test Mode & 10 / 15 / 20 Questions
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(pad)
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = topic.subjectId.containerColor())
                ) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(topic.title, style = MaterialTheme.typography.headlineMedium, color = accent)
                        Text(topic.subtitle, style = MaterialTheme.typography.bodyMedium)
                    }
                }
                Text("Choose Mode", style = MaterialTheme.typography.titleLarge)
                QuizMode.entries.forEach { m ->
                    val sel = mode == m
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { mode = m }
                            .testTag("mode_${m.name.lowercase()}"),
                        shape = RoundedCornerShape(20.dp),
                        color = if (sel) AcademyBlueSoft else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(2.dp, if (sel) AcademyBlue else MaterialTheme.colorScheme.outline)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(m.label, style = MaterialTheme.typography.titleMedium, color = if (sel) AcademyBlue else MaterialTheme.colorScheme.onSurface)
                            Text(m.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
                Text("Number of Questions", style = MaterialTheme.typography.titleLarge)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    listOf(10, 15, 20).forEach { c ->
                        FilterChip(
                            selected = questionCount == c,
                            onClick = { questionCount = c },
                            label = { Text("$c Questions") },
                            modifier = Modifier.testTag("count_chip_$c")
                        )
                    }
                }
                Spacer(Modifier.weight(1f))
                Button(
                    onClick = { started = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("start_quiz_confirm_button"),
                    colors = ButtonDefaults.buttonColors(containerColor = accent)
                ) {
                    Icon(Icons.Filled.Quiz, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Start ${mode.label} ($questionCount Qs)")
                }
            }
            return@Scaffold
        }

        if (finished) {
            val score = questions.indices.count { i -> selectedAnswers[i] == questions[i].correctIndex }
            val pct = if (questions.isNotEmpty()) (score * 100) / questions.size else 0
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(pad),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(26.dp),
                        colors = CardDefaults.cardColors(containerColor = SunnyGoldSoft),
                        border = BorderStroke(2.dp, SunnyGold)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(22.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Filled.EmojiEvents, contentDescription = null, tint = SunnyGoldDark, modifier = Modifier.size(54.dp))
                            Text(
                                text = if (pct >= 80) "Outstanding!" else if (pct >= 50) "Great Effort!" else "Keep Practicing!",
                                style = MaterialTheme.typography.headlineMedium,
                                color = SunnyGoldDark
                            )
                            Text(
                                text = "$score / ${questions.size} Correct ($pct%)",
                                style = MaterialTheme.typography.titleLarge
                            )
                            Text(
                                text = "${mode.label} completed • Progress saved offline!",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                FilledTonalButton(onClick = onBack) { Text("Back") }
                                Button(onClick = {
                                    seed++
                                    finished = false
                                    currentIndex = 0
                                    selectedAnswers.clear()
                                }) { Text("New Set") }
                            }
                        }
                    }
                }
                item {
                    Text("Answer Review & Explanations", style = MaterialTheme.typography.titleLarge)
                }
                itemsIndexed(questions) { idx, q ->
                    val picked = selectedAnswers[idx]
                    val right = picked == q.correctIndex
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = if (right) MeadowGreenSoft else CrimsonSoft),
                        border = BorderStroke(1.dp, if (right) MeadowGreen else CrimsonError)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Icon(
                                    imageVector = if (right) Icons.Filled.CheckCircle else Icons.Filled.Error,
                                    contentDescription = null,
                                    tint = if (right) MeadowGreen else CrimsonError,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text("Q${idx + 1}: ${q.prompt}", style = MaterialTheme.typography.titleSmall)
                            }
                            Text(
                                "Correct Answer: ${q.options[q.correctIndex]}",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold,
                                color = MeadowGreen
                            )
                            if (!right && picked != null) {
                                Text("Your answer: ${q.options[picked]}", style = MaterialTheme.typography.bodySmall, color = CrimsonError)
                            }
                            Text("Explanation: ${q.explanation}", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
            return@Scaffold
        }

        val q = questions[currentIndex]
        val picked = selectedAnswers[currentIndex]
        val isPractice = mode == QuizMode.PRACTICE
        val revealAnswer = isPractice && picked != null

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(pad),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "Question ${currentIndex + 1} of ${questions.size} • ${q.ageLevel.label}",
                            style = MaterialTheme.typography.labelLarge,
                            color = accent
                        )
                        SpeakButton(
                            onClick = { onSpeak(q.speakPrompt, q.speakLang) },
                            accentColor = accent
                        )
                    }
                    LinearProgressIndicator(
                        progress = { (currentIndex + 1).toFloat() / questions.size },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(50)),
                        color = accent,
                        strokeCap = StrokeCap.Round
                    )
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        if (q.symbolHint.isNotBlank()) {
                            Text(
                                q.symbolHint,
                                style = MaterialTheme.typography.displayMedium,
                                color = accent,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(q.prompt, style = MaterialTheme.typography.headlineMedium)
                    }
                }
            }

            // Hint button in Practice Mode
            if (isPractice) {
                item {
                    FilledTonalButton(
                        onClick = { showHint = !showHint },
                        modifier = Modifier.testTag("hint_button")
                    ) {
                        Icon(Icons.Filled.Lightbulb, contentDescription = null, tint = CoralOrange, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (showHint) "Hide Hint" else "Show Hint")
                    }
                    AnimatedVisibility(visible = showHint) {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 8.dp),
                            shape = RoundedCornerShape(14.dp),
                            color = SunnyGoldSoft,
                            border = BorderStroke(1.dp, SunnyGold)
                        ) {
                            Text(
                                "Hint: ${q.hint}",
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                }
            }

            // Answer Choices
            itemsIndexed(q.options) { optIdx, text ->
                val isCorrect = optIdx == q.correctIndex
                val isPicked = optIdx == picked
                val bg by animateColorAsState(
                    when {
                        revealAnswer && isCorrect -> MeadowGreenSoft
                        revealAnswer && isPicked && !isCorrect -> CrimsonSoft
                        !isPractice && isPicked -> AcademyBlueSoft
                        else -> MaterialTheme.colorScheme.surface
                    },
                    label = "q_opt_bg"
                )
                val border = when {
                    revealAnswer && isCorrect -> MeadowGreen
                    revealAnswer && isPicked && !isCorrect -> CrimsonError
                    !isPractice && isPicked -> AcademyBlue
                    else -> MaterialTheme.colorScheme.outline
                }
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(enabled = !revealAnswer) {
                            selectedAnswers[currentIndex] = optIdx
                            if (isPractice) {
                                if (isCorrect) onCorrectSound() else onWrongSound()
                            }
                        }
                        .testTag("expanded_quiz_opt_$optIdx"),
                    shape = RoundedCornerShape(18.dp),
                    color = bg,
                    border = BorderStroke(2.dp, border)
                ) {
                    Text(
                        text = text,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            if (revealAnswer) {
                item {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = if (picked == q.correctIndex) MeadowGreenSoft else SunnyGoldSoft,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                if (picked == q.correctIndex) "Awesome! Correct!" else "Good try! Answer: ${q.options[q.correctIndex]}",
                                style = MaterialTheme.typography.titleSmall,
                                color = if (picked == q.correctIndex) MeadowGreen else CoralOrange
                            )
                            Text(q.explanation, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    FilledTonalButton(
                        onClick = { if (currentIndex > 0) currentIndex-- },
                        enabled = currentIndex > 0
                    ) { Text("Previous") }

                    Button(
                        onClick = {
                            if (currentIndex < questions.lastIndex) {
                                currentIndex++
                            } else {
                                val score = questions.indices.count { i -> selectedAnswers[i] == questions[i].correctIndex }
                                finished = true
                                onFinish(score, questions.size, mode.label)
                            }
                        },
                        enabled = picked != null,
                        colors = ButtonDefaults.buttonColors(containerColor = accent)
                    ) {
                        Text(if (currentIndex < questions.lastIndex) "Next Question" else "Finish & See Score")
                    }
                }
            }
            item { Spacer(Modifier.height(16.dp)) }
        }
    }
}
