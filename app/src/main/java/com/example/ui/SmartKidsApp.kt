package com.example.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Games
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.outlined.Brush
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Games
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.model.GameType
import com.example.data.model.SubjectId
import com.example.ui.components.CelebrationToast
import com.example.ui.screens.DrawingStudioScreen
import com.example.ui.screens.GamesHubScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ParentDashboardScreen
import com.example.ui.screens.RewardsScreen
import com.example.ui.screens.SubjectDetailScreen
import com.example.ui.screens.TutorDialog

private enum class MainTab(
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val tag: String
) {
    LEARN("Learn", Icons.Filled.MenuBook, Icons.Outlined.MenuBook, "nav_learn"),
    GAMES("Games", Icons.Filled.Games, Icons.Outlined.Games, "nav_games"),
    ART("Art", Icons.Filled.Brush, Icons.Outlined.Brush, "nav_art"),
    REWARDS("Awards", Icons.Filled.EmojiEvents, Icons.Outlined.EmojiEvents, "nav_rewards"),
    PARENTS("Parents", Icons.Filled.Shield, Icons.Outlined.Shield, "nav_parents")
}

@Composable
fun SmartKidsApp(
    viewModel: AcademyViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    var activeTab by remember { mutableStateOf(MainTab.LEARN) }
    var openSubject by remember { mutableStateOf<SubjectId?>(null) }
    var showTutor by remember { mutableStateOf(false) }
    var pendingGameLaunch by remember { mutableStateOf<Pair<GameType, SubjectId?>?>(null) }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 680.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (!useRail && openSubject == null) {
                    NavigationBar(
                        windowInsets = WindowInsets.navigationBars,
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        MainTab.entries.forEach { tab ->
                            val selected = activeTab == tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = {
                                    activeTab = tab
                                    openSubject = null
                                },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label, style = MaterialTheme.typography.labelSmall) },
                                modifier = Modifier.testTag(tab.tag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail && openSubject == null) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        MainTab.entries.forEach { tab ->
                            val selected = activeTab == tab
                            NavigationRailItem(
                                selected = selected,
                                onClick = {
                                    activeTab = tab
                                    openSubject = null
                                },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label) },
                                modifier = Modifier.testTag(tab.tag)
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f)) {
                    if (openSubject != null) {
                        SubjectDetailScreen(
                            subjectId = openSubject!!,
                            state = state,
                            onBack = { openSubject = null },
                            onSpeak = { text, lang -> viewModel.speak(text, lang) },
                            onCompleteLesson = { id, subj -> viewModel.completeLesson(id, subj) },
                            onCorrectSound = { viewModel.audio.playCorrectChime() },
                            onWrongSound = { viewModel.audio.playWrongBoop() },
                            onRecordQuizScore = { subj, label, score, total ->
                                viewModel.recordGameScore(subj, label, score, total, false)
                            },
                            onStartMatching = { subj ->
                                pendingGameLaunch = GameType.MATCHING to subj
                                openSubject = null
                                activeTab = MainTab.GAMES
                            },
                            onOpenDrawingStudio = {
                                openSubject = null
                                activeTab = MainTab.ART
                            },
                            onOpenRewards = {
                                openSubject = null
                                activeTab = MainTab.REWARDS
                            }
                        )
                    } else {
                        when (activeTab) {
                            MainTab.LEARN -> HomeScreen(
                                state = state,
                                onSubjectClick = { subj ->
                                    openSubject = subj
                                    viewModel.speak("Let's explore ${subj.title}!", "en-US")
                                },
                                onAgeLevelSelected = { level ->
                                    viewModel.updateAgeLevel(level)
                                    viewModel.speak("${level.label} level selected!", "en-US")
                                },
                                onOpenDailyChallenge = {
                                    pendingGameLaunch = GameType.DAILY_CHALLENGE to null
                                    activeTab = MainTab.GAMES
                                },
                                onOpenTutor = { showTutor = true },
                                onSpeakWelcome = {
                                    viewModel.speak("Welcome to Smart Kids Academy, ${state.profile.name}! Pick any subject to start learning!", "en-US")
                                }
                            )
                            MainTab.GAMES -> GamesHubScreen(
                                state = state,
                                initialGame = pendingGameLaunch?.first,
                                initialSubject = pendingGameLaunch?.second,
                                onConsumeInitialLaunch = { pendingGameLaunch = null },
                                onSpeak = { t, l -> viewModel.speak(t, l) },
                                onCorrectSound = { viewModel.audio.playCorrectChime() },
                                onWrongSound = { viewModel.audio.playWrongBoop() },
                                onGameFinished = { subj, gType, s, tot, daily ->
                                    viewModel.recordGameScore(subj, gType, s, tot, daily)
                                }
                            )
                            MainTab.ART -> DrawingStudioScreen(
                                state = state,
                                onSaveDrawing = { title, tmpl, strokes ->
                                    viewModel.saveDrawing(title, tmpl, strokes)
                                },
                                onDeleteDrawing = { id -> viewModel.deleteDrawing(id) },
                                onSpeak = { viewModel.speak(it, "en-US") }
                            )
                            MainTab.REWARDS -> RewardsScreen(
                                state = state,
                                onSpeak = { viewModel.speak(it, "en-US") }
                            )
                            MainTab.PARENTS -> ParentDashboardScreen(
                                state = state,
                                onUpdateChildName = viewModel::updateChildName,
                                onUpdateAgeLevel = viewModel::updateAgeLevel,
                                onUpdateAvatar = viewModel::updateAvatar,
                                onUpdateDailyLimit = viewModel::updateDailyLimit,
                                onSetSoundEffects = viewModel::setSoundEffects,
                                onSetVoiceEnabled = viewModel::setVoiceEnabled,
                                onSetSlowSpeech = viewModel::setSlowSpeech,
                                onToggleSubject = viewModel::toggleSubject,
                                onUpdatePin = viewModel::updateParentPin,
                                onResetProgress = viewModel::resetAllProgress
                            )
                        }
                    }

                    CelebrationToast(
                        message = state.celebrationBanner,
                        onDismiss = viewModel::dismissCelebration,
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .statusBarsPadding()
                    )
                }
            }
        }
    }

    if (showTutor) {
        TutorDialog(
            messages = state.tutorMessages,
            onAsk = viewModel::askTutor,
            onSpeak = { text, lang -> viewModel.speak(text, lang) },
            onDismiss = { showTutor = false }
        )
    }
}
