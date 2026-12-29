package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.WorkspacePremium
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.curriculum.expanded.ExpandedCurriculumProvider
import com.example.data.curriculum.expanded.ExpandedLesson
import com.example.data.curriculum.expanded.QuizMode
import com.example.data.curriculum.expanded.TopicDef
import com.example.data.model.AgeLevel
import com.example.data.model.SubjectId
import com.example.ui.AcademyUiState
import com.example.ui.components.SpeakButton
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MeadowGreenSoft
import com.example.ui.theme.SunnyGold
import com.example.ui.theme.SunnyGoldDark
import com.example.ui.theme.SunnyGoldSoft

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectDetailScreen(
    subjectId: SubjectId,
    state: AcademyUiState,
    onBack: () -> Unit,
    onSpeak: (String, String) -> Unit,
    onCompleteLesson: (String, SubjectId) -> Unit,
    onCorrectSound: () -> Unit,
    onWrongSound: () -> Unit,
    onRecordQuizScore: (SubjectId, String, Int, Int) -> Unit,
    onStartMatching: (SubjectId) -> Unit,
    onOpenDrawingStudio: () -> Unit,
    onOpenRewards: () -> Unit
) {
    val allTopics = remember(subjectId) { ExpandedCurriculumProvider.topicsFor(subjectId) }
    var activeTopic by remember(subjectId) { mutableStateOf<TopicDef?>(null) }
    var activeLesson by remember(subjectId) { mutableStateOf<ExpandedLesson?>(null) }
    var quizState by remember(subjectId) { mutableStateOf<Triple<TopicDef, QuizMode, List<com.example.data.curriculum.expanded.ExpandedQuestion>?>?>(null) }

    var levelFilter by remember(subjectId) { mutableStateOf<AgeLevel?>(null) }
    var searchQuery by remember(subjectId) { mutableStateOf("") }

    val accent = subjectId.accentColor()
    val container = subjectId.containerColor()

    // Dedicated Quiz / Practice Runner
    if (quizState != null) {
        val (qTopic, qMode, prebuilt) = quizState!!
        ExpandedQuizScreen(
            title = if (prebuilt != null) "Lesson Practice (10 Qs)" else qTopic.title,
            topic = qTopic,
            initialMode = qMode,
            initialQuestions = prebuilt,
            onBack = { quizState = null },
            onSpeak = onSpeak,
            onCorrectSound = onCorrectSound,
            onWrongSound = onWrongSound,
            onFinish = { score, total, modeLabel ->
                onRecordQuizScore(subjectId, "${qTopic.title} ($modeLabel)", score, total)
            }
        )
        return
    }

    // Dedicated Multi-Example Lesson Reader
    if (activeLesson != null && activeTopic != null) {
        BackHandler { activeLesson = null }
        val lesson = activeLesson!!
        val topic = activeTopic!!
        val isDone = lesson.id in state.completedLessonIds
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Lesson ${lesson.lessonNumber} • ${topic.title}", style = MaterialTheme.typography.titleMedium, maxLines = 1) },
                    navigationIcon = {
                        IconButton(onClick = { activeLesson = null }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back to Topic")
                        }
                    },
                    actions = {
                        SpeakButton(onClick = { onSpeak(lesson.speakText, lesson.speakLang) }, accentColor = accent)
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
                )
            },
            containerColor = MaterialTheme.colorScheme.background
        ) { pad ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(pad),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = container)
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(lesson.symbol, style = MaterialTheme.typography.displayLarge.copy(fontSize = if (lesson.symbol.length > 6) 24.sp else 40.sp), color = accent, fontWeight = FontWeight.Bold)
                            Text(lesson.title, style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onSurface)
                            Surface(color = SunnyGoldSoft, shape = RoundedCornerShape(50)) {
                                Text(lesson.ageLevel.label, style = MaterialTheme.typography.labelSmall, color = SunnyGoldDark, modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp))
                            }
                        }
                    }
                }
                item {
                    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("Key Concept", style = MaterialTheme.typography.titleLarge, color = accent)
                            Text(lesson.keyConcept, style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                }
                item {
                    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("Worked Examples", style = MaterialTheme.typography.titleLarge, color = accent)
                            lesson.examples.forEachIndexed { idx, ex ->
                                Surface(color = container.copy(alpha = 0.55f), shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                                    Text("${idx + 1}. $ex", style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(12.dp))
                                }
                            }
                        }
                    }
                }
                item {
                    Surface(color = SunnyGoldSoft, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth(), border = BorderStroke(1.dp, SunnyGold)) {
                        Row(modifier = Modifier.padding(14.dp), horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Lightbulb, contentDescription = null, tint = SunnyGoldDark)
                            Text("Activity Tip: ${lesson.activityTip}", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
                item {
                    Button(
                        onClick = {
                            val tenQs = ExpandedCurriculumProvider.practiceQuestionsForLesson(lesson, count = 10)
                            quizState = Triple(topic, QuizMode.PRACTICE, tenQs)
                        },
                        modifier = Modifier.fillMaxWidth().height(52.dp).testTag("lesson_practice_10_button"),
                        colors = ButtonDefaults.buttonColors(containerColor = accent)
                    ) {
                        Icon(Icons.Filled.PlayArrow, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text("Practice 10 Questions for This Lesson")
                    }
                }
                item {
                    if (isDone) {
                        Surface(color = MeadowGreenSoft, shape = RoundedCornerShape(50), modifier = Modifier.fillMaxWidth()) {
                            Row(modifier = Modifier.padding(14.dp), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = MeadowGreen)
                                Spacer(Modifier.width(8.dp))
                                Text("Lesson Completed (+5 Stars)", color = MeadowGreen, style = MaterialTheme.typography.titleMedium)
                            }
                        }
                    } else {
                        FilledTonalButton(
                            onClick = { onCompleteLesson(lesson.id, subjectId) },
                            modifier = Modifier.fillMaxWidth().height(50.dp)
                        ) {
                            Text("Mark Lesson Complete (+5 Stars)")
                        }
                    }
                }
                item { Spacer(Modifier.height(16.dp)) }
            }
        }
        return
    }

    // Topic View: Shows all 10–12 Lessons inside a chosen Chapter
    if (activeTopic != null) {
        BackHandler { activeTopic = null }
        val topic = activeTopic!!
        val lessons = remember(topic) { ExpandedCurriculumProvider.lessonsFor(topic) }
        val doneCount = lessons.count { it.id in state.completedLessonIds }
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text(topic.title, style = MaterialTheme.typography.titleLarge, maxLines = 1)
                            Text("$doneCount / ${lessons.size} lessons done", style = MaterialTheme.typography.labelSmall, color = accent)
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = { activeTopic = null }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back to Chapters")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
                )
            },
            containerColor = MaterialTheme.colorScheme.background
        ) { pad ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(pad),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Card(shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = container), modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text(topic.subtitle, style = MaterialTheme.typography.bodyLarge, color = accent)
                            LinearProgressIndicator(
                                progress = { doneCount.toFloat() / lessons.size.coerceAtLeast(1) },
                                modifier = Modifier.fillMaxWidth().height(9.dp).clip(RoundedCornerShape(50)),
                                color = accent, trackColor = Color.White.copy(alpha = 0.7f), strokeCap = StrokeCap.Round
                            )
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(
                                    onClick = { quizState = Triple(topic, QuizMode.PRACTICE, null) },
                                    modifier = Modifier.weight(1f).testTag("topic_practice_button"),
                                    colors = ButtonDefaults.buttonColors(containerColor = accent)
                                ) {
                                    Icon(Icons.Filled.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("Practice")
                                }
                                FilledTonalButton(
                                    onClick = { quizState = Triple(topic, QuizMode.TEST, null) },
                                    modifier = Modifier.weight(1f).testTag("topic_test_button")
                                ) {
                                    Icon(Icons.Filled.Assignment, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("Test Mode")
                                }
                            }
                        }
                    }
                }
                items(lessons, key = { it.id }) { lesson ->
                    val isDone = lesson.id in state.completedLessonIds
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { activeLesson = lesson }
                            .testTag("open_lesson_${lesson.id}"),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.5.dp, if (isDone) MeadowGreen.copy(alpha = 0.55f) else accent.copy(alpha = 0.2f))
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(if (isDone) MeadowGreenSoft else container),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(lesson.symbol, style = MaterialTheme.typography.titleSmall, color = if (isDone) MeadowGreen else accent, fontWeight = FontWeight.Bold)
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Lesson ${lesson.lessonNumber} • ${lesson.ageLevel.label}", style = MaterialTheme.typography.labelSmall, color = accent)
                                Text(lesson.title, style = MaterialTheme.typography.titleMedium)
                                Text(lesson.summary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
                            }
                            if (isDone) {
                                Icon(Icons.Filled.CheckCircle, contentDescription = "Done", tint = MeadowGreen)
                            } else {
                                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Open lesson", tint = accent)
                            }
                        }
                    }
                }
                item { Spacer(Modifier.height(16.dp)) }
            }
        }
        return
    }

    // Subject Overview: Displays all 20 Chapters + Interactive Subject Labs
    BackHandler(onBack = onBack)
    val filteredTopics = remember(allTopics, levelFilter, searchQuery) {
        allTopics.filter { t ->
            (levelFilter == null || t.ageLevel == levelFilter) &&
                (searchQuery.isBlank() || t.title.contains(searchQuery, ignoreCase = true) || t.subtitle.contains(searchQuery, ignoreCase = true))
        }
    }
    val certEarned = state.isCertificateEarned(subjectId)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(subjectId.title, style = MaterialTheme.typography.titleLarge)
                        Text("${allTopics.size} Chapters • ${state.subjectTotalCount(subjectId)} Lessons", style = MaterialTheme.typography.labelSmall, color = accent)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Card(shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = container), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text("${state.subjectDoneCount(subjectId)} / ${state.subjectTotalCount(subjectId)} Lessons Completed", style = MaterialTheme.typography.titleMedium, color = accent)
                            if (certEarned) {
                                Surface(modifier = Modifier.clickable { onOpenRewards() }, shape = RoundedCornerShape(50), color = SunnyGold) {
                                    Row(modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Icon(Icons.Filled.WorkspacePremium, contentDescription = null, tint = SunnyGoldDark, modifier = Modifier.size(16.dp))
                                        Text("Certificate!", style = MaterialTheme.typography.labelSmall, color = SunnyGoldDark)
                                    }
                                }
                            }
                        }
                        LinearProgressIndicator(
                            progress = { state.subjectCompletionFraction(subjectId) },
                            modifier = Modifier.fillMaxWidth().height(9.dp).clip(RoundedCornerShape(50)),
                            color = accent, trackColor = Color.White.copy(alpha = 0.7f), strokeCap = StrokeCap.Round
                        )
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = { quizState = Triple(allTopics.first(), QuizMode.PRACTICE, null) },
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = accent)
                            ) {
                                Icon(Icons.Filled.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Quick Quiz")
                            }
                            if (subjectId == SubjectId.ART) {
                                FilledTonalButton(onClick = onOpenDrawingStudio, modifier = Modifier.weight(1f)) {
                                    Icon(Icons.Filled.Brush, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("Draw Studio")
                                }
                            } else {
                                FilledTonalButton(onClick = { onStartMatching(subjectId) }, modifier = Modifier.weight(1f)) {
                                    Icon(Icons.Filled.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("Match Game")
                                }
                            }
                        }
                    }
                }
            }

            // Preserve beloved interactive Labs!
            if (subjectId == SubjectId.MATHS) {
                item { MathsInteractiveLab(onSpeak = { onSpeak(it, "en-US") }) }
            }
            if (subjectId == SubjectId.COMPUTER) {
                item { ComputerTypingLab(onSuccess = { onCompleteLesson("cmp_t_11_l_1", SubjectId.COMPUTER) }, onSpeak = { onSpeak(it, "en-US") }) }
            }
            if (subjectId == SubjectId.MORAL) {
                item { MoralStoryBookCard(onSpeak = { onSpeak(it, "en-US") }, onStoryComplete = { id -> onCompleteLesson(id, SubjectId.MORAL) }) }
            }

            // Search & Age Level filter
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("Search ${allTopics.size} chapters...") },
                        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp)
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(selected = levelFilter == null, onClick = { levelFilter = null }, label = { Text("All Levels") })
                        }
                        items(AgeLevel.entries) { lvl ->
                            FilterChip(selected = levelFilter == lvl, onClick = { levelFilter = lvl }, label = { Text("${lvl.label} (${lvl.ageRange})") })
                        }
                    }
                }
            }

            // Chapter Cards (20+ chapters per subject!)
            items(filteredTopics, key = { it.id }) { topic ->
                val topicLessons = remember(topic) { ExpandedCurriculumProvider.lessonsFor(topic) }
                val doneInTopic = topicLessons.count { it.id in state.completedLessonIds }
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { activeTopic = topic }
                        .testTag("topic_card_${topic.id}"),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.5.dp, accent.copy(alpha = 0.22f)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Box(
                                modifier = Modifier.size(54.dp).clip(RoundedCornerShape(16.dp)).background(container),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(topic.badgeSymbol, style = MaterialTheme.typography.titleMedium, color = accent, fontWeight = FontWeight.Bold)
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Chapter ${topic.order} • ${topic.ageLevel.label}", style = MaterialTheme.typography.labelSmall, color = accent)
                                Text(topic.title, style = MaterialTheme.typography.titleMedium)
                                Text(topic.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
                            }
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Open chapter", tint = accent)
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text("$doneInTopic/${topic.lessonCount} Lessons • ${topic.quizCount}+ Quiz Qs", style = MaterialTheme.typography.labelSmall, color = MeadowGreen)
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Surface(
                                    modifier = Modifier.clickable { quizState = Triple(topic, QuizMode.PRACTICE, null) },
                                    shape = RoundedCornerShape(50),
                                    color = container
                                ) {
                                    Text("Practice", style = MaterialTheme.typography.labelSmall, color = accent, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp))
                                }
                                Surface(
                                    modifier = Modifier.clickable { quizState = Triple(topic, QuizMode.TEST, null) },
                                    shape = RoundedCornerShape(50),
                                    color = SunnyGoldSoft
                                ) {
                                    Text("Test", style = MaterialTheme.typography.labelSmall, color = SunnyGoldDark, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp))
                                }
                            }
                        }
                    }
                }
            }
            item { Spacer(Modifier.height(20.dp)) }
        }
    }
}

