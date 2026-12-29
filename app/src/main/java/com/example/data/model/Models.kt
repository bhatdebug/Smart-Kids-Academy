package com.example.data.model

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.*

enum class AgeLevel(
    val label: String,
    val ageRange: String,
    val description: String,
    val rank: Int
) {
    BEGINNER("Beginner", "Ages 3–5", "Letters, numbers, colors & songs", 1),
    INTERMEDIATE("Intermediate", "Ages 6–8", "Reading, tables, science & stories", 2),
    ADVANCED("Advanced", "Ages 9–12", "Grammar, fractions, world & logic", 3)
}

enum class SubjectId(
    val title: String,
    val shortTitle: String,
    val subtitle: String,
    val emoji: String,
    val languageTag: String,
    val isRtl: Boolean = false,
    val totalTargetLessons: Int = 8
) {
    ENGLISH("English", "English", "ABC, Phonics & Reading", "ABC", "en-US"),
    MATHS("Mathematics", "Maths", "Numbers, Tables & Puzzles", "123", "en-US"),
    SCIENCE("Science", "Science", "Space, Body & Nature", "SCI", "en-US"),
    GK("General Knowledge", "GK", "World, Flags & Facts", "GK", "en-US"),
    HINDI("Hindi", "Hindi", "स्वर, व्यंजन और शब्द", "अ", "hi-IN"),
    URDU("Urdu", "Urdu", "حروف، جوڑ اور الفاظ", "ا", "ur-PK", isRtl = true),
    ARABIC("Arabic", "Arabic", "الحروف والكلمات اليومية", "ع", "ar-SA", isRtl = true),
    COMPUTER("Computer Basics", "Computer", "Parts, Typing & Safety", "PC", "en-US"),
    EVS("Environmental Studies", "EVS", "Healthy Habits & Earth", "ECO", "en-US"),
    MORAL("Moral Stories", "Stories", "Kindness & Good Habits", "STR", "en-US"),
    HISTORY_GEO("History & Geography", "History", "Maps, Wonders & Past", "MAP", "en-US"),
    ART("Art & Drawing", "Art", "Colors, Draw & Paint", "ART", "en-US");

    fun accentColor(): Color = when (this) {
        ENGLISH -> AcademyBlue
        MATHS -> CoralOrange
        SCIENCE -> BerryPurple
        GK -> SkyTeal
        HINDI -> AmberWarm
        URDU -> MeadowGreen
        ARABIC -> CyanBright
        COMPUTER -> IndigoNight
        EVS -> LimeLeaf
        MORAL -> RosePink
        HISTORY_GEO -> CoralOrangeDark
        ART -> BerryPurple
    }

    fun containerColor(): Color = when (this) {
        ENGLISH -> AcademyBlueSoft
        MATHS -> CoralOrangeSoft
        SCIENCE -> BerryPurpleSoft
        GK -> SkyTealSoft
        HINDI -> AmberSoft
        URDU -> MeadowGreenSoft
        ARABIC -> CyanSoft
        COMPUTER -> IndigoSoft
        EVS -> LimeSoft
        MORAL -> RosePinkSoft
        HISTORY_GEO -> SunnyGoldSoft
        ART -> RosePinkSoft
    }
}

data class LessonItem(
    val id: String,
    val subjectId: SubjectId,
    val category: String,
    val ageLevel: AgeLevel,
    val primarySymbol: String,
    val title: String,
    val subtitle: String,
    val detailText: String,
    val speakText: String,
    val speakLang: String = subjectId.languageTag,
    val pronunciationHint: String = "",
    val exampleText: String = "",
    val joiningForms: String = "",
    val isRtl: Boolean = subjectId.isRtl
)

data class QuizQuestion(
    val id: String,
    val subjectId: SubjectId,
    val ageLevel: AgeLevel,
    val prompt: String,
    val speakPrompt: String = prompt,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val symbolHint: String = ""
)

data class MatchingPair(
    val id: String,
    val subjectId: SubjectId,
    val left: String,
    val right: String
)

data class SpellingWord(
    val word: String,
    val clue: String,
    val category: String,
    val ageLevel: AgeLevel
)

data class SentencePuzzle(
    val id: String,
    val subjectId: SubjectId,
    val prompt: String,
    val words: List<String>,
    val ageLevel: AgeLevel
)

data class MoralStory(
    val id: String,
    val title: String,
    val theme: String,
    val ageLevel: AgeLevel,
    val pages: List<String>,
    val moral: String,
    val goodHabitTip: String
)

data class BadgeDef(
    val id: String,
    val title: String,
    val description: String,
    val requirementText: String,
    val targetStars: Int = 0,
    val targetLessons: Int = 0,
    val targetQuizzes: Int = 0,
    val targetStreak: Int = 0,
    val targetDrawings: Int = 0
)

data class DrawingTemplate(
    val id: String,
    val title: String,
    val steps: List<String>,
    val difficulty: AgeLevel
)

enum class GameType(
    val title: String,
    val subtitle: String,
    val badge: String
) {
    QUIZ("Quiz Challenge", "Answer fun voice-guided questions", "All 12"),
    MATCHING("Matching Game", "Connect letters, words & facts", "Pairs"),
    MEMORY("Memory Flip", "Flip cards and find matching twins", "Brain"),
    SPELLING("Spelling Bee", "Tap letter tiles to build words", "Words"),
    MATH_PUZZLE("Maths Puzzle", "Quick sums & missing numbers", "Logic"),
    WORD_BUILDER("Sentence Builder", "Arrange words in the right order", "Build"),
    COLOR_FINDER("Color & Shape Pop", "Spot the right color or shape", "Visual"),
    DAILY_CHALLENGE("Daily Challenge", "Mix of 5 bonus-star questions", "+30 Stars")
}

data class ChildProfile(
    val name: String = "Little Explorer",
    val ageLevel: AgeLevel = AgeLevel.BEGINNER,
    val avatarIndex: Int = 0,
    val streakDays: Int = 1,
    val dailyLimitMinutes: Int = 45,
    val todayMinutesUsed: Int = 0,
    val soundEffectsEnabled: Boolean = true,
    val voiceEnabled: Boolean = true,
    val slowSpeech: Boolean = false,
    val enabledSubjects: Set<SubjectId> = SubjectId.entries.toSet(),
    val parentPin: String = "1234"
)

data class TutorMessage(
    val id: Long,
    val fromTutor: Boolean,
    val text: String,
    val speakLang: String = "en-US"
)
