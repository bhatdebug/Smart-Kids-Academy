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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.model.AgeLevel
import com.example.data.model.SubjectId
import com.example.ui.AcademyUiState
import com.example.ui.components.ChildAvatarBubble
import com.example.ui.components.SectionHeader
import com.example.ui.theme.AcademyBlue
import com.example.ui.theme.CoralOrange
import com.example.ui.theme.CrimsonError
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MeadowGreenSoft

@Composable
fun ParentDashboardScreen(
    state: AcademyUiState,
    onUpdateChildName: (String) -> Unit,
    onUpdateAgeLevel: (AgeLevel) -> Unit,
    onUpdateAvatar: (Int) -> Unit,
    onUpdateDailyLimit: (Int) -> Unit,
    onSetSoundEffects: (Boolean) -> Unit,
    onSetVoiceEnabled: (Boolean) -> Unit,
    onSetSlowSpeech: (Boolean) -> Unit,
    onToggleSubject: (SubjectId, Boolean) -> Unit,
    onUpdatePin: (String) -> Unit,
    onResetProgress: () -> Unit,
    modifier: Modifier = Modifier
) {
    var unlocked by remember { mutableStateOf(false) }
    var pinEntry by remember { mutableStateOf("") }
    var pinError by remember { mutableStateOf(false) }
    var childNameDraft by remember(state.profile.name) { mutableStateOf(state.profile.name) }
    var newPinDraft by remember { mutableStateOf("") }
    var confirmReset by remember { mutableStateOf(false) }
    var sliderMinutes by remember(state.profile.dailyLimitMinutes) {
        mutableFloatStateOf(state.profile.dailyLimitMinutes.toFloat())
    }

    if (!unlocked) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Icon(Icons.Filled.Lock, contentDescription = "Parent lock", tint = AcademyBlue, modifier = Modifier.size(48.dp))
                    Text("Parent Gate", style = MaterialTheme.typography.headlineMedium)
                    Text(
                        "Enter your 4-digit parent PIN to manage profile, screen time, subjects, and reports. (Default PIN: 1234)",
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedTextField(
                        value = pinEntry,
                        onValueChange = {
                            if (it.length <= 4 && it.all(Char::isDigit)) {
                                pinEntry = it
                                pinError = false
                            }
                        },
                        label = { Text("4-Digit PIN") },
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                        isError = pinError,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("parent_pin_input")
                    )
                    if (pinError) {
                        Text("Incorrect PIN. Please try again.", color = CrimsonError, style = MaterialTheme.typography.bodySmall)
                    }
                    Button(
                        onClick = {
                            if (pinEntry == state.profile.parentPin) {
                                unlocked = true
                                pinEntry = ""
                            } else {
                                pinError = true
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("parent_unlock_button")
                    ) {
                        Icon(Icons.Filled.LockOpen, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Unlock Parent Dashboard")
                    }
                }
            }
        }
        return
    }

    val usageRatio = (state.profile.todayMinutesUsed.toFloat() / state.profile.dailyLimitMinutes.coerceAtLeast(1)).coerceIn(0f, 1f)

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            SectionHeader(
                title = "Parent Dashboard",
                subtitle = "Controls, screen time & learning reports",
                trailing = {
                    OutlinedButton(onClick = { unlocked = false }) {
                        Text("Lock")
                    }
                }
            )
        }

        // Child Profile Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Child Profile", style = MaterialTheme.typography.titleLarge)
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedTextField(
                            value = childNameDraft,
                            onValueChange = { childNameDraft = it.take(24) },
                            label = { Text("Child's Name") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        Button(onClick = { onUpdateChildName(childNameDraft) }) {
                            Text("Save")
                        }
                    }
                    Text("Choose Mascot Avatar", style = MaterialTheme.typography.titleSmall)
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        (0..3).forEach { idx ->
                            Surface(
                                modifier = Modifier.clickable { onUpdateAvatar(idx) },
                                shape = RoundedCornerShape(16.dp),
                                border = BorderStroke(
                                    width = if (state.profile.avatarIndex == idx) 2.5.dp else 1.dp,
                                    color = if (state.profile.avatarIndex == idx) AcademyBlue else MaterialTheme.colorScheme.outline
                                )
                            ) {
                                Box(modifier = Modifier.padding(6.dp)) {
                                    ChildAvatarBubble(avatarIndex = idx)
                                }
                            }
                        }
                    }
                    Text("Age Learning Level", style = MaterialTheme.typography.titleSmall)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(AgeLevel.entries) { level ->
                            FilterChip(
                                selected = state.profile.ageLevel == level,
                                onClick = { onUpdateAgeLevel(level) },
                                label = { Text("${level.label} (${level.ageRange})") }
                            )
                        }
                    }
                }
            }
        }

        // Daily Screen Time Tracker
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Daily Screen-Time Limit", style = MaterialTheme.typography.titleLarge)
                    Text(
                        "${state.profile.todayMinutesUsed} min used today of ${state.profile.dailyLimitMinutes} min limit",
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (usageRatio >= 0.9f) CoralOrange else MeadowGreen
                    )
                    LinearProgressIndicator(
                        progress = { usageRatio },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(50)),
                        color = if (usageRatio >= 0.9f) CoralOrange else AcademyBlue,
                        strokeCap = StrokeCap.Round
                    )
                    Slider(
                        value = sliderMinutes,
                        onValueChange = { sliderMinutes = it },
                        onValueChangeFinished = { onUpdateDailyLimit(sliderMinutes.toInt()) },
                        valueRange = 15f..120f,
                        steps = 6
                    )
                    Text("Drag to set healthy limit: ${sliderMinutes.toInt()} minutes/day", style = MaterialTheme.typography.labelSmall)
                }
            }
        }

        // Audio & Voice Controls
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Voice & Audio Controls", style = MaterialTheme.typography.titleLarge)
                    ToggleRow("Voice Pronunciation (TTS)", state.profile.voiceEnabled, onSetVoiceEnabled)
                    ToggleRow("Chime & Sound Effects", state.profile.soundEffectsEnabled, onSetSoundEffects)
                    ToggleRow("Slower Speaking Speed", state.profile.slowSpeech, onSetSlowSpeech)
                }
            }
        }

        // Subject Visibility Controls (All 12 Subjects)
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Enabled Subjects", style = MaterialTheme.typography.titleLarge)
                    Text("Choose which subjects appear on the Learn screen.", style = MaterialTheme.typography.bodySmall)
                    SubjectId.entries.forEach { subj ->
                        val enabled = subj in state.profile.enabledSubjects
                        val done = state.subjectDoneCount(subj)
                        val total = state.subjectTotalCount(subj)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(subj.title, style = MaterialTheme.typography.bodyLarge)
                                Text("$done / $total lessons completed", style = MaterialTheme.typography.labelSmall, color = subj.accentColor())
                            }
                            Switch(checked = enabled, onCheckedChange = { onToggleSubject(subj, it) })
                        }
                    }
                }
            }
        }

        // Safety Guarantee Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MeadowGreenSoft),
                border = BorderStroke(1.5.dp, MeadowGreen.copy(alpha = 0.4f))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Filled.Shield, contentDescription = null, tint = MeadowGreen)
                        Text("Child Safety Verified", style = MaterialTheme.typography.titleMedium, color = MeadowGreen)
                    }
                    listOf(
                        "100% Offline local database — zero cloud uploads",
                        "No advertisements or in-app purchases",
                        "No public chat rooms or unsafe external links",
                        "Parent PIN gate protects all settings"
                    ).forEach { line ->
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = MeadowGreen, modifier = Modifier.size(16.dp))
                            Text(line, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }

        // Security PIN & Reset
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Change Parent PIN & Data", style = MaterialTheme.typography.titleLarge)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        OutlinedTextField(
                            value = newPinDraft,
                            onValueChange = { if (it.length <= 4 && it.all(Char::isDigit)) newPinDraft = it },
                            label = { Text("New 4-digit PIN") },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                            modifier = Modifier.weight(1f)
                        )
                        Button(
                            onClick = {
                                onUpdatePin(newPinDraft)
                                newPinDraft = ""
                            },
                            enabled = newPinDraft.length == 4
                        ) {
                            Text("Update")
                        }
                    }
                    OutlinedButton(
                        onClick = { confirmReset = true },
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = CrimsonError),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Filled.DeleteForever, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Reset Child Progress")
                    }
                }
            }
        }

        item { Spacer(Modifier.height(16.dp)) }
    }

    if (confirmReset) {
        AlertDialog(
            onDismissRequest = { confirmReset = false },
            title = { Text("Reset Progress?") },
            text = { Text("This clears all completed lessons, stars, badges, quiz scores, and saved gallery records on this device.") },
            confirmButton = {
                Button(
                    onClick = {
                        onResetProgress()
                        confirmReset = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = CrimsonError)
                ) {
                    Text("Reset")
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmReset = false }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun ToggleRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
