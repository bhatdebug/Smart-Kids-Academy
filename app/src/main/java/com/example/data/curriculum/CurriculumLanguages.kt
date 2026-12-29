package com.example.data.curriculum

import com.example.data.model.AgeLevel
import com.example.data.model.LessonItem
import com.example.data.model.SubjectId

object CurriculumLanguages {

    val englishLessons: List<LessonItem> = buildList {
        val alphabet = listOf(
            Triple("A", "Apple", "ah as in apple"),
            Triple("B", "Ball", "buh as in ball"),
            Triple("C", "Cat", "kuh as in cat"),
            Triple("D", "Duck", "duh as in duck"),
            Triple("E", "Elephant", "eh as in elephant"),
            Triple("F", "Fish", "fff as in fish"),
            Triple("G", "Giraffe", "guh as in goat"),
            Triple("H", "Hat", "huh as in hat"),
            Triple("I", "Igloo", "ih as in igloo"),
            Triple("J", "Jellyfish", "juh as in jam"),
            Triple("K", "Kite", "kuh as in kite"),
            Triple("L", "Lion", "lll as in lion"),
            Triple("M", "Moon", "mmm as in moon"),
            Triple("N", "Nest", "nnn as in nest"),
            Triple("O", "Orange", "aw as in orange"),
            Triple("P", "Penguin", "puh as in pen"),
            Triple("Q", "Queen", "kwuh as in queen"),
            Triple("R", "Rainbow", "rrr as in rain"),
            Triple("S", "Sun", "sss as in sun"),
            Triple("T", "Tree", "tuh as in tree"),
            Triple("U", "Umbrella", "uh as in umbrella"),
            Triple("V", "Violin", "vvv as in van"),
            Triple("W", "Whale", "wuh as in water"),
            Triple("X", "Xylophone", "ks as in box"),
            Triple("Y", "Yo-yo", "yuh as in yellow"),
            Triple("Z", "Zebra", "zzz as in zebra")
        )
        alphabet.forEach { (letter, word, phonics) ->
            add(
                LessonItem(
                    id = "eng_alpha_$letter",
                    subjectId = SubjectId.ENGLISH,
                    category = "Alphabet A–Z",
                    ageLevel = AgeLevel.BEGINNER,
                    primarySymbol = "$letter ${letter.lowercase()}",
                    title = "$letter is for $word",
                    subtitle = "Phonics: $phonics",
                    detailText = "Capital letter $letter and small letter ${letter.lowercase()}. Say the sound slowly and clap once when you hear it!",
                    speakText = "$letter for $word. ${letter.lowercase()} says $phonics.",
                    pronunciationHint = phonics,
                    exampleText = "$word starts with $letter."
                )
            )
        }
        val dailyWords = listOf(
            Triple("Hello!", "Greeting", "Hello! How are you today?"),
            Triple("Please", "Polite Word", "May I have some water, please?"),
            Triple("Thank You", "Polite Word", "Thank you for helping me!"),
            Triple("Excuse Me", "Polite Word", "Excuse me, may I ask a question?"),
            Triple("Sorry", "Kind Word", "I am sorry, let us fix it together."),
            Triple("Friend", "Daily Word", "A good friend shares and smiles."),
            Triple("Morning", "Time Word", "Good morning! The sun is shining.")
        )
        dailyWords.forEachIndexed { idx, (word, kind, sentence) ->
            add(
                LessonItem(
                    id = "eng_daily_$idx",
                    subjectId = SubjectId.ENGLISH,
                    category = "Daily Words & Speaking",
                    ageLevel = AgeLevel.BEGINNER,
                    primarySymbol = word,
                    title = word,
                    subtitle = kind,
                    detailText = "Listen and repeat aloud twice to build clear English speaking confidence!",
                    speakText = "$word. $sentence",
                    exampleText = sentence
                )
            )
        }
        val grammar = listOf(
            Triple("Noun", "Naming Words", "A noun names a person, place, animal, or thing — like teacher, school, tiger, or book."),
            Triple("Verb", "Action Words", "A verb tells what someone does — like jump, read, sing, run, and paint."),
            Triple("Adjective", "Describing Words", "An adjective describes a noun — like sunny sky, happy owl, or tiny ant."),
            Triple("Pronoun", "Replacing Words", "Pronouns replace nouns — he, she, it, we, and they make sentences smoother."),
            Triple("Sentence", "Capital & Full Stop", "Every sentence starts with a capital letter and ends with a period, question mark, or exclamation mark."),
            Triple("Tenses", "Past, Present & Future", "I play today (present). I played yesterday (past). I will play tomorrow (future).")
        )
        grammar.forEachIndexed { idx, (term, sub, desc) ->
            add(
                LessonItem(
                    id = "eng_gram_$idx",
                    subjectId = SubjectId.ENGLISH,
                    category = "Grammar & Sentences",
                    ageLevel = if (idx < 3) AgeLevel.INTERMEDIATE else AgeLevel.ADVANCED,
                    primarySymbol = term.take(4).uppercase(),
                    title = term,
                    subtitle = sub,
                    detailText = desc,
                    speakText = "$term. $sub. $desc",
                    exampleText = when (term) {
                        "Noun" -> "The dog chased the red ball."
                        "Verb" -> "Birds fly high above the trees."
                        "Adjective" -> "She wore a bright yellow hat."
                        "Pronoun" -> "Maya smiled because she won!"
                        "Sentence" -> "The little owl reads every day."
                        else -> "Read -> Readed? No, read stays 'red' in the past!"
                    }
                )
            )
        }
    }

    val hindiLessons: List<LessonItem> = buildList {
        val swar = listOf(
            Triple("अ", "अनार (Anaar)", "Pomegranate — a"),
            Triple("आ", "आम (Aam)", "Mango — aa"),
            Triple("इ", "इमली (Imli)", "Tamarind — i"),
            Triple("ई", "ईख (Eekh)", "Sugarcane — ee"),
            Triple("उ", "उल्लू (Ullu)", "Owl — u"),
            Triple("ऊ", "ऊन (Oon)", "Wool — oo"),
            Triple("ऋ", "ऋषि (Rishi)", "Sage — ri"),
            Triple("ए", "एड़ी (Edi)", "Heel — e"),
            Triple("ऐ", "ऐनक (Ainak)", "Glasses — ai"),
            Triple("ओ", "ओखली (Okhli)", "Mortar — o"),
            Triple("औ", "औरत (Aurat)", "Woman — au"),
            Triple("अं", "अंगूर (Angoor)", "Grapes — am"),
            Triple("अः", "प्रातः (Pratah)", "Morning breath sound — ah")
        )
        swar.forEachIndexed { i, (glyph, word, meaning) ->
            add(
                LessonItem(
                    id = "hin_swar_$i",
                    subjectId = SubjectId.HINDI,
                    category = "स्वर (Vowels)",
                    ageLevel = AgeLevel.BEGINNER,
                    primarySymbol = glyph,
                    title = "$glyph से $word",
                    subtitle = meaning,
                    detailText = "Practice speaking the Hindi vowel '$glyph' clearly and trace its curve with your finger!",
                    speakText = word.substringBefore(" ("),
                    speakLang = "hi-IN",
                    pronunciationHint = meaning
                )
            )
        }
        val vyanjan = listOf(
            Triple("क", "कमल (Kamal)", "Lotus"),
            Triple("ख", "खरगोश (Khargosh)", "Rabbit"),
            Triple("ग", "गमला (Gamla)", "Flower pot"),
            Triple("घ", "घर (Ghar)", "House"),
            Triple("च", "चम्मच (Chammach)", "Spoon"),
            Triple("छ", "छतरी (Chhatri)", "Umbrella"),
            Triple("ज", "जहाज़ (Jahaaz)", "Ship"),
            Triple("ट", "टमाटर (Tamaatar)", "Tomato"),
            Triple("त", "तरबूज़ (Tarbooz)", "Watermelon"),
            Triple("न", "नल (Nal)", "Water tap"),
            Triple("प", "पतंग (Patang)", "Kite"),
            Triple("फ", "फल (Phal)", "Fruit"),
            Triple("ब", "बत्तख (Battakh)", "Duck"),
            Triple("म", "मछली (Machhli)", "Fish"),
            Triple("र", "रथ (Rath)", "Chariot"),
            Triple("स", "सूरज (Sooraj)", "Sun")
        )
        vyanjan.forEachIndexed { i, (glyph, word, eng) ->
            add(
                LessonItem(
                    id = "hin_vyan_$i",
                    subjectId = SubjectId.HINDI,
                    category = "व्यंजन (Consonants)",
                    ageLevel = AgeLevel.INTERMEDIATE,
                    primarySymbol = glyph,
                    title = "$glyph से $word",
                    subtitle = "Meaning: $eng",
                    detailText = "Listen and repeat the consonant '$glyph' with its example word.",
                    speakText = word.substringBefore(" ("),
                    speakLang = "hi-IN",
                    pronunciationHint = word.substringAfter("(").removeSuffix(")"),
                    exampleText = "$word means $eng in English."
                )
            )
        }
        val sentences = listOf(
            Triple("नमस्ते!", "Hello / Respectful greeting", "Namaste! Aap kaise hain?"),
            Triple("धन्यवाद", "Thank you", "Madad ke liye dhanyavaad!"),
            Triple("मेरा नाम...", "My name is...", "Mera naam Aarav hai."),
            Triple("मुझे पढ़ना पसंद है", "I like to read", "Mujhe padhna pasand hai.")
        )
        sentences.forEachIndexed { i, (hi, eng, roman) ->
            add(
                LessonItem(
                    id = "hin_sent_$i",
                    subjectId = SubjectId.HINDI,
                    category = "Daily Sentences",
                    ageLevel = AgeLevel.ADVANCED,
                    primarySymbol = "वाक्य",
                    title = hi,
                    subtitle = eng,
                    detailText = "Say aloud: $roman",
                    speakText = hi,
                    speakLang = "hi-IN",
                    pronunciationHint = roman
                )
            )
        }
    }

    val urduLessons: List<LessonItem> = buildList {
        val letters = listOf(
            Triple("ا", "Alif — انار", "Isolated: ا  |  End: ـا  |  Does not join left"),
            Triple("ب", "Be — بلی (Cat)", "Isolated: ب  •  Start: بـ  •  Middle: ـبـ  •  End: ـب"),
            Triple("پ", "Pe — پتنگ (Kite)", "Isolated: پ  •  Start: پـ  •  Middle: ـپـ  •  End: ـپ"),
            Triple("ت", "Te — تتلی (Butterfly)", "Isolated: ت  •  Start: تـ  •  Middle: ـتـ  •  End: ـت"),
            Triple("ج", "Jeem — جہاز (Ship)", "Isolated: ج  •  Start: جـ  •  Middle: ـجـ  •  End: ـج"),
            Triple("چ", "Che — چاند (Moon)", "Isolated: چ  •  Start: چـ  •  Middle: ـچـ  •  End: ـچ"),
            Triple("د", "Daal — درخت (Tree)", "Isolated: د  •  End: ـد  |  Non-connector"),
            Triple("ر", "Re — ریل (Train)", "Isolated: ر  •  End: ـر  |  Non-connector"),
            Triple("س", "Seen — سیب (Apple)", "Isolated: س  •  Start: سـ  •  Middle: ـسـ  •  End: ـس"),
            Triple("ش", "Sheen — شیر (Lion)", "Isolated: ش  •  Start: شـ  •  Middle: ـشـ  •  End: ـش"),
            Triple("ع", "Ain — عینک (Glasses)", "Isolated: ع  •  Start: عـ  •  Middle: ـعـ  •  End: ـع"),
            Triple("ق", "Qaaf — قلم (Pen)", "Isolated: ق  •  Start: قـ  •  Middle: ـقـ  •  End: ـق"),
            Triple("ک", "Kaaf — کتاب (Book)", "Isolated: ک  •  Start: کـ  •  Middle: ـکـ  •  End: ـک"),
            Triple("گ", "Gaaf — گلاب (Rose)", "Isolated: گ  •  Start: گـ  •  Middle: ـگـ  •  End: ـگ"),
            Triple("ل", "Laam — لیموں (Lemon)", "Isolated: ل  •  Start: لـ  •  Middle: ـلـ  •  End: ـل"),
            Triple("م", "Meem — مور (Peacock)", "Isolated: م  •  Start: مـ  •  Middle: ـمـ  •  End: ـم"),
            Triple("ن", "Noon — ندی (River)", "Isolated: ن  •  Start: نـ  •  Middle: ـنـ  •  End: ـن"),
            Triple("ہ", "He — ہاتھی (Elephant)", "Isolated: ہ  •  Start: ہـ  •  Middle: ـہـ  •  End: ـہ"),
            Triple("ی", "Chhoti Ye — یاد (Memory)", "Isolated: ی  •  Start: یـ  •  Middle: ـیـ  •  End: ـی")
        )
        letters.forEachIndexed { i, (glyph, title, joining) ->
            add(
                LessonItem(
                    id = "urdu_let_$i",
                    subjectId = SubjectId.URDU,
                    category = "حروف اور جوڑ (Alphabet & Joining)",
                    ageLevel = if (i < 8) AgeLevel.BEGINNER else AgeLevel.INTERMEDIATE,
                    primarySymbol = glyph,
                    title = title,
                    subtitle = "Tap Listen to hear pronunciation",
                    detailText = "Urdu is read from right to left. Study how this letter changes shape when joined into a word!",
                    speakText = glyph,
                    speakLang = "ur-PK",
                    joiningForms = joining,
                    isRtl = true
                )
            )
        }
        val phrases = listOf(
            Triple("السلام علیکم", "Peace be upon you (Hello)", "Assalamu Alaikum"),
            Triple("شکریہ", "Thank you", "Shukriya"),
            Triple("میرا اسکول اچھا ہے", "My school is good", "Mera school acha hai"),
            Triple("آؤ مل کر پڑھیں", "Let us read together", "Aao mil kar parhein")
        )
        phrases.forEachIndexed { i, (ur, eng, roman) ->
            add(
                LessonItem(
                    id = "urdu_phr_$i",
                    subjectId = SubjectId.URDU,
                    category = "Daily Sentences",
                    ageLevel = AgeLevel.ADVANCED,
                    primarySymbol = "جملہ",
                    title = ur,
                    subtitle = eng,
                    detailText = "Pronunciation: $roman",
                    speakText = ur,
                    speakLang = "ur-PK",
                    pronunciationHint = roman,
                    isRtl = true
                )
            )
        }
    }

    val arabicLessons: List<LessonItem> = buildList {
        val letters = listOf(
            Triple("ا", "Alif — أَسَد (Lion)", "Isolated: ا  •  End: ـا  |  Does not connect left"),
            Triple("ب", "Ba — بَيْت (House)", "Isolated: ب  •  Start: بـ  •  Middle: ـبـ  •  End: ـب"),
            Triple("ت", "Ta — تُفَّاح (Apple)", "Isolated: ت  •  Start: تـ  •  Middle: ـتـ  •  End: ـت"),
            Triple("ث", "Tha — ثَعْلَب (Fox)", "Isolated: ث  •  Start: ثـ  •  Middle: ـثـ  •  End: ـث"),
            Triple("ج", "Jeem — جَمَل (Camel)", "Isolated: ج  •  Start: جـ  •  Middle: ـجـ  •  End: ـج"),
            Triple("ح", "Ha — حَلِيب (Milk)", "Isolated: ح  •  Start: حـ  •  Middle: ـحـ  •  End: ـح"),
            Triple("د", "Dal — دُبّ (Bear)", "Isolated: د  •  End: ـد  |  Non-connector"),
            Triple("ر", "Ra — رُمَّان (Pomegranate)", "Isolated: ر  •  End: ـر  |  Non-connector"),
            Triple("س", "Seen — سَمَك (Fish)", "Isolated: س  •  Start: سـ  •  Middle: ـسـ  •  End: ـس"),
            Triple("ش", "Sheen — شَمْس (Sun)", "Isolated: ش  •  Start: شـ  •  Middle: ـشـ  •  End: ـش"),
            Triple("ص", "Sad — صَقْر (Falcon)", "Isolated: ص  •  Start: صـ  •  Middle: ـصـ  •  End: ـص"),
            Triple("ع", "Ain — عَيْن (Eye)", "Isolated: ع  •  Start: عـ  •  Middle: ـعـ  •  End: ـع"),
            Triple("ف", "Fa — فِيل (Elephant)", "Isolated: ف  •  Start: فـ  •  Middle: ـفـ  •  End: ـف"),
            Triple("ق", "Qaf — قَلَم (Pen)", "Isolated: ق  •  Start: قـ  •  Middle: ـقـ  •  End: ـق"),
            Triple("ك", "Kaf — كِتَاب (Book)", "Isolated: ك  •  Start: كـ  •  Middle: ـكـ  •  End: ـك"),
            Triple("ل", "Lam — لَيْمُون (Lemon)", "Isolated: ل  •  Start: لـ  •  Middle: ـلـ  •  End: ـل"),
            Triple("م", "Meem — مَاء (Water)", "Isolated: م  •  Start: مـ  •  Middle: ـمـ  •  End: ـم"),
            Triple("ن", "Noon — نَجْم (Star)", "Isolated: ن  •  Start: نـ  •  Middle: ـنـ  •  End: ـن"),
            Triple("ه", "Ha — هِلَال (Crescent)", "Isolated: ه  •  Start: هـ  •  Middle: ـهـ  •  End: ـه"),
            Triple("و", "Waw — وَرْدَة (Flower)", "Isolated: و  •  End: ـو  |  Non-connector"),
            Triple("ي", "Ya — يَد (Hand)", "Isolated: ي  •  Start: يـ  •  Middle: ـيـ  •  End: ـي")
        )
        letters.forEachIndexed { i, (glyph, title, joining) ->
            add(
                LessonItem(
                    id = "ara_let_$i",
                    subjectId = SubjectId.ARABIC,
                    category = "الحروف (Alif to Ya)",
                    ageLevel = if (i < 9) AgeLevel.BEGINNER else AgeLevel.INTERMEDIATE,
                    primarySymbol = glyph,
                    title = title,
                    subtitle = "Right-to-left Arabic script",
                    detailText = "Notice the dots and curves! Practice writing '$glyph' smoothly from right to left.",
                    speakText = glyph,
                    speakLang = "ar-SA",
                    joiningForms = joining,
                    isRtl = true
                )
            )
        }
        val nums = listOf(
            "١" to "Waahid (1)", "٢" to "Ithnaan (2)", "٣" to "Thalaatha (3)",
            "٤" to "Arba'a (4)", "٥" to "Khamsa (5)", "٦" to "Sitta (6)",
            "٧" to "Sab'a (7)", "٨" to "Thamaaniya (8)", "٩" to "Tis'a (9)", "١٠" to "Ashara (10)"
        )
        nums.forEachIndexed { i, (ar, label) ->
            add(
                LessonItem(
                    id = "ara_num_$i",
                    subjectId = SubjectId.ARABIC,
                    category = "Arabic Numbers ١–١٠",
                    ageLevel = AgeLevel.BEGINNER,
                    primarySymbol = ar,
                    title = label,
                    subtitle = "Number ${i + 1}",
                    detailText = "Count aloud in Arabic: $label",
                    speakText = label.substringBefore(" ("),
                    speakLang = "ar-SA",
                    isRtl = true
                )
            )
        }
        val daily = listOf(
            Triple("شُكْرًا", "Shukran — Thank you", "Use this polite word every day!"),
            Triple("مَرْحَبًا", "Marhaban — Welcome / Hello", "Greet friends with a warm smile."),
            Triple("مِنْ فَضْلِكَ", "Min fadlik — Please", "Magic word when asking nicely."),
            Triple("أَنَا أُحِبُّ القِرَاءَة", "Ana uhibbu al-qira'ah", "I love reading!")
        )
        daily.forEachIndexed { i, (ar, trans, note) ->
            add(
                LessonItem(
                    id = "ara_daily_$i",
                    subjectId = SubjectId.ARABIC,
                    category = "Daily Vocabulary & Phrases",
                    ageLevel = AgeLevel.ADVANCED,
                    primarySymbol = "عَرَبِي",
                    title = ar,
                    subtitle = trans,
                    detailText = note,
                    speakText = ar,
                    speakLang = "ar-SA",
                    isRtl = true
                )
            )
        }
    }
}
