package com.example.data.curriculum.expanded

import com.example.data.model.AgeLevel
import com.example.data.model.SubjectId

/**
 * A full Topic/Chapter inside a Subject (minimum 20 topics per subject).
 */
data class TopicDef(
    val id: String,
    val subjectId: SubjectId,
    val order: Int,
    val title: String,
    val subtitle: String,
    val badgeSymbol: String,
    val ageLevel: AgeLevel,
    val lessonCount: Int = 10,
    val quizCount: Int = 10
)

/**
 * Rich multi-example Lesson inside a Topic (minimum 10 lessons per topic).
 */
data class ExpandedLesson(
    val id: String,
    val topicId: String,
    val subjectId: SubjectId,
    val lessonNumber: Int,
    val title: String,
    val ageLevel: AgeLevel,
    val symbol: String,
    val summary: String,
    val keyConcept: String,
    val examples: List<String>,
    val activityTip: String,
    val speakText: String,
    val speakLang: String = subjectId.languageTag,
    val isRtl: Boolean = subjectId.isRtl
)

/**
 * Interactive Practice or Test question with explicit hint and worked explanation.
 */
data class ExpandedQuestion(
    val id: String,
    val subjectId: SubjectId,
    val topicId: String,
    val prompt: String,
    val speakPrompt: String = prompt,
    val options: List<String>,
    val correctIndex: Int,
    val hint: String,
    val explanation: String,
    val ageLevel: AgeLevel,
    val symbolHint: String = "",
    val speakLang: String = subjectId.languageTag
)

enum class QuizMode(val label: String, val description: String) {
    PRACTICE("Practice Mode", "Hints, instant feedback & explanations"),
    TEST("Test Mode", "Score yourself & review answers at the end")
}

internal fun gcd(a: Int, b: Int): Int {
    var x = kotlin.math.abs(a)
    var y = kotlin.math.abs(b)
    while (y != 0) {
        val t = y
        y = x % y
        x = t
    }
    return if (x == 0) 1 else x
}

internal fun formatFrac(num: Int, den: Int): String {
    if (den == 0) return "0"
    val g = gcd(num, den)
    val n = num / g
    val d = den / g
    return if (d == 1) "$n" else "$n/$d"
}

internal fun makeNumericOptions(correct: Int, seed: Int, minVal: Int = 0): Pair<List<String>, Int> {
    val offsets = listOf(
        listOf(1, 2, -1),
        listOf(2, -2, 3),
        listOf(1, 3, 4),
        listOf(-1, 2, 5),
        listOf(3, 6, -3),
        listOf(10, -1, 2)
    )[kotlin.math.abs(seed) % 6]
    val set = linkedSetOf(correct)
    for (off in offsets) {
        val cand = correct + off
        if (cand >= minVal && cand != correct) set.add(cand)
        if (set.size == 4) break
    }
    var extra = 1
    while (set.size < 4) {
        val cand = correct + extra
        if (cand >= minVal) set.add(cand)
        extra++
    }
    val list = set.toList().sortedBy { ((it * 31 + seed * 17) and 0x7FFF) }
    return list.map { it.toString() } to list.indexOf(correct)
}

internal fun makeStringOptions(correct: String, distractors: List<String>, seed: Int): Pair<List<String>, Int> {
    val distinct = linkedSetOf<String>()
    distinct.add(correct)
    val filtered = distractors.filter { it.isNotBlank() && it != correct }.distinct()
    val start = if (filtered.isNotEmpty()) kotlin.math.abs(seed) % filtered.size else 0
    for (i in filtered.indices) {
        distinct.add(filtered[(start + i) % filtered.size])
        if (distinct.size == 4) break
    }
    var pad = 1
    while (distinct.size < 4) {
        distinct.add("Option ${pad++}")
    }
    val shuffled = distinct.toList().sortedBy { ((it.hashCode() * 13 + seed * 29) and 0x7FFF) }
    return shuffled to shuffled.indexOf(correct)
}
