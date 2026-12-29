package com.example.data.curriculum.expanded

import com.example.data.model.AgeLevel
import com.example.data.model.SubjectId

private data class LangEntry(
    val symbol: String,
    val title: String,
    val meaning: String,
    val detail: String,
    val speak: String = symbol
)

/**
 * Complete 20-chapter engines for English, Hindi, Urdu, and Arabic.
 * Covers Alphabet, Phonics/Joining, Vocabulary, Reading, Writing, Grammar,
 * Sentence Formation, Pronunciation Audio, and Daily Conversations.
 */
object LanguagesExpandedEngine {

    val englishTopics: List<TopicDef> = listOf(
        "Alphabet A–M" to "Capital, small & phonics sounds A to M",
        "Alphabet N–Z" to "Capital, small & phonics sounds N to Z",
        "Vowels & Consonants" to "Short & long A, E, I, O, U rules",
        "Phonics Blending" to "CVC words, digraphs (sh, ch, th) & rhymes",
        "Sight Words" to "High-frequency words for smooth reading",
        "Animals & Nature Vocab" to "Build descriptive nature word banks",
        "Family, Home & School" to "Everyday nouns around your world",
        "Fruits, Food & Colors" to "Tasty words and bright color phrases",
        "Action Words (Verbs)" to "Run, read, paint, think & build verbs",
        "Naming Words (Nouns)" to "Common, proper, singular & plural nouns",
        "Describing Words (Adjectives)" to "Sizes, feelings, textures & colors",
        "Pronouns" to "He, she, it, we, they, mine & yours",
        "Prepositions" to "In, on, under, beside, between & behind",
        "Tenses (Past, Present, Future)" to "Talking about yesterday, today & tomorrow",
        "Synonyms & Antonyms" to "Same meanings and clever opposites",
        "Spelling Patterns" to "Silent letters, doubles & tricky endings",
        "Sentence Formation" to "Capital letters, subjects & punctuation",
        "Reading Comprehension" to "Short lively passages with understanding checks",
        "Writing & Tracing Practice" to "Handwriting strokes, prompts & mini paragraphs",
        "Speaking & Daily English" to "Polite greetings, questions & roleplay phrases"
    ).mapIndexed { i, (t, s) ->
        TopicDef("eng_t_${i + 1}", SubjectId.ENGLISH, i + 1, t, s, listOf("Aa", "Zz", "AE", "SH", "IN", "PET", "HOM", "RED", "RUN", "BOX", "FUN", "SHE", "ON", "WAS", "BIG", "SP", "A.", "RD", "WR", "HI")[i], if (i < 6) AgeLevel.BEGINNER else if (i < 14) AgeLevel.INTERMEDIATE else AgeLevel.ADVANCED)
    }

    val hindiTopics: List<TopicDef> = listOf(
        "स्वर (Swar) — अ से अः" to "All Hindi vowels with sound examples",
        "व्यंजन क–ञ (Consonants 1)" to "Ka, Kha, Ga, Gha & Chaa group",
        "व्यंजन ट–न (Consonants 2)" to "Retroflex & dental consonant sounds",
        "व्यंजन प–ज्ञ (Consonants 3)" to "Pa to Gya with word pairings",
        "मात्राएँ (Matra Signs)" to "How vowel signs change consonant sounds",
        "दो अक्षर वाले शब्द" to "Simple 2-letter Hindi reading words",
        "तीन अक्षर वाले शब्द" to "3-letter words like कमल and शहर",
        "चार अक्षर वाले शब्द" to "Building longer phonetic Hindi words",
        "फलों और सब्ज़ियों के नाम" to "Fruits & vegetables vocabulary",
        "जानवरों और पक्षियों के नाम" to "Animals & birds in Hindi",
        "रंगों और आकारों के नाम" to "Colors and shapes with audio",
        "संख्याएँ (1–100 गिनती)" to "Hindi number names and counting",
        "परिवार और रिश्ते" to "Family members & respectful terms",
        "दैनिक वस्तुएँ (Daily Objects)" to "Things at home and school",
        "विलोम शब्द (Opposites)" to "Antonyms for stronger vocabulary",
        "पर्यायवाची (Synonyms)" to "Different words with same meaning",
        "संज्ञा और सर्वनाम" to "Nouns & pronouns in simple Hindi",
        "क्रिया (Action Words)" to "Doing words & sentence usage",
        "पठन और लेखन अभ्यास" to "Short reading & writing exercises",
        "दैनिक वाक्य (Daily Sentences)" to "Polite greetings & spoken Hindi"
    ).mapIndexed { i, (t, s) ->
        TopicDef("hin_t_${i + 1}", SubjectId.HINDI, i + 1, t, s, listOf("अ", "क", "ट", "प", "ा", "घ", "क", "श", "आ", "श", "ल", "१", "म", "क", "↕", "=", "सं", "क्र", "प", "न")[i], if (i < 6) AgeLevel.BEGINNER else if (i < 14) AgeLevel.INTERMEDIATE else AgeLevel.ADVANCED)
    }

    val urduTopics: List<TopicDef> = listOf(
        "حروف تہجی ا–خ" to "Alif to Khe recognition & sounds",
        "حروف تہجی د–ض" to "Daal to Zuaad with non-connectors",
        "حروف تہجی ط–م" to "Toey to Meem strokes & dots",
        "حروف تہجی ن–ے" to "Noon to Badi Ye completion",
        "حروف کا جوڑ (Letter Joining)" to "Start, middle & end connected shapes",
        "زبر، زیر، پیش (Harakat)" to "Short vowel marks for clear reading",
        "دو حرفی الفاظ" to "Easy two-letter joined Urdu words",
        "تین اور چار حرفی الفاظ" to "Building fluent multi-letter words",
        "پھل اور سبزیاں" to "Fruits & vegetables in Urdu",
        "جانور اور پرندے" to "Animals & birds vocabulary",
        "رنگوں اور شکلوں کے نام" to "Colors & shapes in Urdu",
        "اردو گنتی (1–50)" to "Numbers & counting aloud",
        "خاندان اور رشتے" to "Respectful family words",
        "گھر اور اسکول کی چیزیں" to "Daily classroom & home nouns",
        "متضاد الفاظ (Opposites)" to "Antonyms for clear expression",
        "مترادف الفاظ (Synonyms)" to "Matching similar meaning words",
        "اسم اور فعل (Grammar)" to "Naming words & doing words basics",
        "پڑھنے کی مشق (Reading)" to "Short stories & lines with audio",
        "لکھنے کی مشق (Writing)" to "Right-to-left neat stroke tips",
        "روزمرہ جملے (Daily Sentences)" to "Polite greetings & spoken Urdu"
    ).mapIndexed { i, (t, s) ->
        TopicDef("urd_t_${i + 1}", SubjectId.URDU, i + 1, t, s, listOf("ا", "د", "ط", "ن", "ـبـ", "َُ", "اب", "چا", "سی", "شی", "لا", "۱", "ام", "قلم", "↕", "=", "اسم", "پ", "ل", "س")[i], if (i < 6) AgeLevel.BEGINNER else if (i < 14) AgeLevel.INTERMEDIATE else AgeLevel.ADVANCED)
    }

    val arabicTopics: List<TopicDef> = listOf(
        "Arabic Letters Alif–Dha" to "First 10 letters with dots & curves",
        "Arabic Letters Ra–Kaf" to "Connecting shapes & crisp sounds",
        "Arabic Letters Lam–Ya" to "Completing the 28-letter Arabic alphabet",
        "Letter Joining Forms" to "Isolated, initial, medial & final forms",
        "Short Vowels (Fatha, Kasra, Damma)" to "Harakat pronunciation mastery",
        "Long Vowels (Alif, Waw, Ya)" to "Stretching sounds smoothly",
        "Arabic Numbers (١–٢٠)" to "Counting and reading Eastern Arabic digits",
        "Colors (الأَلْوَان)" to "Primary & bright colors in Arabic",
        "Family (الأُسْرَة)" to "Mother, father, sister & brother words",
        "Animals & Birds" to "Lions, camels, fish & birds in Arabic",
        "Fruits & Food" to "Everyday meal and fruit vocabulary",
        "Days of the Week" to "Sunday to Saturday with pronunciation",
        "Body Parts" to "Eyes, hands, ears, nose & head",
        "Classroom & Home" to "Book, pen, desk, house & door",
        "Pronouns (أَنَا، أَنْتَ، هُوَ)" to "Simple Arabic grammar building blocks",
        "Opposites (الأَضْدَاد)" to "Big/small, hot/cold, fast/slow",
        "Daily Greetings & Manners" to "Marhaban, Shukran & polite phrases",
        "Simple Sentences" to "Combining nouns & adjectives in order",
        "Reading Practice" to "Vocalized short Arabic sentences",
        "Writing Practice (RTL)" to "Right-to-left curved stroke guidance"
    ).mapIndexed { i, (t, s) ->
        TopicDef("ara_t_${i + 1}", SubjectId.ARABIC, i + 1, t, s, listOf("ا", "ر", "ل", "ـبـ", "َ", "و", "١٢", "ل", "أ", "ج", "ت", "ي", "ع", "ك", "هُ", "↕", "ش", "ج", "ق", "خ")[i], if (i < 6) AgeLevel.BEGINNER else if (i < 14) AgeLevel.INTERMEDIATE else AgeLevel.ADVANCED)
    }

    private val englishBank = listOf(
        LangEntry("A a", "Apple & Ant", "Short 'a' /æ/", "A is the first vowel. Say 'ah' like apple, ant, arrow, and astronaut."),
        LangEntry("B b", "Ball & Butterfly", "Consonant /b/", "Press lips lightly and pop for B: ball, book, banana, bear."),
        LangEntry("C c", "Cat & Cloud", "Hard /k/ & soft /s/", "C says /k/ in cat and cup, and /s/ before e, i, y like city."),
        LangEntry("D d", "Duck & Dolphin", "Consonant /d/", "Touch tongue behind top teeth: duck, door, drum, daisy."),
        LangEntry("E e", "Elephant & Egg", "Short 'e' /ɛ/", "Say 'eh' as in egg, elephant, elf, and envelope."),
        LangEntry("F f", "Fish & Forest", "Consonant /f/", "Gentle breath over lower lip: fish, flower, frog, friend."),
        LangEntry("G g", "Giraffe & Garden", "Hard /g/ & soft /dʒ/", "Garden has hard /g/, giraffe has soft /j/ sound!"),
        LangEntry("H h", "Hat & Honey", "Breathy /h/", "Soft sigh sound: hat, happy, hill, heart."),
        LangEntry("I i", "Igloo & Insect", "Short 'i' /ɪ/", "Quick smiling sound: igloo, ink, island, insect."),
        LangEntry("J j", "Jellyfish & Joy", "Consonant /dʒ/", "Cheerful bounce: jump, jar, jacket, jungle."),
        LangEntry("K k", "Kite & Koala", "Consonant /k/", "Crisp sound: kite, king, key, kitchen."),
        LangEntry("L l", "Lion & Lantern", "Liquid /l/", "Lift tongue tip up: lion, leaf, lamp, lemon."),
        LangEntry("M m", "Moon & Mango", "Humming /m/", "Lips closed humming: moon, milk, mountain, music."),
        LangEntry("N n", "Nest & Notebook", "Nasal /n/", "Say nest, night, nine, and nature clearly."),
        LangEntry("O o", "Orange & Owl", "Short 'o' /ɒ/", "Open round mouth: owl, octopus, orange, ocean."),
        LangEntry("P p", "Penguin & Planet", "Popping /p/", "Soft puff of air: pen, pear, planet, panda."),
        LangEntry("Q q", "Queen & Quilt", "Digraph /kw/", "Q almost always teams up with U: queen, quick, quiet!"),
        LangEntry("R r", "Rainbow & River", "Rolling /r/", "Rainbow, rocket, rabbit, and reading shine with R."),
        LangEntry("S s", "Sun & Star", "Hissing /s/", "Sun, smile, school, sea, and singing start with S."),
        LangEntry("T t", "Tree & Tiger", "Crisp /t/", "Tree, table, train, and telescope begin with T."),
        LangEntry("U u", "Umbrella & Up", "Short 'u' /ʌ/", "Umbrella, uncle, under, and up carry short U."),
        LangEntry("V v", "Violin & Volcano", "Buzzing /v/", "Feel teeth vibrate on lower lip: van, voice, violin."),
        LangEntry("W w", "Whale & Window", "Rounded /w/", "Whale, water, wind, and wonder use W."),
        LangEntry("X x", "Xylophone & Box", "Sound /ks/", "Sounds like /ks/ in box, fox, six, and /z/ in xylophone!"),
        LangEntry("Y y", "Yellow & Yo-yo", "Glide /j/", "Yellow, yak, year, and yogurt begin with Y."),
        LangEntry("Z z", "Zebra & Zero", "Zipping /z/", "Zebra, zip, zoo, and zero buzz happily!"),
        LangEntry("Noun", "Person, Place, Thing", "Naming word", "Examples: teacher, park, eagle, pencil, kindness."),
        LangEntry("Verb", "Action Word", "Doing word", "Examples: run, read, paint, smile, discover."),
        LangEntry("Adjective", "Describing Word", "Adds color & detail", "Examples: bright, cozy, gentle, tall, sparkly."),
        LangEntry("Pronoun", "Replaces a Noun", "Short helper word", "Examples: he, she, it, we, they, us, them."),
        LangEntry("Synonym", "Happy = Joyful", "Same meaning", "Big = large, fast = quick, smart = clever, tiny = small."),
        LangEntry("Antonym", "Hot ↔ Cold", "Opposite meaning", "Up ↔ down, day ↔ night, open ↔ close, loud ↔ quiet."),
        LangEntry("Tenses", "Play / Played / Will play", "Time in verbs", "Present happens now, Past already happened, Future comes next!"),
        LangEntry("Preposition", "In, On, Under", "Position word", "The book is ON the desk. The cat sleeps UNDER the chair.")
    )

    private val hindiBank = listOf(
        LangEntry("अ", "अ से अनार", "Pomegranate (a)", "Vowel 'अ' has a short 'a' sound as in अनार, अगर, अदरक.", "अनार"),
        LangEntry("आ", "आ से आम", "Mango (aa)", "Long vowel 'आ' adds the matra (ा): आम, आकाश, आग.", "आम"),
        LangEntry("इ", "इ से इमली", "Tamarind (i)", "Short 'इ' uses matra (ि) before the letter: दिन, किताब.", "इमली"),
        LangEntry("ई", "ई से ईख", "Sugarcane (ee)", "Long 'ई' uses matra (ी) after the letter: मीठा, नदी.", "ईख"),
        LangEntry("उ", "उ से उल्लू", "Owl (u)", "Short 'उ' uses matra (ु) underneath: गुलाब, खुश.", "उल्लू"),
        LangEntry("ऊ", "ऊ से ऊन", "Wool (oo)", "Long 'ऊ' uses matra (ू) underneath: सूरज, फूल.", "ऊन"),
        LangEntry("ए", "ए से एड़ी", "Heel (e)", "Vowel 'ए' uses one horn matra (े): केला, पेड़.", "एड़ी"),
        LangEntry("ऐ", "ऐ से ऐनक", "Spectacles (ai)", "Vowel 'ऐ' uses two horn matras (ै): बैल, मैना.", "ऐनक"),
        LangEntry("ओ", "ओ से ओखली", "Mortar (o)", "Vowel 'ओ' adds (ो): मोर, तोता, रोटी.", "ओखली"),
        LangEntry("औ", "औ से औरत", "Woman (au)", "Vowel 'औ' adds (ौ): पौधा, नौका, कौशल.", "औरत"),
        LangEntry("क", "क से कमल", "Lotus", "First consonant! Words: कमल, किताब, कला, कबूतर.", "कमल"),
        LangEntry("ख", "ख से खरगोश", "Rabbit", "Breathy 'kha': खरगोश, खेल, खाना, खुशी.", "खरगोश"),
        LangEntry("ग", "ग से गमला", "Flower pot", "Words: गमला, गाय, गाजर, गली.", "गमला"),
        LangEntry("घ", "घ से घर", "House", "Words: घर, घड़ी, घोड़ा, घास.", "घर"),
        LangEntry("च", "च से चम्मच", "Spoon", "Words: चम्मच, चाँद, चिड़िया, चाय.", "चम्मच"),
        LangEntry("छ", "छ से छतरी", "Umbrella", "Words: छतरी, छत, छोटा, छाया.", "छतरी"),
        LangEntry("ज", "ज से जहाज़", "Ship", "Words: जहाज़, जल, जंगल, जीवन.", "जहाज़"),
        LangEntry("ट", "ट से टमाटर", "Tomato", "Words: टमाटर, टोपी, टहनी, टब.", "टमाटर"),
        LangEntry("त", "त से तरबूज़", "Watermelon", "Words: तरबूज़, तारा, तोता, तालाब.", "तरबूज़"),
        LangEntry("न", "न से नल", "Tap", "Words: नल, नदी, नाव, नीला.", "नल"),
        LangEntry("प", "प से पतंग", "Kite", "Words: पतंग, पानी, पेड़, पुस्तक.", "पतंग"),
        LangEntry("फ", "फ से फल", "Fruit", "Words: फल, फूल, फसल, फुहारा.", "फल"),
        LangEntry("ब", "ब से बत्तख", "Duck", "Words: बत्तख, बस, बादल, बाग़.", "बत्तख"),
        LangEntry("म", "म से मछली", "Fish", "Words: मछली, मोर, माता, मित्र.", "मछली"),
        LangEntry("र", "र से रथ", "Chariot", "Words: रथ, रंग, रोटी, रास्ता.", "रथ"),
        LangEntry("स", "स से सूरज", "Sun", "Words: सूरज, सेब, समय, स्कूल.", "सूरज"),
        LangEntry("नमस्ते", "Hello / Greeting", "Respectful hello", "Use नमस्ते with parents, teachers, and elders every morning.", "नमस्ते"),
        LangEntry("धन्यवाद", "Thank You", "Polite word", "Always say धन्यवाद when someone helps or shares!", "धन्यवाद"),
        LangEntry("एक–दस", "1 to 10 Counting", "Numbers", "एक(1) दो(2) तीन(3) चार(4) पाँच(5) छह(6) सात(7) आठ(8) नौ(9) दस(10).", "एक दो तीन चार पाँच"),
        LangEntry("विलोम", "दिन ↔ रात", "Day ↔ Night", "अच्छा↔बुरा, बड़ा↔छोटा, ठंडा↔गर्म, ऊपर↔नीचे.", "दिन और रात")
    )

    private val urduBank = listOf(
        LangEntry("ا", "الف — انار", "Pomegranate", "Alif is tall & straight and never connects to the letter after it.", "انار"),
        LangEntry("ب", "بے — بلی", "Cat", "One dot underneath! Start: بـ  Middle: ـبـ  End: ـب.", "بلی"),
        LangEntry("پ", "پے — پتنگ", "Kite", "Three dots below! Start: پـ  Middle: ـپـ  End: ـپ.", "پتنگ"),
        LangEntry("ت", "تے — تتلی", "Butterfly", "Two dots above! Start: تـ  Middle: ـتـ  End: ـت.", "تتلی"),
        LangEntry("ج", "جیم — جہاز", "Ship", "One dot inside curve! Start: جـ  Middle: ـجـ  End: ـج.", "جہاز"),
        LangEntry("چ", "چے — چاند", "Moon", "Three dots inside! Start: چـ  Middle: ـچـ  End: ـچ.", "چاند"),
        LangEntry("د", "دال — درخت", "Tree", "Non-connector letter! Words: درخت، دن، دوست، دودھ.", "درخت"),
        LangEntry("ر", "رے — ریل", "Train", "Curved slide! Non-connector: ریل، رنگ، رات، راستہ.", "ریل"),
        LangEntry("س", "سین — سیب", "Apple", "Three gentle teeth! Start: سـ  Middle: ـسـ  End: ـس.", "سیب"),
        LangEntry("ش", "شین — شیر", "Lion", "Three dots on Seen! Words: شیر، شہر، شام، شکریہ.", "شیر"),
        LangEntry("ع", "عین — عینک", "Glasses", "Open mouth curve! Start: عـ  Middle: ـعـ  End: ـع.", "عینک"),
        LangEntry("ف", "فے — فوارہ", "Fountain", "One dot on loop! Words: فوارہ، پھول، فوج.", "فوارہ"),
        LangEntry("ق", "قاف — قلم", "Pen", "Two dots on top! Start: قـ  Middle: ـقـ  End: ـق.", "قلم"),
        LangEntry("ک", "کاف — کتاب", "Book", "Slanted stroke on top! Words: کتاب، کرسی، کام.", "کتاب"),
        LangEntry("گ", "گاف — گلاب", "Rose", "Two slanted strokes! Words: گلاب، گھر، گانا.", "گلاب"),
        LangEntry("ل", "لام — لیموں", "Lemon", "Deep bowl end! Words: لیموں، لڑکا، لال.", "لیموں"),
        LangEntry("م", "میم — مور", "Peacock", "Small round eye! Words: مور، مچھلی، ماں.", "مور"),
        LangEntry("ن", "نون — ندی", "River", "One dot inside bowl! Words: ندی، نام، نرمی.", "ندی"),
        LangEntry("و", "واؤ — وقت", "Time", "Non-connector! Words: وقت، وطن، ورزش.", "وقت"),
        LangEntry("ہ", "ہے — ہاتھی", "Elephant", "Soft breathing H! Words: ہاتھی، ہوا، ہنسنا.", "ہاتھی"),
        LangEntry("ی", "چھوٹی ی — یاد", "Memory", "Two dots below when joined! Words: یاد، پیار، پانی.", "یاد"),
        LangEntry("السلام علیکم", "Peace Be Upon You", "Warm greeting", "Greet family and friends politely with Assalamu Alaikum.", "السلام علیکم"),
        LangEntry("شکریہ", "Shukriya", "Thank You", "Always say Shukriya for kindness and help!", "شکریہ"),
        LangEntry("متضاد", "دن ↔ رات", "Opposites", "بڑا↔چھوٹا، گرم↔ٹھنڈا، اچھا↔برا، اوپر↔نیچے.", "دن رات")
    )

    private val arabicBank = listOf(
        LangEntry("ا", "Alif — أَسَد", "Lion", "First Arabic letter! Does not join left. Words: أَسَد، أَرْنَب.", "أسد"),
        LangEntry("ب", "Ba — بَيْت", "House", "One dot below! Shapes: بـ / ـبـ / ـب.", "بيت"),
        LangEntry("ت", "Ta — تُفَّاح", "Apple", "Two dots above! Shapes: تـ / ـتـ / ـت.", "تفاح"),
        LangEntry("ث", "Tha — ثَعْلَب", "Fox", "Three dots above! Soft 'th' sound like 'think'.", "ثعلب"),
        LangEntry("ج", "Jeem — جَمَل", "Camel", "One dot inside! Shapes: جـ / ـجـ / ـج.", "جمل"),
        LangEntry("ح", "Ha — حَلِيب", "Milk", "No dots — crisp breathy H from throat.", "حليب"),
        LangEntry("خ", "Kha — خُبْز", "Bread", "One dot on top! Words: خُبْز، خَرُوف.", "خبز"),
        LangEntry("د", "Dal — دُبّ", "Bear", "Non-connector letter! Words: دُبّ، دَرْس.", "دب"),
        LangEntry("ر", "Ra — رُمَّان", "Pomegranate", "Curved non-connector! Words: رُمَّان، رَجُل.", "رمان"),
        LangEntry("س", "Seen — سَمَك", "Fish", "Three crisp teeth! Shapes: سـ / ـسـ / ـس.", "سمك"),
        LangEntry("ش", "Sheen — شَمْس", "Sun", "Three dots above Seen! Words: شَمْس، شَجَرَة.", "شمس"),
        LangEntry("ص", "Sad — صَقْر", "Falcon", "Emphatic smooth S! Words: صَقْر، صَبَاح.", "صقر"),
        LangEntry("ع", "Ain — عَيْن", "Eye", "Deep rounded curve! Shapes: عـ / ـعـ / ـع.", "عين"),
        LangEntry("ف", "Fa — فِيل", "Elephant", "One dot over loop! Words: فِيل، فَرَاشَة.", "فيل"),
        LangEntry("ق", "Qaf — قَلَم", "Pen", "Two dots over loop! Words: قَلَم، قَمَر.", "قلم"),
        LangEntry("ك", "Kaf — كِتَاب", "Book", "Shapes change gracefully: كـ / ـكـ / ـك.", "كتاب"),
        LangEntry("ل", "Lam — لَيْمُون", "Lemon", "Tall vertical stroke curving left.", "ليمون"),
        LangEntry("م", "Meem — مَاء", "Water", "Small circle head! Words: مَاء، مَدْرَسَة.", "ماء"),
        LangEntry("ن", "Noon — نَجْم", "Star", "One dot in bowl! Words: نَجْم، نَهْر.", "نجم"),
        LangEntry("ه", "Ha — هِلَال", "Crescent", "Soft H! Shapes: هـ / ـهـ / ـه.", "هلال"),
        LangEntry("و", "Waw — وَرْدَة", "Flower", "Long 'oo' vowel & consonant; non-connector.", "وردة"),
        LangEntry("ي", "Ya — يَد", "Hand", "Two dots beneath! Words: يَد، يَوْم.", "يد"),
        LangEntry("مَرْحَبًا", "Marhaban", "Hello / Welcome", "Warm friendly Arabic greeting used every day!", "مرحبا"),
        LangEntry("شُكْرًا", "Shukran", "Thank You", "Polite way to thank friends, parents & teachers.", "شكرا"),
        LangEntry("١–١٠", "Arabic Digits", "1 to 10", "١ واحد، ٢ اثنان، ٣ ثلاثة، ٤ أربعة، ٥ خمسة، ٦ ستة، ٧ سبعة، ٨ ثمانية، ٩ تسعة، ١٠ عشرة.", "واحد اثنان ثلاثة أربعة خمسة")
    )

    private fun bankFor(subjectId: SubjectId): List<LangEntry> = when (subjectId) {
        SubjectId.ENGLISH -> englishBank
        SubjectId.HINDI -> hindiBank
        SubjectId.URDU -> urduBank
        SubjectId.ARABIC -> arabicBank
        else -> englishBank
    }

    fun topicsFor(subjectId: SubjectId): List<TopicDef> = when (subjectId) {
        SubjectId.ENGLISH -> englishTopics
        SubjectId.HINDI -> hindiTopics
        SubjectId.URDU -> urduTopics
        SubjectId.ARABIC -> arabicTopics
        else -> emptyList()
    }

    fun lessonsFor(topic: TopicDef): List<ExpandedLesson> {
        val bank = bankFor(topic.subjectId)
        val offset = (topic.order - 1) * 3
        return (1..topic.lessonCount).map { n ->
            val e = bank[(offset + n - 1) % bank.size]
            val e2 = bank[(offset + n + 4) % bank.size]
            val level = if (n <= 3) AgeLevel.BEGINNER else if (n <= 7) AgeLevel.INTERMEDIATE else AgeLevel.ADVANCED
            val focus = listOf("Recognize & Listen", "Sound & Pronunciation", "Reading Focus", "Writing & Tracing", "Word Building", "Vocabulary Match", "Sentence Use", "Speaking Drill", "Review Check", "Mastery Practice")[(n - 1) % 10]
            ExpandedLesson(
                id = "${topic.id}_l_$n",
                topicId = topic.id,
                subjectId = topic.subjectId,
                lessonNumber = n,
                title = "${e.title} — $focus",
                ageLevel = level,
                symbol = e.symbol,
                summary = "${topic.title} • Meaning: ${e.meaning}",
                keyConcept = e.detail,
                examples = listOf(
                    "Primary focus: ${e.symbol} → ${e.title} (${e.meaning})",
                    "Pair with: ${e2.symbol} → ${e2.title} (${e2.meaning})",
                    "Practice step: Say '${e.speak}' aloud 3 times clearly.",
                    if (topic.subjectId.isRtl) "Write carefully from RIGHT to LEFT on a lined sheet." else "Trace neatly on lined paper and circle the key letter!"
                ),
                activityTip = if (n % 2 == 0) "Listen twice using the speaker icon, then say your own example aloud!" else "Trace '${e.symbol}' in the air with your finger and read '${e.title}' slowly.",
                speakText = "${e.speak}. ${e.meaning}",
                speakLang = topic.subjectId.languageTag,
                isRtl = topic.subjectId.isRtl
            )
        }
    }

    fun questionsFor(topic: TopicDef, count: Int = 10, seedOffset: Int = 0): List<ExpandedQuestion> {
        val bank = bankFor(topic.subjectId)
        val safeCount = count.coerceIn(10, 20)
        val offset = (topic.order - 1) * 2 + seedOffset
        val out = mutableListOf<ExpandedQuestion>()
        val used = mutableSetOf<String>()
        var step = 0
        while (out.size < safeCount && step < safeCount * 4) {
            val idx = offset + step
            val e = bank[idx % bank.size]
            val askMeaning = step % 2 == 0
            val prompt = if (askMeaning) {
                "[${topic.title}] What matches '${e.symbol}' (${e.title})?"
            } else {
                "[${topic.title}] Which symbol or word means '${e.meaning}'?"
            }
            if (used.add(prompt)) {
                val (opts, cIdx) = if (askMeaning) {
                    makeStringOptions(e.meaning, bank.map { it.meaning }, idx)
                } else {
                    makeStringOptions(e.symbol, bank.map { it.symbol }, idx)
                }
                out.add(
                    ExpandedQuestion(
                        id = "${topic.id}_q_$idx",
                        subjectId = topic.subjectId,
                        topicId = topic.id,
                        prompt = prompt,
                        speakPrompt = if (askMeaning) e.speak else "Which word means ${e.meaning}?",
                        options = opts,
                        correctIndex = cIdx,
                        hint = e.detail.take(72) + if (e.detail.length > 72) "..." else "",
                        explanation = "${e.symbol}: ${e.title} means '${e.meaning}'. ${e.detail}",
                        ageLevel = if (step < 4) AgeLevel.BEGINNER else if (step < 8) AgeLevel.INTERMEDIATE else AgeLevel.ADVANCED,
                        symbolHint = if (askMeaning) e.symbol else "",
                        speakLang = topic.subjectId.languageTag
                    )
                )
            }
            step++
        }
        return out
    }
}
