package com.example.data.local

import com.example.data.model.AgeLevel
import com.example.data.model.SubjectId
import kotlinx.coroutines.flow.Flow

class AcademyRepository(
    private val dao: AcademyDao,
    private val prefs: PreferencesStore
) {
    val profileFlow = prefs.profileFlow
    val bonusStarsFlow = prefs.bonusStarsFlow
    val dailyChallengeCompletedTodayFlow = prefs.dailyChallengeCompletedTodayFlow

    val completedLessonsFlow: Flow<List<CompletedLessonEntity>> = dao.observeCompletedLessons()
    val quizAttemptsFlow: Flow<List<QuizAttemptEntity>> = dao.observeQuizAttempts()
    val unlockedBadgesFlow: Flow<List<UnlockedBadgeEntity>> = dao.observeUnlockedBadges()
    val savedDrawingsFlow: Flow<List<SavedDrawingEntity>> = dao.observeSavedDrawings()

    suspend fun recordDailyVisit() = prefs.recordDailyVisit()

    suspend fun addActiveSeconds(deltaSeconds: Int) = prefs.addActiveSeconds(deltaSeconds)

    suspend fun completeLesson(lessonId: String, subjectId: SubjectId, stars: Int = 5) {
        dao.insertCompletedLesson(
            CompletedLessonEntity(
                lessonId = lessonId,
                subjectId = subjectId.name,
                starsEarned = stars
            )
        )
    }

    suspend fun recordQuizAttempt(
        subjectId: SubjectId,
        gameType: String,
        score: Int,
        totalQuestions: Int,
        starsEarned: Int,
        isDailyChallenge: Boolean = false
    ) {
        dao.insertQuizAttempt(
            QuizAttemptEntity(
                subjectId = subjectId.name,
                gameType = gameType,
                score = score,
                totalQuestions = totalQuestions,
                starsEarned = starsEarned
            )
        )
        if (isDailyChallenge) {
            prefs.markDailyChallengeDone()
            prefs.addBonusStars(10)
        }
    }

    suspend fun unlockBadge(badgeId: String) {
        dao.insertBadge(UnlockedBadgeEntity(badgeId = badgeId))
    }

    suspend fun saveDrawing(title: String, templateId: String, strokeCount: Int) {
        dao.insertSavedDrawing(
            SavedDrawingEntity(
                title = title,
                templateId = templateId,
                strokeCount = strokeCount
            )
        )
        prefs.addBonusStars(5)
    }

    suspend fun deleteDrawing(id: Int) = dao.deleteDrawing(id)

    suspend fun updateChildName(name: String) = prefs.updateChildName(name)
    suspend fun updateAgeLevel(level: AgeLevel) = prefs.updateAgeLevel(level)
    suspend fun updateAvatar(index: Int) = prefs.updateAvatar(index)
    suspend fun updateDailyLimit(minutes: Int) = prefs.updateDailyLimit(minutes)
    suspend fun setSoundEffects(enabled: Boolean) = prefs.setSoundEffects(enabled)
    suspend fun setVoiceEnabled(enabled: Boolean) = prefs.setVoiceEnabled(enabled)
    suspend fun setSlowSpeech(slow: Boolean) = prefs.setSlowSpeech(slow)
    suspend fun toggleSubject(subjectId: SubjectId, enabled: Boolean) =
        prefs.toggleSubject(subjectId, enabled)
    suspend fun updateParentPin(newPin: String) = prefs.updateParentPin(newPin)

    suspend fun resetAllProgress() {
        dao.clearCompletedLessons()
        dao.clearQuizAttempts()
        dao.clearBadges()
        dao.clearDrawings()
        prefs.resetLearningStats()
    }
}
