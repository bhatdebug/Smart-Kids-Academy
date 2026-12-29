package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.AgeLevel
import com.example.data.model.ChildProfile
import com.example.data.model.SubjectId
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val Context.academyDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "academy_prefs"
)

class PreferencesStore(private val context: Context) {

    private object Keys {
        val CHILD_NAME = stringPreferencesKey("child_name")
        val AGE_LEVEL = stringPreferencesKey("age_level")
        val AVATAR_INDEX = intPreferencesKey("avatar_index")
        val STREAK_DAYS = intPreferencesKey("streak_days")
        val LAST_ACTIVE_DATE = stringPreferencesKey("last_active_date")
        val DAILY_LIMIT_MINUTES = intPreferencesKey("daily_limit_minutes")
        val TODAY_MINUTES_DATE = stringPreferencesKey("today_minutes_date")
        val TODAY_SECONDS_USED = intPreferencesKey("today_seconds_used")
        val SOUND_EFFECTS = booleanPreferencesKey("sound_effects")
        val VOICE_ENABLED = booleanPreferencesKey("voice_enabled")
        val SLOW_SPEECH = booleanPreferencesKey("slow_speech")
        val ENABLED_SUBJECTS = stringSetPreferencesKey("enabled_subjects")
        val PARENT_PIN = stringPreferencesKey("parent_pin")
        val BONUS_STARS = intPreferencesKey("bonus_stars")
        val DAILY_CHALLENGE_DATE = stringPreferencesKey("daily_challenge_date")
    }

    private fun todayKey(): String =
        SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    private fun yesterdayKey(): String =
        SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date(System.currentTimeMillis() - 86_400_000L))

    val profileFlow: Flow<ChildProfile> = context.academyDataStore.data.map { prefs ->
        val today = todayKey()
        val storedDate = prefs[Keys.TODAY_MINUTES_DATE] ?: today
        val secondsUsed = if (storedDate == today) prefs[Keys.TODAY_SECONDS_USED] ?: 0 else 0
        val enabledRaw = prefs[Keys.ENABLED_SUBJECTS]
        val enabledSubjects = if (enabledRaw.isNullOrEmpty()) {
            SubjectId.entries.toSet()
        } else {
            enabledRaw.mapNotNull { name ->
                runCatching { SubjectId.valueOf(name) }.getOrNull()
            }.toSet().ifEmpty { SubjectId.entries.toSet() }
        }
        val ageLevel = prefs[Keys.AGE_LEVEL]?.let {
            runCatching { AgeLevel.valueOf(it) }.getOrNull()
        } ?: AgeLevel.BEGINNER

        ChildProfile(
            name = prefs[Keys.CHILD_NAME] ?: "Little Explorer",
            ageLevel = ageLevel,
            avatarIndex = prefs[Keys.AVATAR_INDEX] ?: 0,
            streakDays = prefs[Keys.STREAK_DAYS] ?: 1,
            dailyLimitMinutes = prefs[Keys.DAILY_LIMIT_MINUTES] ?: 45,
            todayMinutesUsed = secondsUsed / 60,
            soundEffectsEnabled = prefs[Keys.SOUND_EFFECTS] ?: true,
            voiceEnabled = prefs[Keys.VOICE_ENABLED] ?: true,
            slowSpeech = prefs[Keys.SLOW_SPEECH] ?: false,
            enabledSubjects = enabledSubjects,
            parentPin = prefs[Keys.PARENT_PIN] ?: "1234"
        )
    }

    val bonusStarsFlow: Flow<Int> = context.academyDataStore.data.map { it[Keys.BONUS_STARS] ?: 0 }

    val dailyChallengeCompletedTodayFlow: Flow<Boolean> = context.academyDataStore.data.map {
        it[Keys.DAILY_CHALLENGE_DATE] == todayKey()
    }

    suspend fun recordDailyVisit() {
        val today = todayKey()
        val yesterday = yesterdayKey()
        context.academyDataStore.edit { prefs ->
            val last = prefs[Keys.LAST_ACTIVE_DATE]
            when (last) {
                today -> Unit
                yesterday -> {
                    prefs[Keys.STREAK_DAYS] = (prefs[Keys.STREAK_DAYS] ?: 1) + 1
                    prefs[Keys.LAST_ACTIVE_DATE] = today
                }
                else -> {
                    prefs[Keys.STREAK_DAYS] = 1
                    prefs[Keys.LAST_ACTIVE_DATE] = today
                }
            }
            if (prefs[Keys.TODAY_MINUTES_DATE] != today) {
                prefs[Keys.TODAY_MINUTES_DATE] = today
                prefs[Keys.TODAY_SECONDS_USED] = 0
            }
        }
    }

    suspend fun addActiveSeconds(deltaSeconds: Int) {
        val today = todayKey()
        context.academyDataStore.edit { prefs ->
            val storedDate = prefs[Keys.TODAY_MINUTES_DATE]
            val current = if (storedDate == today) prefs[Keys.TODAY_SECONDS_USED] ?: 0 else 0
            prefs[Keys.TODAY_MINUTES_DATE] = today
            prefs[Keys.TODAY_SECONDS_USED] = current + deltaSeconds
        }
    }

    suspend fun updateChildName(name: String) {
        val clean = name.trim().take(24).ifEmpty { "Little Explorer" }
        context.academyDataStore.edit { it[Keys.CHILD_NAME] = clean }
    }

    suspend fun updateAgeLevel(level: AgeLevel) {
        context.academyDataStore.edit { it[Keys.AGE_LEVEL] = level.name }
    }

    suspend fun updateAvatar(index: Int) {
        context.academyDataStore.edit { it[Keys.AVATAR_INDEX] = index }
    }

    suspend fun updateDailyLimit(minutes: Int) {
        context.academyDataStore.edit { it[Keys.DAILY_LIMIT_MINUTES] = minutes.coerceIn(10, 180) }
    }

    suspend fun setSoundEffects(enabled: Boolean) {
        context.academyDataStore.edit { it[Keys.SOUND_EFFECTS] = enabled }
    }

    suspend fun setVoiceEnabled(enabled: Boolean) {
        context.academyDataStore.edit { it[Keys.VOICE_ENABLED] = enabled }
    }

    suspend fun setSlowSpeech(slow: Boolean) {
        context.academyDataStore.edit { it[Keys.SLOW_SPEECH] = slow }
    }

    suspend fun toggleSubject(subject: SubjectId, enabled: Boolean) {
        context.academyDataStore.edit { prefs ->
            val current = (prefs[Keys.ENABLED_SUBJECTS] ?: SubjectId.entries.map { it.name }.toSet()).toMutableSet()
            if (enabled) {
                current.add(subject.name)
            } else if (current.size > 1) {
                current.remove(subject.name)
            }
            prefs[Keys.ENABLED_SUBJECTS] = current
        }
    }

    suspend fun updateParentPin(newPin: String) {
        if (newPin.length == 4 && newPin.all { it.isDigit() }) {
            context.academyDataStore.edit { it[Keys.PARENT_PIN] = newPin }
        }
    }

    suspend fun addBonusStars(amount: Int) {
        context.academyDataStore.edit {
            it[Keys.BONUS_STARS] = (it[Keys.BONUS_STARS] ?: 0) + amount
        }
    }

    suspend fun markDailyChallengeDone() {
        context.academyDataStore.edit { it[Keys.DAILY_CHALLENGE_DATE] = todayKey() }
    }

    suspend fun resetLearningStats() {
        context.academyDataStore.edit {
            it[Keys.BONUS_STARS] = 0
            it[Keys.STREAK_DAYS] = 1
            it.remove(Keys.DAILY_CHALLENGE_DATE)
        }
    }
}
