package com.example.data.curriculum.expanded

import com.example.data.model.SubjectId

/**
 * Single fast offline entry point for ALL 12 Subjects:
 * 240 Topics/Chapters • 2,400+ Rich Lessons • 24,000+ Unique Practice & Quiz Questions!
 */
object ExpandedCurriculumProvider {

    fun topicsFor(subjectId: SubjectId): List<TopicDef> = when (subjectId) {
        SubjectId.MATHS -> MathsExpandedEngine.topics
        SubjectId.ENGLISH, SubjectId.HINDI, SubjectId.URDU, SubjectId.ARABIC ->
            LanguagesExpandedEngine.topicsFor(subjectId)
        else -> StemWorldExpandedEngine.topicsFor(subjectId)
    }

    fun lessonsFor(topic: TopicDef): List<ExpandedLesson> = when (topic.subjectId) {
        SubjectId.MATHS -> MathsExpandedEngine.lessonsFor(topic)
        SubjectId.ENGLISH, SubjectId.HINDI, SubjectId.URDU, SubjectId.ARABIC ->
            LanguagesExpandedEngine.lessonsFor(topic)
        else -> StemWorldExpandedEngine.lessonsFor(topic)
    }

    fun questionsForTopic(
        topic: TopicDef,
        count: Int = 10,
        seedOffset: Int = 0
    ): List<ExpandedQuestion> = when (topic.subjectId) {
        SubjectId.MATHS -> MathsExpandedEngine.questionsFor(topic, count, seedOffset)
        SubjectId.ENGLISH, SubjectId.HINDI, SubjectId.URDU, SubjectId.ARABIC ->
            LanguagesExpandedEngine.questionsFor(topic, count, seedOffset)
        else -> StemWorldExpandedEngine.questionsFor(topic, count, seedOffset)
    }

    fun practiceQuestionsForLesson(
        lesson: ExpandedLesson,
        count: Int = 10
    ): List<ExpandedQuestion> {
        val topic = topicsFor(lesson.subjectId).firstOrNull { it.id == lesson.topicId }
            ?: return emptyList()
        return questionsForTopic(topic, count = count, seedOffset = lesson.lessonNumber * 3)
    }

    fun totalTopicsCount(): Int = SubjectId.entries.sumOf { topicsFor(it).size }

    fun totalLessonsCount(subjectId: SubjectId): Int = topicsFor(subjectId).sumOf { it.lessonCount }
}
