package com.example.ui.screens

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.curriculum.CurriculumQuizzes
import com.example.data.model.SubjectId
import com.example.ui.AcademyUiState
import com.example.ui.components.AcademyAsyncImage
import com.example.ui.components.SectionHeader
import com.example.ui.theme.AcademyBlue
import com.example.ui.theme.CoralOrange
import com.example.ui.theme.CoralOrangeSoft
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MeadowGreenSoft
import com.example.ui.theme.SunnyGold
import com.example.ui.theme.SunnyGoldDark
import com.example.ui.theme.SunnyGoldSoft
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun RewardsScreen(
    state: AcademyUiState,
    onSpeak: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var viewingCert by remember { mutableStateOf<SubjectId?>(null) }
    val earnedCerts = SubjectId.entries.filter { state.isCertificateEarned(it) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            SectionHeader(
                title = "Rewards & Certificates",
                subtitle = "Celebrate every star, badge & completed subject!"
            )
        }

        // Top Summary Stats
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                SummaryStatCard("Stars", "${state.totalStars}", Icons.Filled.Star, SunnyGoldSoft, SunnyGoldDark, Modifier.weight(1f))
                SummaryStatCard("Streak", "${state.profile.streakDays}d", Icons.Filled.LocalFireDepartment, CoralOrangeSoft, CoralOrange, Modifier.weight(1f))
                SummaryStatCard("Lessons", "${state.completedLessonIds.size}", Icons.Filled.MenuBook, MeadowGreenSoft, MeadowGreen, Modifier.weight(1f))
            }
        }

        // Achievement Badges
        item {
            Text("Achievement Badges (${state.unlockedBadgeIds.size}/${CurriculumQuizzes.badges.size})", style = MaterialTheme.typography.titleLarge)
        }
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(CurriculumQuizzes.badges) { badge ->
                    val unlocked = badge.id in state.unlockedBadgeIds
                    Card(
                        modifier = Modifier.width(142.dp),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (unlocked) SunnyGoldSoft else MaterialTheme.colorScheme.surfaceVariant
                        ),
                        border = BorderStroke(1.5.dp, if (unlocked) SunnyGold else Color.Transparent)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(CircleShape)
                                    .background(if (unlocked) SunnyGold else Color.LightGray.copy(alpha = 0.4f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (unlocked) Icons.Filled.EmojiEvents else Icons.Filled.Lock,
                                    contentDescription = badge.title,
                                    tint = if (unlocked) SunnyGoldDark else Color.Gray,
                                    modifier = Modifier.size(26.dp)
                                )
                            }
                            Text(badge.title, style = MaterialTheme.typography.titleSmall, textAlign = TextAlign.Center)
                            Text(
                                badge.requirementText,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (unlocked) MeadowGreen else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        // Certificates
        item {
            Text("Subject Certificates (${earnedCerts.size})", style = MaterialTheme.typography.titleLarge)
        }
        if (earnedCerts.isEmpty()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Filled.WorkspacePremium, contentDescription = null, tint = SunnyGoldDark, modifier = Modifier.size(44.dp))
                        Text("Your certificates will sparkle here!", style = MaterialTheme.typography.titleMedium)
                        Text(
                            "Finish 3 lessons (or 1 lesson + 1 quiz) in any subject to unlock a printable achievement certificate.",
                            style = MaterialTheme.typography.bodySmall,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        } else {
            items(earnedCerts) { subject ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            viewingCert = subject
                            onSpeak("Congratulations ${state.profile.name}! You earned the ${subject.title} certificate!")
                        }
                        .testTag("certificate_card_${subject.name.lowercase()}"),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = SunnyGoldSoft),
                    border = BorderStroke(2.dp, SunnyGold)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(Icons.Filled.WorkspacePremium, contentDescription = null, tint = SunnyGoldDark, modifier = Modifier.size(36.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("${subject.title} Star Certificate", style = MaterialTheme.typography.titleMedium)
                            Text("Tap to view award for ${state.profile.name}", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }

        // Quiz History
        item {
            Text("Recent Quiz & Game Scores", style = MaterialTheme.typography.titleLarge)
        }
        if (state.quizAttempts.isEmpty()) {
            item {
                Text(
                    "No games played yet — hop into the Games tab to earn your first trophy!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            items(state.quizAttempts.take(8)) { attempt ->
                val dateStr = remember(attempt.timestamp) {
                    SimpleDateFormat("MMM d, h:mm a", Locale.getDefault()).format(Date(attempt.timestamp))
                }
                val subjTitle = runCatching { SubjectId.valueOf(attempt.subjectId).shortTitle }.getOrDefault(attempt.subjectId)
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("${attempt.gameType} • $subjTitle", style = MaterialTheme.typography.titleSmall)
                            Text(dateStr, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("${attempt.score}/${attempt.totalQuestions}", style = MaterialTheme.typography.titleMedium, color = AcademyBlue)
                            Text("+${attempt.starsEarned} Stars", style = MaterialTheme.typography.labelSmall, color = SunnyGoldDark)
                        }
                    }
                }
            }
        }

        item { Spacer(Modifier.height(16.dp)) }
    }

    if (viewingCert != null) {
        val certSubject = viewingCert!!
        val today = remember { SimpleDateFormat("MMMM d, yyyy", Locale.getDefault()).format(Date()) }
        AlertDialog(
            onDismissRequest = { viewingCert = null },
            confirmButton = {
                Button(onClick = { viewingCert = null }) { Text("Awesome!") }
            },
            title = {
                Text("Official Award", style = MaterialTheme.typography.headlineMedium, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
            },
            text = {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    AcademyAsyncImage(
                        resId = R.drawable.img_certificate_banner,
                        contentDescription = "Certificate award ribbon",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(130.dp)
                            .clip(RoundedCornerShape(16.dp))
                    )
                    Text("Certificate of Achievement", style = MaterialTheme.typography.titleMedium, color = SunnyGoldDark)
                    Text("Proudly presented to", style = MaterialTheme.typography.bodySmall)
                    Text(state.profile.name, style = MaterialTheme.typography.headlineLarge, color = AcademyBlue, fontWeight = FontWeight.Bold)
                    Text(
                        "for shining bright in ${certSubject.title} at Smart Kids Academy!",
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center
                    )
                    Text("Awarded on $today", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        )
    }
}

@Composable
private fun SummaryStatCard(
    label: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    bg: Color,
    fg: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        color = bg,
        border = BorderStroke(1.5.dp, fg.copy(alpha = 0.28f))
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(icon, contentDescription = label, tint = fg, modifier = Modifier.size(24.dp))
            Text(value, style = MaterialTheme.typography.headlineMedium, color = fg, fontWeight = FontWeight.Bold)
            Text(label, style = MaterialTheme.typography.labelSmall, color = fg)
        }
    }
}
