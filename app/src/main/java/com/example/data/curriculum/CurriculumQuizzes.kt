package com.example.data.curriculum

import com.example.data.model.AgeLevel
import com.example.data.model.BadgeDef
import com.example.data.model.DrawingTemplate
import com.example.data.model.MatchingPair
import com.example.data.model.QuizQuestion
import com.example.data.model.SentencePuzzle
import com.example.data.model.SpellingWord
import com.example.data.model.SubjectId

object CurriculumQuizzes {

    val allQuizzes: List<QuizQuestion> = listOf(
        // ENGLISH
        QuizQuestion("q_eng_1", SubjectId.ENGLISH, AgeLevel.BEGINNER, "Which word starts with the letter B?", options = listOf("Apple", "Ball", "Cat", "Sun"), correctIndex = 1, explanation = "B is for Ball! Say buh-buh-ball.", symbolHint = "B b"),
        QuizQuestion("q_eng_2", SubjectId.ENGLISH, AgeLevel.BEGINNER, "What is the small letter for 'G'?", options = listOf("q", "d", "g", "p"), correctIndex = 2, explanation = "Capital G pairs with small g as in giraffe!", symbolHint = "G ?"),
        QuizQuestion("q_eng_3", SubjectId.ENGLISH, AgeLevel.INTERMEDIATE, "Which word is an action word (verb)?", options = listOf("Jump", "Blue", "Chair", "Happy"), correctIndex = 0, explanation = "'Jump' is something you do, so it is a verb!"),
        QuizQuestion("q_eng_4", SubjectId.ENGLISH, AgeLevel.INTERMEDIATE, "Choose the polite magic word when asking:", options = listOf("Later", "Please", "Stop", "Give"), correctIndex = 1, explanation = "Saying 'please' shows great manners!"),
        QuizQuestion("q_eng_5", SubjectId.ENGLISH, AgeLevel.ADVANCED, "Which word is an adjective?", options = listOf("Sparkling", "Run", "River", "Quickly"), correctIndex = 0, explanation = "'Sparkling' describes a noun like a star or stream."),
        // MATHS
        QuizQuestion("q_mat_1", SubjectId.MATHS, AgeLevel.BEGINNER, "What is 4 + 3?", options = listOf("6", "7", "8", "9"), correctIndex = 1, explanation = "Count 3 forward from 4: 5, 6, 7!", symbolHint = "4+3"),
        QuizQuestion("q_mat_2", SubjectId.MATHS, AgeLevel.BEGINNER, "How many sides does a triangle have?", options = listOf("2", "3", "4", "5"), correctIndex = 1, explanation = "Tri means three — a triangle has 3 sides!", symbolHint = "▲"),
        QuizQuestion("q_mat_3", SubjectId.MATHS, AgeLevel.INTERMEDIATE, "What is 7 × 6?", options = listOf("36", "40", "42", "48"), correctIndex = 2, explanation = "7 groups of 6 equals 42!", symbolHint = "7×6"),
        QuizQuestion("q_mat_4", SubjectId.MATHS, AgeLevel.INTERMEDIATE, "If the short hand is on 4 and long hand on 12, what time is it?", options = listOf("4:00", "12:04", "4:30", "6:00"), correctIndex = 0, explanation = "Long hand on 12 means O'Clock — 4:00!"),
        QuizQuestion("q_mat_5", SubjectId.MATHS, AgeLevel.ADVANCED, "What decimal equals ½ (one half)?", options = listOf("0.2", "0.25", "0.5", "0.75"), correctIndex = 2, explanation = "1 divided by 2 equals 0.5 or 50%!", symbolHint = "½"),
        // SCIENCE
        QuizQuestion("q_sci_1", SubjectId.SCIENCE, AgeLevel.BEGINNER, "Which body part helps us smell flowers?", options = listOf("Eyes", "Nose", "Ears", "Hands"), correctIndex = 1, explanation = "Our nose gives us our sense of smell!"),
        QuizQuestion("q_sci_2", SubjectId.SCIENCE, AgeLevel.INTERMEDIATE, "Which planet is famous for its icy rings?", options = listOf("Mars", "Venus", "Saturn", "Mercury"), correctIndex = 2, explanation = "Saturn has beautiful sparkling rings around it!"),
        QuizQuestion("q_sci_3", SubjectId.SCIENCE, AgeLevel.INTERMEDIATE, "What do green leaves need to make food?", options = listOf("Darkness", "Sunlight, water & air", "Rocks", "Sand"), correctIndex = 1, explanation = "Plants make food using sunlight, water, and air (photosynthesis)!"),
        QuizQuestion("q_sci_4", SubjectId.SCIENCE, AgeLevel.ADVANCED, "When water turns into vapor from the sun's heat, it is called:", options = listOf("Freezing", "Evaporation", "Melting", "Shadow"), correctIndex = 1, explanation = "Heat turns liquid water into vapor — evaporation!"),
        // GK
        QuizQuestion("q_gk_1", SubjectId.GK, AgeLevel.BEGINNER, "Which animal is called the King of the Jungle?", options = listOf("Rabbit", "Lion", "Giraffe", "Penguin"), correctIndex = 1, explanation = "The lion is famously called the King of the Jungle!"),
        QuizQuestion("q_gk_2", SubjectId.GK, AgeLevel.INTERMEDIATE, "What is the capital of Japan?", options = listOf("Paris", "Cairo", "Tokyo", "London"), correctIndex = 2, explanation = "Tokyo is the vibrant capital city of Japan!"),
        QuizQuestion("q_gk_3", SubjectId.GK, AgeLevel.INTERMEDIATE, "Where is the Taj Mahal located?", options = listOf("Egypt", "India", "China", "France"), correctIndex = 1, explanation = "The Taj Mahal stands proudly in Agra, India!"),
        QuizQuestion("q_gk_4", SubjectId.GK, AgeLevel.ADVANCED, "Who flew the first powered airplane?", options = listOf("Wright Brothers", "Isaac Newton", "Einstein", "Marco Polo"), correctIndex = 0, explanation = "Orville and Wilbur Wright flew the first airplane in 1903!"),
        // HINDI
        QuizQuestion("q_hin_1", SubjectId.HINDI, AgeLevel.BEGINNER, "'अ' से क्या शुरू होता है?", speakPrompt = "अ से कौन सा शब्द शुरू होता है?", options = listOf("अनार", "कमल", "घर", "सूरज"), correctIndex = 0, explanation = "अ से अनार (Pomegranate)!", symbolHint = "अ"),
        QuizQuestion("q_hin_2", SubjectId.HINDI, AgeLevel.INTERMEDIATE, "'क' से कौन सा शब्द बनता है?", options = listOf("मछली", "कमल", "आम", "फल"), correctIndex = 1, explanation = "क से कमल (Lotus)!", symbolHint = "क"),
        QuizQuestion("q_hin_3", SubjectId.HINDI, AgeLevel.ADVANCED, "हिंदी में 'धन्यवाद' का अर्थ क्या है?", options = listOf("Hello", "Thank You", "Sorry", "Goodbye"), correctIndex = 1, explanation = "धन्यवाद means Thank You!"),
        // URDU
        QuizQuestion("q_urd_1", SubjectId.URDU, AgeLevel.BEGINNER, "کون سا لفظ 'ب' سے شروع ہوتا ہے؟", options = listOf("سیب", "بلی", "چاند", "قلم"), correctIndex = 1, explanation = "ب سے بلی (Cat)!", symbolHint = "ب"),
        QuizQuestion("q_urd_2", SubjectId.URDU, AgeLevel.INTERMEDIATE, "Which direction is Urdu written and read?", options = listOf("Left to Right", "Right to Left", "Bottom to Top", "Diagonal"), correctIndex = 1, explanation = "Urdu is written gracefully from right to left!"),
        QuizQuestion("q_urd_3", SubjectId.URDU, AgeLevel.ADVANCED, "What does 'شکریہ' mean?", options = listOf("Welcome", "Thank You", "Please", "Good Night"), correctIndex = 1, explanation = "شکریہ (Shukriya) means Thank You!"),
        // ARABIC
        QuizQuestion("q_ara_1", SubjectId.ARABIC, AgeLevel.BEGINNER, "Which Arabic letter starts 'بَيْت' (House)?", options = listOf("ا", "ب", "م", "ن"), correctIndex = 1, explanation = "Ba (ب) is for Bayt (House)!", symbolHint = "ب"),
        QuizQuestion("q_ara_2", SubjectId.ARABIC, AgeLevel.BEGINNER, "What number is '٣'?", options = listOf("1", "2", "3", "5"), correctIndex = 2, explanation = "٣ is Thalaatha — the number 3!", symbolHint = "٣"),
        QuizQuestion("q_ara_3", SubjectId.ARABIC, AgeLevel.ADVANCED, "What does 'شُكْرًا' (Shukran) mean?", options = listOf("Thank You", "School", "Water", "Star"), correctIndex = 0, explanation = "Shukran means Thank You in Arabic!"),
        // COMPUTER
        QuizQuestion("q_cmp_1", SubjectId.COMPUTER, AgeLevel.BEGINNER, "Which part is called the 'brain' of the computer?", options = listOf("Mouse", "CPU", "Speaker", "Cable"), correctIndex = 1, explanation = "The CPU thinks and processes everything!"),
        QuizQuestion("q_cmp_2", SubjectId.COMPUTER, AgeLevel.INTERMEDIATE, "Which key adds a space between words?", options = listOf("Enter", "Spacebar", "Shift", "Escape"), correctIndex = 1, explanation = "The long Spacebar adds a clean space!"),
        QuizQuestion("q_cmp_3", SubjectId.COMPUTER, AgeLevel.ADVANCED, "What should you do if a stranger messages you online?", options = listOf("Share address", "Tell a parent immediately", "Send a photo", "Click links"), correctIndex = 1, explanation = "Always tell a parent or trusted teacher right away!"),
        // EVS
        QuizQuestion("q_evs_1", SubjectId.EVS, AgeLevel.BEGINNER, "Where should we throw empty wrappers?", options = listOf("On the road", "Inside the dustbin", "In a river", "Under the desk"), correctIndex = 1, explanation = "Using a dustbin keeps our surroundings clean and happy!"),
        QuizQuestion("q_evs_2", SubjectId.EVS, AgeLevel.INTERMEDIATE, "Which of these is one of the 3 R's?", options = listOf("Repeat", "Recycle", "Run", "Rest"), correctIndex = 1, explanation = "Reduce, Reuse, and Recycle protect our Earth!"),
        QuizQuestion("q_evs_3", SubjectId.EVS, AgeLevel.ADVANCED, "How can we save water while brushing teeth?", options = listOf("Keep tap wide open", "Turn off the tap while brushing", "Run the shower", "Splash it"), correctIndex = 1, explanation = "Turning off the tap saves liters of precious water every day!"),
        // MORAL
        QuizQuestion("q_mor_1", SubjectId.MORAL, AgeLevel.BEGINNER, "In the story, who helped free the mighty lion?", options = listOf("A bear", "A little mouse", "A tiger", "A fox"), correctIndex = 1, explanation = "The tiny grateful mouse chewed through the net!"),
        QuizQuestion("q_mor_2", SubjectId.MORAL, AgeLevel.INTERMEDIATE, "Why did the river spirit reward the woodcutter?", options = listOf("He ran fast", "He told the truth", "He sang loudly", "He hid"), correctIndex = 1, explanation = "Honesty always earns trust and rewards!"),
        // HISTORY & GEOGRAPHY
        QuizQuestion("q_hg_1", SubjectId.HISTORY_GEO, AgeLevel.BEGINNER, "Where does the sun rise every morning?", options = listOf("North", "South", "East", "West"), correctIndex = 2, explanation = "The sun rises in the East and sets in the West!"),
        QuizQuestion("q_hg_2", SubjectId.HISTORY_GEO, AgeLevel.INTERMEDIATE, "How many continents are on Earth?", options = listOf("5", "6", "7", "8"), correctIndex = 2, explanation = "There are 7 amazing continents on our planet!"),
        QuizQuestion("q_hg_3", SubjectId.HISTORY_GEO, AgeLevel.ADVANCED, "Which ocean is the largest on Earth?", options = listOf("Arctic", "Indian", "Atlantic", "Pacific"), correctIndex = 3, explanation = "The Pacific Ocean is the largest and deepest ocean!"),
        // ART
        QuizQuestion("q_art_1", SubjectId.ART, AgeLevel.BEGINNER, "What color do you get when you mix Red and Yellow?", options = listOf("Green", "Purple", "Orange", "Brown"), correctIndex = 2, explanation = "Red + Yellow = bright sunny Orange!"),
        QuizQuestion("q_art_2", SubjectId.ART, AgeLevel.INTERMEDIATE, "How many colors are in a rainbow?", options = listOf("5", "6", "7", "9"), correctIndex = 2, explanation = "A rainbow has 7 glowing colors: VIBGYOR!"),
        QuizQuestion("q_art_3", SubjectId.ART, AgeLevel.ADVANCED, "Which group holds cool, calm colors?", options = listOf("Red & Orange", "Blue, Green & Purple", "Yellow & Red", "Pink & Gold"), correctIndex = 1, explanation = "Blue, green, and purple feel calm like water and twilight!")
    )

    val matchingPairs: List<MatchingPair> = listOf(
        MatchingPair("m1", SubjectId.ENGLISH, "A", "Apple"),
        MatchingPair("m2", SubjectId.ENGLISH, "M", "Moon"),
        MatchingPair("m3", SubjectId.ENGLISH, "S", "Sun"),
        MatchingPair("m4", SubjectId.ENGLISH, "Z", "Zebra"),
        MatchingPair("m5", SubjectId.MATHS, "3 × 4", "12"),
        MatchingPair("m6", SubjectId.MATHS, "5 + 6", "11"),
        MatchingPair("m7", SubjectId.MATHS, "½", "0.5"),
        MatchingPair("m8", SubjectId.MATHS, "Triangle", "3 sides"),
        MatchingPair("m9", SubjectId.HINDI, "अ", "अनार"),
        MatchingPair("m10", SubjectId.HINDI, "क", "कमल"),
        MatchingPair("m11", SubjectId.HINDI, "स", "सूरज"),
        MatchingPair("m12", SubjectId.HINDI, "म", "मछली"),
        MatchingPair("m13", SubjectId.URDU, "ب", "بلی"),
        MatchingPair("m14", SubjectId.URDU, "چ", "چاند"),
        MatchingPair("m15", SubjectId.URDU, "ش", "شیر"),
        MatchingPair("m16", SubjectId.URDU, "ق", "قلم"),
        MatchingPair("m17", SubjectId.ARABIC, "ا", "أَسَد"),
        MatchingPair("m18", SubjectId.ARABIC, "ب", "بَيْت"),
        MatchingPair("m19", SubjectId.ARABIC, "ش", "شَمْس"),
        MatchingPair("m20", SubjectId.ARABIC, "ن", "نَجْم"),
        MatchingPair("m21", SubjectId.GK, "India", "New Delhi"),
        MatchingPair("m22", SubjectId.GK, "France", "Paris"),
        MatchingPair("m23", SubjectId.GK, "Japan", "Tokyo"),
        MatchingPair("m24", SubjectId.GK, "Egypt", "Cairo")
    )

    val spellingWords: List<SpellingWord> = listOf(
        SpellingWord("CAT", "A cute furry pet that says meow", "Animals", AgeLevel.BEGINNER),
        SpellingWord("SUN", "Bright star that warms our day", "Space", AgeLevel.BEGINNER),
        SpellingWord("BOOK", "Pages filled with fun stories", "School", AgeLevel.BEGINNER),
        SpellingWord("APPLE", "Crunchy red or green fruit", "Food", AgeLevel.BEGINNER),
        SpellingWord("PLANET", "A big round world orbiting the Sun", "Science", AgeLevel.INTERMEDIATE),
        SpellingWord("RAINBOW", "Seven colorful arcs after rain", "Nature", AgeLevel.INTERMEDIATE),
        SpellingWord("FRIEND", "Someone you laugh and play with", "Values", AgeLevel.INTERMEDIATE),
        SpellingWord("SCIENCE", "Exploring how our world works", "Subject", AgeLevel.ADVANCED),
        SpellingWord("RECYCLE", "Turning old paper into new things", "Earth", AgeLevel.ADVANCED),
        SpellingWord("COMPASS", "Tool showing North, South, East, West", "Geography", AgeLevel.ADVANCED)
    )

    val sentencePuzzles: List<SentencePuzzle> = listOf(
        SentencePuzzle("sp1", SubjectId.ENGLISH, "Build a cheerful morning greeting:", listOf("The", "sun", "shines", "brightly"), AgeLevel.BEGINNER),
        SentencePuzzle("sp2", SubjectId.MORAL, "Build a golden kindness rule:", listOf("Kind", "words", "make", "hearts", "happy"), AgeLevel.INTERMEDIATE),
        SentencePuzzle("sp3", SubjectId.EVS, "Build an Earth care promise:", listOf("We", "save", "water", "every", "day"), AgeLevel.INTERMEDIATE),
        SentencePuzzle("sp4", SubjectId.SCIENCE, "Build a space fact:", listOf("Earth", "orbits", "around", "the", "Sun"), AgeLevel.ADVANCED)
    )

    val memorySymbols: List<String> = listOf("STAR", "SUN", "MOON", "BOOK", "TREE", "FISH", "KITE", "BALL")

    val badges: List<BadgeDef> = listOf(
        BadgeDef("first_step", "First Spark", "Complete your very first lesson", "1 Lesson", targetLessons = 1),
        BadgeDef("curious_mind", "Curious Mind", "Complete 5 fun lessons", "5 Lessons", targetLessons = 5),
        BadgeDef("quiz_whiz", "Quiz Whiz", "Finish 3 quizzes or games", "3 Games", targetQuizzes = 3),
        BadgeDef("star_collector", "Star Collector", "Earn 50 gleaming stars", "50 Stars", targetStars = 50),
        BadgeDef("super_scholar", "Super Scholar", "Earn 150 gleaming stars", "150 Stars", targetStars = 150),
        BadgeDef("streak_hero", "Daily Hero", "Reach a 3-day learning streak", "3-Day Streak", targetStreak = 3),
        BadgeDef("little_artist", "Little Artist", "Save a drawing in Art Studio", "1 Drawing", targetDrawings = 1),
        BadgeDef("master_reader", "Master Explorer", "Complete 15 lessons across subjects", "15 Lessons", targetLessons = 15)
    )

    val drawingTemplates: List<DrawingTemplate> = listOf(
        DrawingTemplate(
            id = "sun",
            title = "Happy Sun",
            difficulty = AgeLevel.BEGINNER,
            steps = listOf("1. Draw a big circle in the center.", "2. Add bright triangles or lines for rays.", "3. Give it a warm smile and rosy cheeks!")
        ),
        DrawingTemplate(
            id = "house",
            title = "Cozy House",
            difficulty = AgeLevel.BEGINNER,
            steps = listOf("1. Sketch a wide square wall.", "2. Put a big triangle roof on top.", "3. Add a door, tiny window, and chimney!")
        ),
        DrawingTemplate(
            id = "rocket",
            title = "Space Rocket",
            difficulty = AgeLevel.INTERMEDIATE,
            steps = listOf("1. Draw a tall oval rocket body.", "2. Add a pointy nose cone & side fins.", "3. Paint bright flames zooming below!")
        ),
        DrawingTemplate(
            id = "flower",
            title = "Sunny Flower",
            difficulty = AgeLevel.BEGINNER,
            steps = listOf("1. Make a round golden center.", "2. Loop soft petals all around it.", "3. Draw a green stem and two leaves!")
        ),
        DrawingTemplate(
            id = "fish",
            title = "Happy Fish",
            difficulty = AgeLevel.INTERMEDIATE,
            steps = listOf("1. Draw a plump oval body.", "2. Attach a triangle tail fin.", "3. Add a smiling mouth and shiny bubbles!")
        ),
        DrawingTemplate(
            id = "free",
            title = "Free Canvas",
            difficulty = AgeLevel.ADVANCED,
            steps = listOf("Imagine anything! Space castles, rainbows, cute owls, or your favorite animal!")
        )
    )

    fun quizzesFor(subjectId: SubjectId? = null, ageLevel: AgeLevel? = null): List<QuizQuestion> {
        val bySubj = if (subjectId == null) allQuizzes else allQuizzes.filter { it.subjectId == subjectId }
        val byAge = if (ageLevel == null) bySubj else bySubj.filter { it.ageLevel.rank <= ageLevel.rank }
        return if (byAge.size >= 3) byAge else bySubj.ifEmpty { allQuizzes }
    }
}
