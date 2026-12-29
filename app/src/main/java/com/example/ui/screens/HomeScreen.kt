package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.AgeLevel
import com.example.data.model.SubjectId
import com.example.ui.AcademyUiState
import com.example.ui.components.AcademyAsyncImage
import com.example.ui.components.ChildAvatarBubble
import com.example.ui.components.SectionHeader
import com.example.ui.components.StarPill
import com.example.ui.components.StreakPill
import com.example.ui.components.SubjectSymbolBadge
import com.example.ui.theme.AcademyBlue
import com.example.ui.theme.AcademyBlueDark
import com.example.ui.theme.CoralOrange
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.SunnyGold
import com.example.ui.theme.SunnyGoldSoft

@Composable
fun HomeScreen(
    state: AcademyUiState,
    onSubjectClick: (SubjectId) -> Unit,
    onAgeLevelSelected: (AgeLevel) -> Unit,
    onOpenDailyChallenge: () -> Unit,
    onOpenTutor: () -> Unit,
    onSpeakWelcome: () -> Unit,
    modifier: Modifier = Modifier
) {
    val visibleSubjects = SubjectId.entries.filter { it in state.profile.enabledSubjects }

    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 158.dp),
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Top Profile Bar
        item(span = { GridItemSpan(maxLineSpan) }) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    ChildAvatarBubble(avatarIndex = state.profile.avatarIndex)
                    Spacer(Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "Hi, ${state.profile.name}!",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Shield,
                                contentDescription = "Child safe offline",
                                tint = MeadowGreen,
                                modifier = Modifier.size(13.dp)
                            )
                            Text(
                                text = "100% Offline • Child Safe",
                                style = MaterialTheme.typography.labelSmall,
                                color = MeadowGreen
                            )
                        }
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    StreakPill(days = state.profile.streakDays)
                    StarPill(stars = state.totalStars)
                }
            }
        }

        // Joyful Hero Banner
        item(span = { GridItemSpan(maxLineSpan) }) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSpeakWelcome() }
                    .testTag("hero_banner_card"),
                shape = RoundedCornerShape(26.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(176.dp)
                ) {
                    AcademyAsyncImage(
                        resId = R.drawable.img_hero_academy,
                        contentDescription = "Smart Kids Academy wonderland",
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        AcademyBlueDark.copy(alpha = 0.86f),
                                        AcademyBlue.copy(alpha = 0.42f),
                                        Color.Transparent
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .fillMaxWidth(0.68f)
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Surface(
                            color = SunnyGold,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = "Smart Kids Academy",
                                style = MaterialTheme.typography.labelMedium,
                                color = AcademyBlueDark,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Text(
                            text = "Ready for a fun adventure?",
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "240+ chapters • 2,400+ lessons • Voice",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.92f)
                        )
                    }
                }
            }
        }

        // Age Level Switcher
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Learning Level",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(AgeLevel.entries) { level ->
                        val selected = state.profile.ageLevel == level
                        FilterChip(
                            selected = selected,
                            onClick = { onAgeLevelSelected(level) },
                            modifier = Modifier.testTag("age_chip_${level.name.lowercase()}"),
                            label = {
                                Text(
                                    text = "${level.label} (${level.ageRange})",
                                    style = MaterialTheme.typography.labelMedium
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = Color.White
                            ),
                            shape = RoundedCornerShape(50)
                        )
                    }
                }
            }
        }

        // Quick Action Duo: Daily Challenge + Ask Pip the Owl
        item(span = { GridItemSpan(maxLineSpan) }) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onOpenDailyChallenge() }
                        .testTag("daily_challenge_card"),
                    shape = RoundedCornerShape(22.dp),
                    color = SunnyGoldSoft,
                    border = BorderStroke(1.5.dp, SunnyGold)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(
                                imageVector = if (state.dailyChallengeDoneToday) Icons.Filled.CheckCircle else Icons.Filled.EmojiEvents,
                                contentDescription = "Daily Challenge",
                                tint = if (state.dailyChallengeDoneToday) MeadowGreen else CoralOrange,
                                modifier = Modifier.size(28.dp)
                            )
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = if (state.dailyChallengeDoneToday) MeadowGreen else CoralOrange
                            ) {
                                Text(
                                    text = if (state.dailyChallengeDoneToday) "Done!" else "+30",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                        Text(
                            text = "Daily Challenge",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "5 fun mixed questions",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onOpenTutor() }
                        .testTag("ask_pip_card"),
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f))
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        AcademyAsyncImage(
                            resId = R.drawable.img_tutor_owl,
                            contentDescription = "Pip the Owl teacher",
                            modifier = Modifier
                                .size(52.dp)
                                .clip(CircleShape)
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.AutoAwesome,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = "Teacher",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Text(
                                text = "Ask Pip!",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Text(
                                text = "Offline hints",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        // Section Title for all 12 subjects
        item(span = { GridItemSpan(maxLineSpan) }) {
            SectionHeader(
                title = "All Subjects (${visibleSubjects.size})",
                subtitle = "Tap any subject to listen, learn & earn stars!",
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        // Subject Cards Grid
        items(visibleSubjects, key = { it.name }) { subject ->
            val fraction = state.subjectCompletionFraction(subject)
            val animatedProgress by animateFloatAsState(targetValue = fraction, label = "prog")
            val done = state.subjectDoneCount(subject)
            val total = state.subjectTotalCount(subject)
            val accent = subject.accentColor()
            val container = subject.containerColor()

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSubjectClick(subject) }
                    .testTag("subject_card_${subject.name.lowercase()}"),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.5.dp, accent.copy(alpha = 0.22f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        SubjectSymbolBadge(
                            symbol = subject.emoji,
                            accent = accent,
                            container = container
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Open ${subject.title}",
                            tint = accent.copy(alpha = 0.7f),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Text(
                        text = subject.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = subject.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        LinearProgressIndicator(
                            progress = { animatedProgress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(7.dp)
                                .clip(RoundedCornerShape(50)),
                            color = accent,
                            trackColor = container,
                            strokeCap = StrokeCap.Round
                        )
                        Text(
                            text = "20 chapters • $done / $total done",
                            style = MaterialTheme.typography.labelSmall,
                            color = accent
                        )
                    }
                }
            }
        }

        // Bottom breathing room
        item(span = { GridItemSpan(maxLineSpan) }) {
            Spacer(Modifier.height(16.dp))
        }
    }
}
