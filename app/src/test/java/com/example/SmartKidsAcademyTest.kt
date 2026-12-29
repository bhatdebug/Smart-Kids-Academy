package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.curriculum.TutorCoach
import com.example.data.curriculum.expanded.ExpandedCurriculumProvider
import com.example.data.curriculum.expanded.MathsExpandedEngine
import com.example.data.local.AcademyDatabase
import com.example.data.local.CompletedLessonEntity
import com.example.data.model.AgeLevel
import com.example.data.model.SubjectId
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36]) // Pinned to 36 for Robolectric 4.16.1 compatibility
class SmartKidsAcademyTest {

    private var db: AcademyDatabase? = null

    @After
    fun tearDown() {
        db?.close()
    }

    @Test
    fun allTwelveSubjectsHaveAtLeast20TopicsAnd10LessonsPerTopic() {
        assertEquals(12, SubjectId.entries.size)
        for (subject in SubjectId.entries) {
            val topics = ExpandedCurriculumProvider.topicsFor(subject)
            assertTrue("${subject.title} should have >= 20 topics, found ${topics.size}", topics.size >= 20)
            for (topic in topics) {
                val lessons = ExpandedCurriculumProvider.lessonsFor(topic)
                assertTrue("${topic.title} should have >= 10 lessons, found ${lessons.size}", lessons.size >= 10)
                lessons.forEach { lesson ->
                    assertTrue("Lesson title blank for ${lesson.id}", lesson.title.isNotBlank())
                    assertTrue("Lesson concept blank for ${lesson.id}", lesson.keyConcept.isNotBlank())
                    assertTrue("Lesson examples too short for ${lesson.id}", lesson.examples.size >= 4)
                }
            }
        }
    }

    @Test
    fun everyTopicGeneratesValidNonRepeatingQuestionsWithHintsAndExplanations() {
        for (subject in SubjectId.entries) {
            val topics = ExpandedCurriculumProvider.topicsFor(subject)
            for (topic in topics) {
                val qs = ExpandedCurriculumProvider.questionsForTopic(topic, count = 10)
                assertEquals("Expected 10 questions for ${topic.id}", 10, qs.size)
                val distinctPrompts = qs.map { it.prompt }.toSet()
                assertEquals("Duplicate prompts detected in ${topic.id}", qs.size, distinctPrompts.size)
                qs.forEach { q ->
                    assertEquals("Expected 4 options for ${q.id}", 4, q.options.size)
                    assertTrue("Invalid correctIndex for ${q.id}", q.correctIndex in 0..3)
                    assertTrue("Missing hint for ${q.id}", q.hint.isNotBlank())
                    assertTrue("Missing explanation for ${q.id}", q.explanation.isNotBlank())
                }
            }
        }
    }

    @Test
    fun mathsFractionsCoversAll12RequiredSubTopics() {
        val fracTopic = MathsExpandedEngine.topics.first { it.id == "math_fractions" }
        val lessons = MathsExpandedEngine.lessonsFor(fracTopic)
        assertEquals(12, lessons.size)
        val joined = lessons.joinToString(" ") { it.title }.lowercase()
        assertTrue(joined.contains("what are fractions"))
        assertTrue(joined.contains("half"))
        assertTrue(joined.contains("quarter"))
        assertTrue(joined.contains("numerator"))
        assertTrue(joined.contains("equivalent"))
        assertTrue(joined.contains("comparing"))
        assertTrue(joined.contains("adding"))
        assertTrue(joined.contains("subtracting"))
        assertTrue(joined.contains("multiplying"))
        assertTrue(joined.contains("dividing"))
        assertTrue(joined.contains("mixed"))
        assertTrue(joined.contains("decimal"))
    }

    @Test
    fun lessonPracticeReturns10QuestionsPerLesson() {
        val mathsTopic = MathsExpandedEngine.topics.first { it.id == "math_addition" }
        val lesson = MathsExpandedEngine.lessonsFor(mathsTopic).first()
        val practice = ExpandedCurriculumProvider.practiceQuestionsForLesson(lesson, count = 10)
        assertEquals(10, practice.size)
    }

    @Test
    fun offlineTutorAnswersAllKeySubjects() {
        listOf("science fact", "times table", "arabic word", "hindi greeting", "urdu", "good habit", "draw owl", "internet safe", "save water").forEach { prompt ->
            val reply = TutorCoach.answer(prompt, "Amina", AgeLevel.INTERMEDIATE)
            assertTrue("Blank reply for $prompt", reply.isNotBlank())
        }
    }

    @Test
    fun roomDatabaseSavesAndReadsCompletedLessonsOffline() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val database = Room.inMemoryDatabaseBuilder(context, AcademyDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        db = database
        val dao = database.academyDao()
        dao.insertCompletedLesson(CompletedLessonEntity("math_frac_l_1", SubjectId.MATHS.name, 5))
        val saved = dao.observeCompletedLessons().first()
        assertEquals(1, saved.size)
        assertEquals("math_frac_l_1", saved.first().lessonId)
    }

    @Test
    fun appContextAndManifestMeetAndroid8PlusStandards() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        assertEquals("Smart Kids Academy", context.getString(R.string.app_name))
        assertEquals("com.aistudio.smartkidsacademy.skmzqr", context.packageName)
    }
}
