package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Abc
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.SortByAlpha
import androidx.compose.material.icons.filled.Star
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.CurriculumQuizzes
import com.example.data.model.AgeLevel
import com.example.data.model.GameType
import com.example.data.model.SubjectId
import com.example.ui.AcademyUiState
import com.example.ui.components.SectionHeader
import com.example.ui.components.SpeakButton
import com.example.ui.theme.AcademyBlue
import com.example.ui.theme.AcademyBlueSoft
import com.example.ui.theme.BerryPurple
import com.example.ui.theme.BerryPurpleSoft
import com.example.ui.theme.CoralOrange
import com.example.ui.theme.CoralOrangeSoft
import com.example.ui.theme.CrimsonError
import com.example.ui.theme.CrimsonSoft
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MeadowGreenSoft
import com.example.ui.theme.RosePink
import com.example.ui.theme.RosePinkSoft
import com.example.ui.theme.SkyTeal
import com.example.ui.theme.SkyTealSoft
import com.example.ui.theme.SunnyGold
import com.example.ui.theme.SunnyGoldDark
import com.example.ui.theme.SunnyGoldSoft
import kotlinx.coroutines.delay
import kotlin.random.Random

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GamesHubScreen(
    state: AcademyUiState,
    initialGame: GameType? = null,
    initialSubject: SubjectId? = null,
    onConsumeInitialLaunch: () -> Unit,
    onSpeak: (String, String) -> Unit,
    onCorrectSound: () -> Unit,
    onWrongSound: () -> Unit,
    onGameFinished: (SubjectId, String, Int, Int, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var activeGame by remember { mutableStateOf<GameType?>(initialGame) }
    var activeSubject by remember { mutableStateOf<SubjectId?>(initialSubject) }

    LaunchedEffect(initialGame, initialSubject) {
        if (initialGame != null) {
            activeGame = initialGame
            activeSubject = initialSubject
            onConsumeInitialLaunch()
        }
    }

    if (activeGame != null) {
        BackHandler { activeGame = null }
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(activeGame!!.title, style = MaterialTheme.typography.titleLarge) },
                    navigationIcon = {
                        IconButton(onClick = { activeGame = null }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back to Games")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
                )
            },
            containerColor = MaterialTheme.colorScheme.background
        ) { pad ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(pad)
                    .padding(16.dp)
            ) {
                when (activeGame!!) {
                    GameType.QUIZ -> QuizGameView(
                        subjectId = activeSubject,
                        ageLevel = state.profile.ageLevel,
                        isDaily = false,
                        onSpeak = onSpeak,
                        onCorrect = onCorrectSound,
                        onWrong = onWrongSound,
                        onFinish = { s, t ->
                            onGameFinished(activeSubject ?: SubjectId.GK, "Quiz", s, t, false)
                        },
                        onExit = { activeGame = null }
                    )
                    GameType.DAILY_CHALLENGE -> QuizGameView(
                        subjectId = null,
                        ageLevel = state.profile.ageLevel,
                        isDaily = true,
                        onSpeak = onSpeak,
                        onCorrect = onCorrectSound,
                        onWrong = onWrongSound,
                        onFinish = { s, t ->
                            onGameFinished(SubjectId.GK, "Daily Challenge", s, t, true)
                        },
                        onExit = { activeGame = null }
                    )
                    GameType.MATCHING -> MatchingGameView(
                        subjectId = activeSubject,
                        onCorrect = onCorrectSound,
                        onWrong = onWrongSound,
                        onFinish = { s, t ->
                            onGameFinished(activeSubject ?: SubjectId.ENGLISH, "Matching Game", s, t, false)
                        },
                        onExit = { activeGame = null }
                    )
                    GameType.MEMORY -> MemoryFlipGameView(
                        onCorrect = onCorrectSound,
                        onFinish = { s, t ->
                            onGameFinished(SubjectId.GK, "Memory Flip", s, t, false)
                        },
                        onExit = { activeGame = null }
                    )
                    GameType.SPELLING -> SpellingGameView(
                        ageLevel = state.profile.ageLevel,
                        onSpeak = onSpeak,
                        onCorrect = onCorrectSound,
                        onWrong = onWrongSound,
                        onFinish = { s, t ->
                            onGameFinished(SubjectId.ENGLISH, "Spelling Bee", s, t, false)
                        },
                        onExit = { activeGame = null }
                    )
                    GameType.MATH_PUZZLE -> MathPuzzleGameView(
                        ageLevel = state.profile.ageLevel,
                        onCorrect = onCorrectSound,
                        onWrong = onWrongSound,
                        onFinish = { s, t ->
                            onGameFinished(SubjectId.MATHS, "Maths Puzzle", s, t, false)
                        },
                        onExit = { activeGame = null }
                    )
                    GameType.WORD_BUILDER -> SentenceBuilderGameView(
                        onSpeak = onSpeak,
                        onCorrect = onCorrectSound,
                        onWrong = onWrongSound,
                        onFinish = { s, t ->
                            onGameFinished(SubjectId.ENGLISH, "Sentence Builder", s, t, false)
                        },
                        onExit = { activeGame = null }
                    )
                    GameType.COLOR_FINDER -> ColorShapeGameView(
                        onSpeak = onSpeak,
                        onCorrect = onCorrectSound,
                        onWrong = onWrongSound,
                        onFinish = { s, t ->
                            onGameFinished(SubjectId.ART, "Color & Shape Pop", s, t, false)
                        },
                        onExit = { activeGame = null }
                    )
                }
            }
        }
        return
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
                title = "Fun Game Arcade",
                subtitle = "Play interactive games & win stars across every subject!"
            )
        }
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = activeSubject == null,
                        onClick = { activeSubject = null },
                        label = { Text("All Subjects") }
                    )
                }
                items(SubjectId.entries) { subj ->
                    FilterChip(
                        selected = activeSubject == subj,
                        onClick = { activeSubject = subj },
                        label = { Text(subj.shortTitle) }
                    )
                }
            }
        }
        items(GameType.entries) { game ->
            val (accent, container, icon) = when (game) {
                GameType.QUIZ -> Triple(AcademyBlue, AcademyBlueSoft, Icons.Filled.Quiz)
                GameType.MATCHING -> Triple(SkyTeal, SkyTealSoft, Icons.Filled.Extension)
                GameType.MEMORY -> Triple(BerryPurple, BerryPurpleSoft, Icons.Filled.GridView)
                GameType.SPELLING -> Triple(CoralOrange, CoralOrangeSoft, Icons.Filled.Abc)
                GameType.MATH_PUZZLE -> Triple(MeadowGreen, MeadowGreenSoft, Icons.Filled.Calculate)
                GameType.WORD_BUILDER -> Triple(RosePink, RosePinkSoft, Icons.Filled.SortByAlpha)
                GameType.COLOR_FINDER -> Triple(BerryPurple, RosePinkSoft, Icons.Filled.Palette)
                GameType.DAILY_CHALLENGE -> Triple(SunnyGoldDark, SunnyGoldSoft, Icons.Filled.EmojiEvents)
            }
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { activeGame = game }
                    .testTag("game_card_${game.name.lowercase()}"),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.5.dp, accent.copy(alpha = 0.25f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(container),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(icon, contentDescription = game.title, tint = accent, modifier = Modifier.size(28.dp))
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(game.title, style = MaterialTheme.typography.titleMedium)
                        Text(
                            game.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Surface(color = container, shape = RoundedCornerShape(50)) {
                        Text(
                            text = game.badge,
                            style = MaterialTheme.typography.labelSmall,
                            color = accent,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }
        item { Spacer(Modifier.height(16.dp)) }
    }
}

@Composable
private fun GameResultCard(
    score: Int,
    total: Int,
    title: String,
    onPlayAgain: () -> Unit,
    onExit: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = SunnyGoldSoft),
        border = BorderStroke(2.dp, SunnyGold)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                Icons.Filled.EmojiEvents,
                contentDescription = "Trophy",
                tint = SunnyGoldDark,
                modifier = Modifier.size(56.dp)
            )
            Text(title, style = MaterialTheme.typography.headlineMedium, color = SunnyGoldDark)
            Text(
                text = "You scored $score out of $total!",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                FilledTonalButton(onClick = onExit) { Text("Done") }
                Button(onClick = onPlayAgain) { Text("Play Again") }
            }
        }
    }
}

@Composable
private fun QuizGameView(
    subjectId: SubjectId?,
    ageLevel: AgeLevel,
    isDaily: Boolean,
    onSpeak: (String, String) -> Unit,
    onCorrect: () -> Unit,
    onWrong: () -> Unit,
    onFinish: (Int, Int) -> Unit,
    onExit: () -> Unit
) {
    var seed by remember { mutableIntStateOf(0) }
    val questions = remember(subjectId, ageLevel, isDaily, seed) {
        val topics = if (subjectId != null) {
            com.example.data.curriculum.expanded.ExpandedCurriculumProvider.topicsFor(subjectId)
        } else {
            SubjectId.entries.flatMap { com.example.data.curriculum.expanded.ExpandedCurriculumProvider.topicsFor(it) }
        }
        val pool = topics.shuffled(Random(System.currentTimeMillis() + seed)).take(5).flatMap { topic ->
            com.example.data.curriculum.expanded.ExpandedCurriculumProvider.questionsForTopic(topic, count = 10, seedOffset = seed * 3)
        }
        pool.distinctBy { it.prompt }.shuffled(Random(System.currentTimeMillis() + seed + 1)).take(10)
    }
    var index by remember(seed) { mutableIntStateOf(0) }
    var score by remember(seed) { mutableIntStateOf(0) }
    var picked by remember(seed, index) { mutableStateOf<Int?>(null) }
    var finished by remember(seed) { mutableStateOf(false) }

    if (finished) {
        GameResultCard(
            score = score,
            total = questions.size,
            title = if (isDaily) "Daily Challenge Complete!" else "Quiz Champion!",
            onPlayAgain = { seed++ },
            onExit = onExit
        )
        return
    }

    val q = questions[index]
    Column(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxSize()) {
        LinearProgressIndicator(
            progress = { (index + 1).toFloat() / questions.size },
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(RoundedCornerShape(50)),
            strokeCap = StrokeCap.Round
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Question ${index + 1}/${questions.size} • ${q.subjectId.shortTitle}",
                style = MaterialTheme.typography.labelLarge,
                color = q.subjectId.accentColor()
            )
            SpeakButton(
                onClick = { onSpeak(q.speakPrompt, q.speakLang) },
                accentColor = q.subjectId.accentColor()
            )
        }
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                if (q.symbolHint.isNotBlank()) {
                    Text(q.symbolHint, style = MaterialTheme.typography.displayMedium, color = q.subjectId.accentColor())
                }
                Text(q.prompt, style = MaterialTheme.typography.headlineMedium)
                Text("Hint: ${q.hint}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        q.options.forEachIndexed { optIdx, text ->
            val isCorrect = optIdx == q.correctIndex
            val bg by animateColorAsState(
                when {
                    picked == null -> MaterialTheme.colorScheme.surface
                    optIdx == picked && isCorrect -> MeadowGreenSoft
                    optIdx == picked && !isCorrect -> CrimsonSoft
                    isCorrect -> MeadowGreenSoft
                    else -> MaterialTheme.colorScheme.surface
                },
                label = "opt_bg"
            )
            val border = when {
                picked == null -> MaterialTheme.colorScheme.outline
                isCorrect -> MeadowGreen
                optIdx == picked -> CrimsonError
                else -> MaterialTheme.colorScheme.outline
            }
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(enabled = picked == null) {
                        picked = optIdx
                        if (isCorrect) {
                            score++
                            onCorrect()
                        } else {
                            onWrong()
                        }
                    }
                    .testTag("quiz_option_$optIdx"),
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
        if (picked != null) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = if (picked == q.correctIndex) MeadowGreenSoft else SunnyGoldSoft,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = q.explanation,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(12.dp)
                )
            }
            Button(
                onClick = {
                    if (index < questions.lastIndex) {
                        index++
                    } else {
                        finished = true
                        onFinish(score, questions.size)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (index < questions.lastIndex) "Next Question" else "See My Stars!")
            }
        }
    }
}

@Composable
private fun MatchingGameView(
    subjectId: SubjectId?,
    onCorrect: () -> Unit,
    onWrong: () -> Unit,
    onFinish: (Int, Int) -> Unit,
    onExit: () -> Unit
) {
    var seed by remember { mutableIntStateOf(0) }
    val pairs = remember(subjectId, seed) {
        val base = if (subjectId != null) {
            CurriculumQuizzes.matchingPairs.filter { it.subjectId == subjectId }
                .ifEmpty { CurriculumQuizzes.matchingPairs }
        } else {
            CurriculumQuizzes.matchingPairs
        }
        base.shuffled(Random(System.currentTimeMillis() + seed)).take(4)
    }
    val rightItems = remember(pairs) { pairs.map { it.id to it.right }.shuffled() }
    var selectedLeft by remember(seed) { mutableStateOf<String?>(null) }
    val matched = remember(seed) { mutableStateListOf<String>() }

    if (matched.size == pairs.size && pairs.isNotEmpty()) {
        GameResultCard(
            score = pairs.size,
            total = pairs.size,
            title = "All Pairs Matched!",
            onPlayAgain = { seed++ },
            onExit = onExit
        )
        return
    }

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("Tap one card on the left, then its match on the right!", style = MaterialTheme.typography.titleMedium)
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                pairs.forEach { p ->
                    val isDone = p.id in matched
                    val isSel = selectedLeft == p.id
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(64.dp)
                            .clickable(enabled = !isDone) { selectedLeft = p.id },
                        shape = RoundedCornerShape(16.dp),
                        color = when {
                            isDone -> MeadowGreenSoft
                            isSel -> AcademyBlueSoft
                            else -> MaterialTheme.colorScheme.surface
                        },
                        border = BorderStroke(2.dp, if (isDone) MeadowGreen else if (isSel) AcademyBlue else MaterialTheme.colorScheme.outline)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(p.left, style = MaterialTheme.typography.titleLarge)
                        }
                    }
                }
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                rightItems.forEach { (id, label) ->
                    val isDone = id in matched
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(64.dp)
                            .clickable(enabled = !isDone && selectedLeft != null) {
                                if (selectedLeft == id) {
                                    matched.add(id)
                                    onCorrect()
                                    selectedLeft = null
                                    if (matched.size == pairs.size) {
                                        onFinish(pairs.size, pairs.size)
                                    }
                                } else {
                                    onWrong()
                                    selectedLeft = null
                                }
                            },
                        shape = RoundedCornerShape(16.dp),
                        color = if (isDone) MeadowGreenSoft else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(2.dp, if (isDone) MeadowGreen else MaterialTheme.colorScheme.outline)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(label, style = MaterialTheme.typography.titleMedium)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MemoryFlipGameView(
    onCorrect: () -> Unit,
    onFinish: (Int, Int) -> Unit,
    onExit: () -> Unit
) {
    var seed by remember { mutableIntStateOf(0) }
    val deck = remember(seed) {
        val chosen = CurriculumQuizzes.memorySymbols.take(6)
        (chosen + chosen).shuffled(Random(System.currentTimeMillis() + seed))
    }
    val flipped = remember(seed) { mutableStateListOf<Int>() }
    val matched = remember(seed) { mutableStateListOf<Int>() }
    var moves by remember(seed) { mutableIntStateOf(0) }

    LaunchedEffect(flipped.size) {
        if (flipped.size == 2) {
            moves++
            val a = flipped[0]
            val b = flipped[1]
            if (deck[a] == deck[b]) {
                matched.add(a)
                matched.add(b)
                onCorrect()
                flipped.clear()
                if (matched.size == deck.size) {
                    onFinish(6, 6)
                }
            } else {
                delay(650L)
                flipped.clear()
            }
        }
    }

    if (matched.size == deck.size && deck.isNotEmpty()) {
        GameResultCard(
            score = 6,
            total = 6,
            title = "Super Memory ($moves moves)!",
            onPlayAgain = { seed++ },
            onExit = onExit
        )
        return
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Find all 6 matching pairs! Moves: $moves", style = MaterialTheme.typography.titleMedium)
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(deck.indices.toList()) { i ->
                val revealed = i in flipped || i in matched
                Surface(
                    modifier = Modifier
                        .aspectRatio(1f)
                        .clickable(enabled = !revealed && flipped.size < 2) { flipped.add(i) },
                    shape = RoundedCornerShape(18.dp),
                    color = when {
                        i in matched -> MeadowGreenSoft
                        revealed -> SunnyGoldSoft
                        else -> AcademyBlue
                    },
                    border = BorderStroke(2.dp, if (i in matched) MeadowGreen else SunnyGold)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        if (revealed) {
                            Text(deck[i], style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        } else {
                            Icon(Icons.Filled.Star, contentDescription = "Hidden card", tint = Color.White, modifier = Modifier.size(30.dp))
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SpellingGameView(
    ageLevel: AgeLevel,
    onSpeak: (String, String) -> Unit,
    onCorrect: () -> Unit,
    onWrong: () -> Unit,
    onFinish: (Int, Int) -> Unit,
    onExit: () -> Unit
) {
    var seed by remember { mutableIntStateOf(0) }
    val words = remember(ageLevel, seed) {
        CurriculumQuizzes.spellingWords.filter { it.ageLevel.rank <= ageLevel.rank }
            .ifEmpty { CurriculumQuizzes.spellingWords }
            .shuffled(Random(System.currentTimeMillis() + seed)).take(4)
    }
    var idx by remember(seed) { mutableIntStateOf(0) }
    var score by remember(seed) { mutableIntStateOf(0) }
    var done by remember(seed) { mutableStateOf(false) }

    if (done) {
        GameResultCard(score, words.size, "Spelling Star!", { seed++ }, onExit)
        return
    }

    val current = words[idx]
    val tiles = remember(current) { current.word.toList().mapIndexed { i, c -> i to c }.shuffled() }
    val usedIndices = remember(current) { mutableStateListOf<Int>() }
    val built = usedIndices.map { id -> tiles.first { it.first == id }.second }.joinToString("")

    Column(verticalArrangement = Arrangement.spacedBy(14.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Word ${idx + 1}/${words.size} • ${current.category}", style = MaterialTheme.typography.labelLarge)
            SpeakButton(onClick = { onSpeak(current.word, "en-US") })
        }
        Card(shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()) {
            Text(
                "Clue: ${current.clue}",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(18.dp),
                textAlign = TextAlign.Center
            )
        }
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = SunnyGoldSoft,
            border = BorderStroke(2.dp, SunnyGold),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = built.ifEmpty { "_ ".repeat(current.word.length) },
                style = MaterialTheme.typography.displayMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(16.dp),
                color = CoralOrange
            )
        }
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            tiles.forEach { (tileId, ch) ->
                val used = tileId in usedIndices
                Surface(
                    modifier = Modifier
                        .size(54.dp)
                        .clickable(enabled = !used) { usedIndices.add(tileId) },
                    shape = RoundedCornerShape(14.dp),
                    color = if (used) MaterialTheme.colorScheme.surfaceVariant else AcademyBlue
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(ch.toString(), style = MaterialTheme.typography.headlineMedium, color = if (used) Color.Gray else Color.White)
                    }
                }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            FilledTonalButton(onClick = { usedIndices.clear() }) { Text("Clear") }
            Button(
                onClick = {
                    if (built == current.word) {
                        score++
                        onCorrect()
                        onSpeak("Awesome! ${current.word}", "en-US")
                    } else {
                        onWrong()
                    }
                    if (idx < words.lastIndex) idx++ else {
                        done = true
                        onFinish(score, words.size)
                    }
                },
                enabled = built.length == current.word.length
            ) {
                Text("Check Word")
            }
        }
    }
}

@Composable
private fun MathPuzzleGameView(
    ageLevel: AgeLevel,
    onCorrect: () -> Unit,
    onWrong: () -> Unit,
    onFinish: (Int, Int) -> Unit,
    onExit: () -> Unit
) {
    var seed by remember { mutableIntStateOf(0) }
    val puzzles = remember(ageLevel, seed) {
        val rng = Random(System.currentTimeMillis() + seed)
        List(5) {
            val a = rng.nextInt(2, if (ageLevel == AgeLevel.BEGINNER) 10 else if (ageLevel == AgeLevel.INTERMEDIATE) 14 else 25)
            val b = rng.nextInt(2, if (ageLevel == AgeLevel.BEGINNER) 8 else 12)
            when (ageLevel) {
                AgeLevel.BEGINNER -> Triple("$a + $b = ?", a + b, listOf(a + b, a + b + 1, (a + b - 1).coerceAtLeast(1), a + b + 2).shuffled(rng))
                AgeLevel.INTERMEDIATE -> Triple("$a × $b = ?", a * b, listOf(a * b, a * b + a, (a * b - b).coerceAtLeast(2), a * b + 2).distinct().let { list -> if (list.size == 4) list else listOf(a * b, a * b + 1, a * b + 3, a * b + 5) }.shuffled(rng))
                AgeLevel.ADVANCED -> Triple("? + $b = ${a + b}", a, listOf(a, a + 2, (a - 1).coerceAtLeast(1), a + 4).shuffled(rng))
            }
        }
    }
    var idx by remember(seed) { mutableIntStateOf(0) }
    var score by remember(seed) { mutableIntStateOf(0) }
    var done by remember(seed) { mutableStateOf(false) }

    if (done) {
        GameResultCard(score, puzzles.size, "Maths Wizard!", { seed++ }, onExit)
        return
    }
    val (question, answer, options) = puzzles[idx]
    Column(verticalArrangement = Arrangement.spacedBy(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Puzzle ${idx + 1}/${puzzles.size}", style = MaterialTheme.typography.labelLarge, color = MeadowGreen)
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MeadowGreenSoft)
        ) {
            Text(
                question,
                style = MaterialTheme.typography.displayLarge,
                color = MeadowGreen,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(28.dp)
            )
        }
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(options) { opt ->
                Button(
                    onClick = {
                        if (opt == answer) {
                            score++
                            onCorrect()
                        } else {
                            onWrong()
                        }
                        if (idx < puzzles.lastIndex) idx++ else {
                            done = true
                            onFinish(score, puzzles.size)
                        }
                    },
                    modifier = Modifier.height(68.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CoralOrange),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Text(opt.toString(), style = MaterialTheme.typography.headlineMedium)
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SentenceBuilderGameView(
    onSpeak: (String, String) -> Unit,
    onCorrect: () -> Unit,
    onWrong: () -> Unit,
    onFinish: (Int, Int) -> Unit,
    onExit: () -> Unit
) {
    var idx by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var done by remember { mutableStateOf(false) }
    val puzzles = CurriculumQuizzes.sentencePuzzles

    if (done) {
        GameResultCard(score, puzzles.size, "Sentence Master!", { idx = 0; score = 0; done = false }, onExit)
        return
    }
    val current = puzzles[idx]
    val shuffled = remember(current) { current.words.shuffled() }
    val chosen = remember(current) { mutableStateListOf<String>() }

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text(current.prompt, style = MaterialTheme.typography.titleLarge)
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            color = RosePinkSoft,
            border = BorderStroke(1.5.dp, RosePink)
        ) {
            Text(
                text = if (chosen.isEmpty()) "Tap words in order..." else chosen.joinToString(" "),
                style = MaterialTheme.typography.titleLarge,
                color = RosePink,
                modifier = Modifier.padding(16.dp)
            )
        }
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            shuffled.forEach { w ->
                val used = w in chosen
                Surface(
                    modifier = Modifier.clickable(enabled = !used) { chosen.add(w) },
                    shape = RoundedCornerShape(50),
                    color = if (used) MaterialTheme.colorScheme.surfaceVariant else AcademyBlue
                ) {
                    Text(
                        w,
                        style = MaterialTheme.typography.labelLarge,
                        color = if (used) Color.Gray else Color.White,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                    )
                }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            FilledTonalButton(onClick = { chosen.clear() }) { Text("Reset") }
            Button(
                onClick = {
                    val ok = chosen.toList() == current.words
                    if (ok) {
                        score++
                        onCorrect()
                        onSpeak(current.words.joinToString(" "), "en-US")
                    } else onWrong()
                    if (idx < puzzles.lastIndex) idx++ else {
                        done = true
                        onFinish(score, puzzles.size)
                    }
                },
                enabled = chosen.size == current.words.size
            ) {
                Text("Check Sentence")
            }
        }
    }
}

@Composable
private fun ColorShapeGameView(
    onSpeak: (String, String) -> Unit,
    onCorrect: () -> Unit,
    onWrong: () -> Unit,
    onFinish: (Int, Int) -> Unit,
    onExit: () -> Unit
) {
    val items = listOf(
        Triple("Circle", Color(0xFFEF4444), "Red Circle"),
        Triple("Square", Color(0xFF2563EB), "Blue Square"),
        Triple("Triangle", Color(0xFF22C55E), "Green Triangle"),
        Triple("Circle", Color(0xFFFACC15), "Yellow Circle")
    )
    var round by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var done by remember { mutableStateOf(false) }

    if (done) {
        GameResultCard(score, items.size, "Color & Shape Star!", { round = 0; score = 0; done = false }, onExit)
        return
    }
    val target = items[round]
    Column(verticalArrangement = Arrangement.spacedBy(14.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Tap the ${target.third}!", style = MaterialTheme.typography.headlineMedium)
            SpeakButton(onClick = { onSpeak("Tap the ${target.third}", "en-US") })
        }
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(items) { item ->
                Surface(
                    modifier = Modifier
                        .aspectRatio(1f)
                        .clickable {
                            if (item == target) {
                                score++
                                onCorrect()
                            } else onWrong()
                            if (round < items.lastIndex) round++ else {
                                done = true
                                onFinish(score, items.size)
                            }
                        },
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(2.dp, item.second.copy(alpha = 0.4f))
                ) {
                    Canvas(modifier = Modifier.fillMaxSize().padding(28.dp)) {
                        when (item.first) {
                            "Circle" -> drawCircle(color = item.second)
                            "Square" -> drawRect(color = item.second)
                            else -> {
                                val path = Path().apply {
                                    moveTo(size.width / 2f, 0f)
                                    lineTo(size.width, size.height)
                                    lineTo(0f, size.height)
                                    close()
                                }
                                drawPath(path = path, color = item.second)
                            }
                        }
                    }
                }
            }
        }
    }
}
