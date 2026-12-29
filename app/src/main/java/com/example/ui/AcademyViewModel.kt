package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.audio.SoundAndVoiceEngine
import com.example.data.curriculum.CurriculumQuizzes
import com.example.data.curriculum.CurriculumWorld
import com.example.data.curriculum.TutorCoach
import com.example.data.local.AcademyDatabase
import com.example.data.local.AcademyRepository
import com.example.data.local.CompletedLessonEntity
import com.example.data.local.PreferencesStore
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.SavedDrawingEntity
import com.example.data.model.AgeLevel
import com.example.data.model.ChildProfile
import com.example.data.model.SubjectId
import com.example.data.model.TutorMessage
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

data class AcademyUiState(
    val profile: ChildProfile = ChildProfile(),
    val completedLessonIds: Set<String> = emptySet(),
    val completedLessons: List<CompletedLessonEntity> = emptyList(),
    val quizAttempts: List<QuizAttemptEntity> = emptyList(),
    val unlockedBadgeIds: Set<String> = emptySet(),
    val savedDrawings: List<SavedDrawingEntity> = emptyList(),
    val totalStars: Int = 0,
    val dailyChallengeDoneToday: Boolean = false,
    val celebrationBanner: String? = null,
    val tutorMessages: List<TutorMessage> = listOf(
        TutorMessage(
            id = 1L,
            fromTutor = true,
            text = "Hoot-hoot! I'm Pip the Owl, your friendly offline teacher. Tap any quick question or type your own!"
        )
    )
) {
    fun subjectCompletionFraction(subjectId: SubjectId): Float {
        val total = subjectTotalCount(subjectId)
        if (total == 0) return 0f
        return (subjectDoneCount(subjectId).toFloat() / total.toFloat()).coerceIn(0f, 1f)
    }

    fun subjectDoneCount(subjectId: SubjectId): Int =
        completedLessons.count { it.subjectId == subjectId.name }

    fun subjectTotalCount(subjectId: SubjectId): Int =
        com.example.data.curriculum.expanded.ExpandedCurriculumProvider.totalLessonsCount(subjectId)

    fun isCertificateEarned(subjectId: SubjectId): Boolean {
        val done = subjectDoneCount(subjectId)
        val quizPassed = quizAttempts.any { it.subjectId == subjectId.name && it.score >= 1 }
        return done >= 3 || (done >= 1 && quizPassed)
    }
}

private data class StatsBundle(
    val lessons: List<CompletedLessonEntity>,
    val quizzes: List<QuizAttemptEntity>,
    val badges: Set<String>,
    val drawings: List<SavedDrawingEntity>,
    val bonusStars: Int,
    val dailyDone: Boolean
)

class AcademyViewModel(application: Application) : AndroidViewModel(application) {

    private val database = AcademyDatabase.getInstance(application)
    private val repository = AcademyRepository(
        dao = database.academyDao(),
        prefs = PreferencesStore(application)
    )
    val audio = SoundAndVoiceEngine(application)

    private val _celebrationBanner = MutableStateFlow<String?>(null)
    private val _tutorMessages = MutableStateFlow(
        listOf(
            TutorMessage(
                id = 1L,
                fromTutor = true,
                text = "Hoot-hoot! I'm Pip the Owl, your friendly offline teacher. Ask me anything about Maths, Science, English, Hindi, Urdu, Arabic, Stories, or Art!"
            )
        )
    )

    private val statsFlow = combine(
        repository.completedLessonsFlow,
        repository.quizAttemptsFlow,
        repository.unlockedBadgesFlow,
        repository.savedDrawingsFlow,
        repository.bonusStarsFlow,
        repository.dailyChallengeCompletedTodayFlow
    ) { values ->
        @Suppress("UNCHECKED_CAST")
        val lessons = values[0] as List<CompletedLessonEntity>
        @Suppress("UNCHECKED_CAST")
        val quizzes = values[1] as List<QuizAttemptEntity>
        @Suppress("UNCHECKED_CAST")
        val badges = (values[2] as List<com.example.data.local.UnlockedBadgeEntity>).map { it.badgeId }.toSet()
        @Suppress("UNCHECKED_CAST")
        val drawings = values[3] as List<SavedDrawingEntity>
        val bonus = values[4] as Int
        val dailyDone = values[5] as Boolean
        StatsBundle(lessons, quizzes, badges, drawings, bonus, dailyDone)
    }

    val uiState: StateFlow<AcademyUiState> = combine(
        repository.profileFlow,
        statsFlow,
        _celebrationBanner,
        _tutorMessages
    ) { profile, stats, banner, messages ->
        audio.voiceEnabled = profile.voiceEnabled
        audio.soundEffectsEnabled = profile.soundEffectsEnabled
        audio.slowSpeech = profile.slowSpeech

        val lessonStars = stats.lessons.sumOf { it.starsEarned }
        val quizStars = stats.quizzes.sumOf { it.starsEarned }
        val totalStars = lessonStars + quizStars + stats.bonusStars

        AcademyUiState(
            profile = profile,
            completedLessonIds = stats.lessons.map { it.lessonId }.toSet(),
            completedLessons = stats.lessons,
            quizAttempts = stats.quizzes,
            unlockedBadgeIds = stats.badges,
            savedDrawings = stats.drawings,
            totalStars = totalStars,
            dailyChallengeDoneToday = stats.dailyDone,
            celebrationBanner = banner,
            tutorMessages = messages
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = AcademyUiState()
    )

    init {
        viewModelScope.launch {
            repository.recordDailyVisit()
        }
        // Lightweight offline screen-time tracker (ticks every 30s)
        viewModelScope.launch {
            while (isActive) {
                delay(30_000L)
                repository.addActiveSeconds(30)
            }
        }
        // Keep badges automatically unlocked when criteria are met
        viewModelScope.launch {
            uiState.collect { state ->
                checkAndUnlockBadges(state)
            }
        }
    }

    private suspend fun checkAndUnlockBadges(state: AcademyUiState) {
        val lessonsCount = state.completedLessonIds.size
        val quizzesCount = state.quizAttempts.size
        val drawingsCount = state.savedDrawings.size
        val stars = state.totalStars
        val streak = state.profile.streakDays

        for (badge in CurriculumQuizzes.badges) {
            if (badge.id in state.unlockedBadgeIds) continue
            val earned =
                (badge.targetLessons > 0 && lessonsCount >= badge.targetLessons) ||
                    (badge.targetQuizzes > 0 && quizzesCount >= badge.targetQuizzes) ||
                    (badge.targetStars > 0 && stars >= badge.targetStars) ||
                    (badge.targetStreak > 0 && streak >= badge.targetStreak) ||
                    (badge.targetDrawings > 0 && drawingsCount >= badge.targetDrawings)
            if (earned) {
                repository.unlockBadge(badge.id)
                showCelebration("Badge Unlocked: ${badge.title}!")
                audio.playCelebrationFanfare()
            }
        }
    }

    fun speak(text: String, languageTag: String = "en-US") {
        audio.speak(text, languageTag)
    }

    fun completeLesson(lessonId: String, subjectId: SubjectId) {
        if (lessonId in uiState.value.completedLessonIds) {
            audio.playTapPop()
            return
        }
        viewModelScope.launch {
            repository.completeLesson(lessonId, subjectId, stars = 5)
            audio.playCorrectChime()
            showCelebration("+5 Stars! Lesson Complete!")
        }
    }

    fun recordGameScore(
        subjectId: SubjectId,
        gameType: String,
        score: Int,
        total: Int,
        isDailyChallenge: Boolean = false
    ) {
        val earned = (score * 4).coerceAtLeast(3) + if (score == total) 8 else 0
        viewModelScope.launch {
            repository.recordQuizAttempt(
                subjectId = subjectId,
                gameType = gameType,
                score = score,
                totalQuestions = total,
                starsEarned = earned,
                isDailyChallenge = isDailyChallenge
            )
            audio.playCelebrationFanfare()
            showCelebration("Awesome! +$earned Stars Earned!")
        }
    }

    fun saveDrawing(title: String, templateId: String, strokeCount: Int) {
        viewModelScope.launch {
            repository.saveDrawing(title, templateId, strokeCount)
            audio.playCelebrationFanfare()
            showCelebration("Masterpiece Saved! +5 Stars!")
        }
    }

    fun deleteDrawing(id: Int) {
        viewModelScope.launch { repository.deleteDrawing(id) }
    }

    fun askTutor(question: String) {
        val trimmed = question.trim()
        if (trimmed.isEmpty()) return
        val profile = uiState.value.profile
        val reply = TutorCoach.answer(trimmed, profile.name, profile.ageLevel)
        val now = System.currentTimeMillis()
        _tutorMessages.update { list ->
            list + TutorMessage(id = now, fromTutor = false, text = trimmed) +
                TutorMessage(id = now + 1, fromTutor = true, text = reply)
        }
        audio.speak(reply, "en-US")
    }

    fun dismissCelebration() {
        _celebrationBanner.value = null
    }

    private fun showCelebration(message: String) {
        viewModelScope.launch {
            _celebrationBanner.value = message
            delay(2800L)
            if (_celebrationBanner.value == message) {
                _celebrationBanner.value = null
            }
        }
    }

    fun updateChildName(name: String) = viewModelScope.launch { repository.updateChildName(name) }
    fun updateAgeLevel(level: AgeLevel) = viewModelScope.launch { repository.updateAgeLevel(level) }
    fun updateAvatar(index: Int) = viewModelScope.launch { repository.updateAvatar(index) }
    fun updateDailyLimit(minutes: Int) = viewModelScope.launch { repository.updateDailyLimit(minutes) }
    fun setSoundEffects(enabled: Boolean) = viewModelScope.launch { repository.setSoundEffects(enabled) }
    fun setVoiceEnabled(enabled: Boolean) = viewModelScope.launch { repository.setVoiceEnabled(enabled) }
    fun setSlowSpeech(slow: Boolean) = viewModelScope.launch { repository.setSlowSpeech(slow) }
    fun toggleSubject(subjectId: SubjectId, enabled: Boolean) =
        viewModelScope.launch { repository.toggleSubject(subjectId, enabled) }
    fun updateParentPin(pin: String) = viewModelScope.launch { repository.updateParentPin(pin) }
    fun resetAllProgress() = viewModelScope.launch {
        repository.resetAllProgress()
        showCelebration("Progress reset for a fresh start.")
    }

    override fun onCleared() {
        super.onCleared()
        audio.shutdown()
    }
}
