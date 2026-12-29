package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AcademyDao {

    @Query("SELECT * FROM completed_lessons ORDER BY completedAt DESC")
    fun observeCompletedLessons(): Flow<List<CompletedLessonEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCompletedLesson(lesson: CompletedLessonEntity)

    @Query("SELECT * FROM quiz_attempts ORDER BY timestamp DESC LIMIT 100")
    fun observeQuizAttempts(): Flow<List<QuizAttemptEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizAttempt(attempt: QuizAttemptEntity)

    @Query("SELECT * FROM unlocked_badges ORDER BY unlockedAt DESC")
    fun observeUnlockedBadges(): Flow<List<UnlockedBadgeEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertBadge(badge: UnlockedBadgeEntity)

    @Query("SELECT * FROM saved_drawings ORDER BY savedAt DESC")
    fun observeSavedDrawings(): Flow<List<SavedDrawingEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSavedDrawing(drawing: SavedDrawingEntity)

    @Query("DELETE FROM saved_drawings WHERE id = :id")
    suspend fun deleteDrawing(id: Int)

    @Query("DELETE FROM completed_lessons")
    suspend fun clearCompletedLessons()

    @Query("DELETE FROM quiz_attempts")
    suspend fun clearQuizAttempts()

    @Query("DELETE FROM unlocked_badges")
    suspend fun clearBadges()

    @Query("DELETE FROM saved_drawings")
    suspend fun clearDrawings()
}
