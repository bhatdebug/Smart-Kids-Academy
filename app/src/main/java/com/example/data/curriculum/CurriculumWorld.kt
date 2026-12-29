package com.example.data.curriculum

import com.example.data.model.AgeLevel
import com.example.data.model.LessonItem
import com.example.data.model.MoralStory
import com.example.data.model.SubjectId

object CurriculumWorld {

    val gkLessons: List<LessonItem> = listOf(
        LessonItem(
            id = "gk_cap_1",
            subjectId = SubjectId.GK,
            category = "Countries & Capitals",
            ageLevel = AgeLevel.INTERMEDIATE,
            primarySymbol = "MAP",
            title = "World Capitals Starter",
            subtitle = "India • France • Japan • UK • USA",
            detailText = "India → New Delhi • France → Paris • Japan → Tokyo • United Kingdom → London • USA → Washington, D.C. • Egypt → Cairo • UAE → Abu Dhabi.",
            speakText = "The capital of India is New Delhi. France is Paris. Japan is Tokyo."
        ),
        LessonItem(
            id = "gk_flags",
            subjectId = SubjectId.GK,
            category = "National Flags",
            ageLevel = AgeLevel.BEGINNER,
            primarySymbol = "FLAG",
            title = "Colors of Famous Flags",
            subtitle = "Spot countries by their flag pattern",
            detailText = "Japan: white with a red sun circle. India: saffron, white, green with blue Ashoka Chakra. Canada: red and white with a maple leaf. UAE: red, green, white & black!",
            speakText = "Japan's flag shows a red sun circle on white. Canada's flag has a red maple leaf."
        ),
        LessonItem(
            id = "gk_people",
            subjectId = SubjectId.GK,
            category = "Famous Personalities",
            ageLevel = AgeLevel.ADVANCED,
            primarySymbol = "HERO",
            title = "Inspiring Inventors & Thinkers",
            subtitle = "Curie • Newton • Kalam • Da Vinci",
            detailText = "Isaac Newton discovered gravity. Marie Curie won two Nobel Prizes in science. Dr. A.P.J. Abdul Kalam inspired young dreamers. Leonardo da Vinci painted and invented flying machines!",
            speakText = "Marie Curie was a pioneering scientist who won two Nobel Prizes."
        ),
        LessonItem(
            id = "gk_places",
            subjectId = SubjectId.GK,
            category = "Important Places",
            ageLevel = AgeLevel.INTERMEDIATE,
            primarySymbol = "SITE",
            title = "Famous World Landmarks",
            subtitle = "Taj Mahal • Pyramids • Eiffel Tower",
            detailText = "Taj Mahal stands in Agra, India. Great Pyramids rise in Giza, Egypt. Eiffel Tower shines in Paris, France. Great Wall winds across China!",
            speakText = "The Taj Mahal is in India, the Pyramids are in Egypt, and the Eiffel Tower is in Paris."
        ),
        LessonItem(
            id = "gk_inventions",
            subjectId = SubjectId.GK,
            category = "Inventions",
            ageLevel = AgeLevel.ADVANCED,
            primarySymbol = "IDEA",
            title = "Inventions That Changed Life",
            subtitle = "Wheel • Light Bulb • Telephone • Airplane",
            detailText = "The wheel made travel possible. Light bulbs brighten our nights. Telephones connect voices far away. The Wright Brothers flew the first powered airplane in 1903!",
            speakText = "The Wright brothers flew the first powered airplane in nineteen oh three."
        ),
        LessonItem(
            id = "gk_sports",
            subjectId = SubjectId.GK,
            category = "Sports",
            ageLevel = AgeLevel.BEGINNER,
            primarySymbol = "GAME",
            title = "Popular World Sports",
            subtitle = "Cricket • Football • Tennis • Chess",
            detailText = "Football (soccer) uses 11 players per team. Chess exercises your brain with 64 black-and-white squares. Swimming keeps the whole body strong!",
            speakText = "Football has eleven players per team. Chess has sixty-four squares."
        )
    )

    val evsLessons: List<LessonItem> = listOf(
        LessonItem(
            id = "evs_clean",
            subjectId = SubjectId.EVS,
            category = "Cleanliness & Health",
            ageLevel = AgeLevel.BEGINNER,
            primarySymbol = "SOAP",
            title = "Clean Hands, Happy Health",
            subtitle = "Wash for 20 seconds!",
            detailText = "Brush teeth twice daily, wash hands before meals and after playing, keep nails trimmed, and throw wrappers inside a dustbin.",
            speakText = "Wash your hands with soap for twenty seconds before eating."
        ),
        LessonItem(
            id = "evs_healthy",
            subjectId = SubjectId.EVS,
            category = "Cleanliness & Health",
            ageLevel = AgeLevel.BEGINNER,
            primarySymbol = "FOOD",
            title = "Rainbow Plate & Exercise",
            subtitle = "Fruits, veggies, sleep & play",
            detailText = "Eat colorful fruits, green vegetables, drink clean water, play outdoors every day, and sleep 9–11 hours to grow super strong!",
            speakText = "Eat colorful fruits and vegetables and drink plenty of clean water."
        ),
        LessonItem(
            id = "evs_trees",
            subjectId = SubjectId.EVS,
            category = "Nature & Trees",
            ageLevel = AgeLevel.INTERMEDIATE,
            primarySymbol = "TREE",
            title = "Why Trees Are Our Best Friends",
            subtitle = "Shade, fruit, homes & fresh air",
            detailText = "Trees clean the air, hold soil tightly so it doesn't wash away, cool down hot streets, and shelter happy birds and squirrels.",
            speakText = "Trees give us shade, fruits, clean air, and cozy homes for birds."
        ),
        LessonItem(
            id = "evs_recycle",
            subjectId = SubjectId.EVS,
            category = "Earth Care",
            ageLevel = AgeLevel.INTERMEDIATE,
            primarySymbol = "3Rs",
            title = "Reduce, Reuse, Recycle",
            subtitle = "Sort waste into green & blue bins",
            detailText = "Reduce plastic bags. Reuse glass jars as pencil cups. Recycle paper, cans, and bottles so our planet stays green and sparkling!",
            speakText = "Remember the three R's: Reduce, Reuse, and Recycle!"
        ),
        LessonItem(
            id = "evs_water",
            subjectId = SubjectId.EVS,
            category = "Earth Care",
            ageLevel = AgeLevel.ADVANCED,
            primarySymbol = "DROP",
            title = "Water Conservation",
            subtitle = "Every single drop counts!",
            detailText = "Turn off the tap while brushing teeth, fix dripping faucets, and use leftover rinse water to water happy garden plants.",
            speakText = "Turn off the tap while brushing your teeth to save gallons of clean water."
        ),
        LessonItem(
            id = "evs_pollution",
            subjectId = SubjectId.EVS,
            category = "Earth Care",
            ageLevel = AgeLevel.ADVANCED,
            primarySymbol = "AIR",
            title = "Stopping Pollution",
            subtitle = "Keep air, land & rivers clean",
            detailText = "Walking or cycling reduces smoke in the air. Never litter near rivers or parks so fish, turtles, and trees stay safe and healthy.",
            speakText = "Walk or ride a bicycle when you can to help keep the air clean."
        )
    )

    val historyGeoLessons: List<LessonItem> = listOf(
        LessonItem(
            id = "hg_continents",
            subjectId = SubjectId.HISTORY_GEO,
            category = "World Geography",
            ageLevel = AgeLevel.INTERMEDIATE,
            primarySymbol = "7",
            title = "The 7 Continents",
            subtitle = "Asia, Africa, Europe, N. America, S. America, Australia, Antarctica",
            detailText = "Asia is the largest continent. Antarctica is icy and cold with penguins! Australia is home to kangaroos and koalas.",
            speakText = "There are seven continents: Asia, Africa, Europe, North America, South America, Australia, and Antarctica."
        ),
        LessonItem(
            id = "hg_oceans",
            subjectId = SubjectId.HISTORY_GEO,
            category = "World Geography",
            ageLevel = AgeLevel.INTERMEDIATE,
            primarySymbol = "5",
            title = "The 5 Oceans",
            subtitle = "Pacific, Atlantic, Indian, Southern & Arctic",
            detailText = "Oceans cover over 70% of Earth! The Pacific Ocean is the biggest and deepest of them all.",
            speakText = "The five oceans are Pacific, Atlantic, Indian, Southern, and Arctic."
        ),
        LessonItem(
            id = "hg_directions",
            subjectId = SubjectId.HISTORY_GEO,
            category = "Maps & Compass",
            ageLevel = AgeLevel.BEGINNER,
            primarySymbol = "N E S W",
            title = "Reading a Compass",
            subtitle = "North, East, South & West",
            detailText = "The Sun rises in the East and sets in the West! On most maps, North points straight up to the top.",
            speakText = "North is up, South is down, East is where the sun rises, and West is where it sets."
        ),
        LessonItem(
            id = "hg_ancient",
            subjectId = SubjectId.HISTORY_GEO,
            category = "World History",
            ageLevel = AgeLevel.ADVANCED,
            primarySymbol = "PAST",
            title = "Ancient Civilizations",
            subtitle = "Indus Valley • Egypt • Greece",
            detailText = "Thousands of years ago, people built planned cities along the Indus River, towering pyramids along the Nile, and the Olympic Games in ancient Greece!",
            speakText = "Great ancient civilizations grew along rivers like the Nile and the Indus."
        ),
        LessonItem(
            id = "hg_wonders",
            subjectId = SubjectId.HISTORY_GEO,
            category = "World History",
            ageLevel = AgeLevel.ADVANCED,
            primarySymbol = "STAR",
            title = "Wonders of the World",
            subtitle = "Built by human imagination",
            detailText = "From Petra carved in pink cliffs to Machu Picchu in the clouds and the Taj Mahal in white marble, wonders teach us about art and courage!",
            speakText = "Machu Picchu sits high in the mountains, and Petra is carved right into rose-colored rock."
        )
    )

    val artLessons: List<LessonItem> = listOf(
        LessonItem(
            id = "art_primary",
            subjectId = SubjectId.ART,
            category = "Color Recognition",
            ageLevel = AgeLevel.BEGINNER,
            primarySymbol = "RGB",
            title = "Primary & Secondary Colors",
            subtitle = "Mix colors like magic!",
            detailText = "Red + Yellow = Orange! Blue + Yellow = Green! Red + Blue = Purple! Open the Art Studio tab to paint and mix colors yourself.",
            speakText = "Red and yellow make orange. Blue and yellow make green. Red and blue make purple."
        ),
        LessonItem(
            id = "art_rainbow",
            subjectId = SubjectId.ART,
            category = "Painting Lessons",
            ageLevel = AgeLevel.BEGINNER,
            primarySymbol = "VIBGYOR",
            title = "7 Colors of the Rainbow",
            subtitle = "Violet, Indigo, Blue, Green, Yellow, Orange, Red",
            detailText = "Start with Violet on the inside arch and finish with bright Red on the outside arch!",
            speakText = "A rainbow has seven colors: Violet, Indigo, Blue, Green, Yellow, Orange, and Red."
        ),
        LessonItem(
            id = "art_shapes",
            subjectId = SubjectId.ART,
            category = "Drawing Tutorials",
            ageLevel = AgeLevel.INTERMEDIATE,
            primarySymbol = "DRAW",
            title = "Draw Animals with Simple Shapes",
            subtitle = "Circles + Triangles = Cute Cat!",
            detailText = "Start with one big circle for the head, add two tiny triangles for ears, draw shiny eyes and whiskers, and you drew a friendly kitten!",
            speakText = "You can draw almost any animal by starting with circles, ovals, and triangles."
        ),
        LessonItem(
            id = "art_shading",
            subjectId = SubjectId.ART,
            category = "Painting Lessons",
            ageLevel = AgeLevel.ADVANCED,
            primarySymbol = "TONE",
            title = "Warm vs Cool Colors",
            subtitle = "Mood magic in painting",
            detailText = "Warm colors (red, orange, yellow) feel sunny and energetic. Cool colors (blue, green, purple) feel calm like the ocean or twilight sky!",
            speakText = "Warm colors feel sunny like fire, and cool colors feel calm like water."
        )
    )

    val moralLessons: List<LessonItem> = listOf(
        LessonItem(
            id = "mor_manners",
            subjectId = SubjectId.MORAL,
            category = "Good Manners",
            ageLevel = AgeLevel.BEGINNER,
            primarySymbol = "KIND",
            title = "Four Golden Manners",
            subtitle = "Please • Sorry • Thank You • Excuse Me",
            detailText = "Polite words open hearts! Use them with parents, teachers, friends, and helpers every single day.",
            speakText = "Always remember the four golden words: Please, Thank you, Sorry, and Excuse me."
        ),
        LessonItem(
            id = "mor_respect",
            subjectId = SubjectId.MORAL,
            category = "Respect & Discipline",
            ageLevel = AgeLevel.INTERMEDIATE,
            primarySymbol = "CARE",
            title = "Respecting Parents & Teachers",
            subtitle = "Listen kindly & help at home",
            detailText = "Greet elders with a smile, listen carefully when someone speaks, keep your study corner tidy, and thank those who care for you.",
            speakText = "Respecting parents and teachers means listening kindly and helping gladly."
        ),
        LessonItem(
            id = "mor_sharing",
            subjectId = SubjectId.MORAL,
            category = "Sharing & Helping",
            ageLevel = AgeLevel.BEGINNER,
            primarySymbol = "SHARE",
            title = "Sharing Makes Joy Double",
            subtitle = "Toys, books & kind smiles",
            detailText = "When you share crayons or take turns on the swing, everyone plays longer and makes wonderful friendships!",
            speakText = "Sharing toys and smiles makes everyone twice as happy."
        ),
        LessonItem(
            id = "mor_honesty",
            subjectId = SubjectId.MORAL,
            category = "Honesty & Kindness",
            ageLevel = AgeLevel.ADVANCED,
            primarySymbol = "TRUE",
            title = "Why Truth Makes You Brave",
            subtitle = "Honesty builds lasting trust",
            detailText = "Telling the truth even after a small mistake shows great courage. People always admire and trust an honest friend!",
            speakText = "Honesty makes you brave and helps everyone trust you."
        )
    )

    val moralStories: List<MoralStory> = listOf(
        MoralStory(
            id = "story_lion_mouse",
            title = "The Lion & The Little Mouse",
            theme = "Kindness & Helping",
            ageLevel = AgeLevel.BEGINNER,
            pages = listOf(
                "One sunny afternoon, a tiny mouse accidentally woke up a mighty sleeping lion in the golden forest.",
                "The little mouse folded her paws and squeaked, 'Please forgive me! One day I may help you too.' The lion chuckled kindly and let her go.",
                "Days later, the lion got tangled in a hunter's thick net. Hearing his roar, the brave little mouse rushed over and nibbled through every rope until he was free!"
            ),
            moral = "No act of kindness is ever too small — even tiny friends can do giant good!",
            goodHabitTip = "Help someone today without expecting a reward."
        ),
        MoralStory(
            id = "story_honest_woodcutter",
            title = "The Honest Woodcutter",
            theme = "Honesty",
            ageLevel = AgeLevel.INTERMEDIATE,
            pages = listOf(
                "A kind woodcutter accidentally dropped his plain iron axe into a sparkling forest stream and felt very sad.",
                "A river spirit offered him a shining golden axe, then a silver axe. Both times, the woodcutter shook his head: 'Thank you, but that is not mine.'",
                "Impressed by his truth, the spirit returned his iron axe — and gifted him the golden and silver axes too for his honesty!"
            ),
            moral = "Honesty is always rewarded with trust, peace, and respect.",
            goodHabitTip = "Always tell the truth, even when nobody is watching."
        ),
        MoralStory(
            id = "story_two_squirrels",
            title = "Milo's Sharing Basket",
            theme = "Sharing & Teamwork",
            ageLevel = AgeLevel.BEGINNER,
            pages = listOf(
                "Autumn blew golden leaves across the meadow. Milo the squirrel found a huge pile of sweet acorns, while his neighbor Pip found none.",
                "At first Milo wanted to hide them all. Then he remembered how lonely eating alone felt, so he knocked on Pip's hollow tree with half his basket.",
                "Together they planted extra acorns, baked warm pies, and danced under the stars as best friends forever!"
            ),
            moral = "When we share what we have, happiness multiplies for everyone.",
            goodHabitTip = "Take turns and share crayons, snacks, or books today."
        ),
        MoralStory(
            id = "story_early_bird",
            title = "Tara & The Morning Sun",
            theme = "Discipline & Habits",
            ageLevel = AgeLevel.ADVANCED,
            pages = listOf(
                "Tara always rushed to school forgetting her pencil box because she stayed up too late playing games.",
                "One Sunday, her wise grandmother helped her pack her bag at night, set a tidy study schedule, and sleep early.",
                "The next morning Tara woke up fresh, enjoyed a calm breakfast, greeted her teacher smiling, and felt proud all day!"
            ),
            moral = "Small daily habits build calm, confident, and successful days.",
            goodHabitTip = "Tidy your desk and pack your bag before bedtime tonight."
        )
    )

    fun allLessonsFor(subjectId: SubjectId): List<LessonItem> = when (subjectId) {
        SubjectId.ENGLISH -> CurriculumLanguages.englishLessons
        SubjectId.MATHS -> CurriculumStem.mathsLessons
        SubjectId.SCIENCE -> CurriculumStem.scienceLessons
        SubjectId.GK -> gkLessons
        SubjectId.HINDI -> CurriculumLanguages.hindiLessons
        SubjectId.URDU -> CurriculumLanguages.urduLessons
        SubjectId.ARABIC -> CurriculumLanguages.arabicLessons
        SubjectId.COMPUTER -> CurriculumStem.computerLessons
        SubjectId.EVS -> evsLessons
        SubjectId.MORAL -> moralLessons
        SubjectId.HISTORY_GEO -> historyGeoLessons
        SubjectId.ART -> artLessons
    }
}
