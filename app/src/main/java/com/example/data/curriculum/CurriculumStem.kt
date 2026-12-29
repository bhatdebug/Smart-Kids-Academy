package com.example.data.curriculum

import com.example.data.model.AgeLevel
import com.example.data.model.LessonItem
import com.example.data.model.SubjectId

object CurriculumStem {

    val mathsLessons: List<LessonItem> = listOf(
        LessonItem(
            id = "math_count_1",
            subjectId = SubjectId.MATHS,
            category = "Counting 1–1000",
            ageLevel = AgeLevel.BEGINNER,
            primarySymbol = "1–100",
            title = "Skip Counting & Hundreds",
            subtitle = "Count by 1s, 2s, 5s, and 10s up to 1000",
            detailText = "Use the interactive Counting 1–1000 Explorer right below this card! Counting by 10s gets you to 100 in just ten hops.",
            speakText = "Ten, twenty, thirty, forty, fifty, sixty, seventy, eighty, ninety, one hundred!"
        ),
        LessonItem(
            id = "math_add_sub",
            subjectId = SubjectId.MATHS,
            category = "Operations",
            ageLevel = AgeLevel.BEGINNER,
            primarySymbol = "+  −",
            title = "Addition & Subtraction",
            subtitle = "Putting together & taking away",
            detailText = "Adding puts groups together: 4 + 3 = 7. Subtracting takes away: 7 - 2 = 5. Try counting forward or backward on your fingers!",
            speakText = "Four plus three equals seven. Seven minus two equals five.",
            exampleText = "5 apples + 4 apples = 9 apples. Give 3 away = 6 left!"
        ),
        LessonItem(
            id = "math_mult_div",
            subjectId = SubjectId.MATHS,
            category = "Operations",
            ageLevel = AgeLevel.INTERMEDIATE,
            primarySymbol = "×  ÷",
            title = "Multiplication & Division",
            subtitle = "Equal groups & fair sharing",
            detailText = "3 × 4 means 3 equal groups of 4, which makes 12! Division shares fairly: 12 ÷ 3 = 4 each.",
            speakText = "Three times four equals twelve. Twelve divided by three equals four.",
            exampleText = "Open the Tables 1–20 Explorer below to practice!"
        ),
        LessonItem(
            id = "math_frac_dec",
            subjectId = SubjectId.MATHS,
            category = "Fractions & Decimals",
            ageLevel = AgeLevel.ADVANCED,
            primarySymbol = "½  0.5",
            title = "Fractions & Decimals",
            subtitle = "Parts of a whole pizza or bar",
            detailText = "One half (1/2) equals 0.5 or 50%. One quarter (1/4) equals 0.25. Three quarters (3/4) equals 0.75!",
            speakText = "One half equals zero point five. One quarter equals zero point two five.",
            exampleText = "Cut a pizza into 4 slices: 2 slices = 2/4 = 1/2!"
        ),
        LessonItem(
            id = "math_shapes",
            subjectId = SubjectId.MATHS,
            category = "Shapes & Geometry",
            ageLevel = AgeLevel.BEGINNER,
            primarySymbol = "▲ ● ■",
            title = "2D & 3D Shapes",
            subtitle = "Sides, corners, and real objects",
            detailText = "Circle has 0 corners. Triangle has 3 sides. Square has 4 equal sides. Cube, Sphere, and Cone are 3D shapes around you!",
            speakText = "A triangle has three sides, a square has four equal sides, and a circle is perfectly round."
        ),
        LessonItem(
            id = "math_clock",
            subjectId = SubjectId.MATHS,
            category = "Time & Clock",
            ageLevel = AgeLevel.INTERMEDIATE,
            primarySymbol = "3:00",
            title = "Reading an Analog Clock",
            subtitle = "Short hand = Hour, Long hand = Minute",
            detailText = "When the long minute hand points to 12, it is O'Clock! When it points to 6, it is half past (30 minutes). There are 60 minutes in 1 hour.",
            speakText = "The short hand shows the hour. The long hand shows the minutes."
        ),
        LessonItem(
            id = "math_money",
            subjectId = SubjectId.MATHS,
            category = "Money & Measurement",
            ageLevel = AgeLevel.INTERMEDIATE,
            primarySymbol = "₹ / $",
            title = "Money Calculations",
            subtitle = "Counting coins, notes & change",
            detailText = "If a pencil costs 6 and a book costs 14, total = 20. Pay with 50, your change is 50 − 20 = 30!",
            speakText = "Always subtract the total cost from what you pay to find your change."
        ),
        LessonItem(
            id = "math_measure",
            subjectId = SubjectId.MATHS,
            category = "Money & Measurement",
            ageLevel = AgeLevel.ADVANCED,
            primarySymbol = "cm / kg",
            title = "Length, Weight & Capacity",
            subtitle = "Metric units made super easy",
            detailText = "100 cm = 1 meter. 1,000 meters = 1 kilometer. 1,000 grams = 1 kilogram. 1,000 ml = 1 liter.",
            speakText = "One meter has one hundred centimeters. One kilogram has one thousand grams."
        ),
        LessonItem(
            id = "math_word_prob",
            subjectId = SubjectId.MATHS,
            category = "Word Problems",
            ageLevel = AgeLevel.ADVANCED,
            primarySymbol = "?",
            title = "Solving Word Problems",
            subtitle = "Read • Circle numbers • Pick operation",
            detailText = "Ria had 28 stickers. She gave 12 to Sam and won 9 more. First 28 − 12 = 16, then 16 + 9 = 25 stickers!",
            speakText = "First read the story, circle the numbers, choose plus or minus, and check your answer!"
        )
    )

    val scienceLessons: List<LessonItem> = listOf(
        LessonItem(
            id = "sci_body",
            subjectId = SubjectId.SCIENCE,
            category = "Human Body",
            ageLevel = AgeLevel.BEGINNER,
            primarySymbol = "5",
            title = "Five Amazing Senses",
            subtitle = "See, Hear, Smell, Taste & Touch",
            detailText = "Eyes help us see, ears help us hear, nose smells flowers, tongue tastes mango, and skin feels warm or cool!",
            speakText = "We have five senses: sight, hearing, smell, taste, and touch."
        ),
        LessonItem(
            id = "sci_animals",
            subjectId = SubjectId.SCIENCE,
            category = "Living World",
            ageLevel = AgeLevel.BEGINNER,
            primarySymbol = "BIO",
            title = "Animals & Birds",
            subtitle = "Herbivores, Carnivores & Omnivores",
            detailText = "Cows and elephants eat plants (herbivores). Lions eat meat (carnivores). Bears and humans eat both (omnivores). Birds have feathers and lay eggs!",
            speakText = "Herbivores eat plants, carnivores eat meat, and omnivores eat both."
        ),
        LessonItem(
            id = "sci_plants",
            subjectId = SubjectId.SCIENCE,
            category = "Living World",
            ageLevel = AgeLevel.INTERMEDIATE,
            primarySymbol = "LEAF",
            title = "Plants & Photosynthesis",
            subtitle = "How leaves cook food using sunlight",
            detailText = "Roots drink water, stems carry it up, and green leaves use sunlight + air + water to make food and release fresh oxygen for us!",
            speakText = "Plants use sunlight, water, and air to make food and give us oxygen."
        ),
        LessonItem(
            id = "sci_solar",
            subjectId = SubjectId.SCIENCE,
            category = "Space & Earth",
            ageLevel = AgeLevel.INTERMEDIATE,
            primarySymbol = "SUN",
            title = "Solar System & 8 Planets",
            subtitle = "Mercury, Venus, Earth, Mars, Jupiter, Saturn, Uranus, Neptune",
            detailText = "The Sun is a huge glowing star! Earth is the 3rd planet and the only one known with life. Jupiter is the largest, and Saturn has sparkling icy rings.",
            speakText = "Mercury, Venus, Earth, Mars, Jupiter, Saturn, Uranus, Neptune orbit the Sun!"
        ),
        LessonItem(
            id = "sci_water_cycle",
            subjectId = SubjectId.SCIENCE,
            category = "Space & Earth",
            ageLevel = AgeLevel.INTERMEDIATE,
            primarySymbol = "H₂O",
            title = "The Water Cycle",
            subtitle = "Evaporation • Condensation • Rain",
            detailText = "1) Sun warms ocean water into vapor (Evaporation). 2) Vapor cools into clouds (Condensation). 3) Clouds drop rain or snow (Precipitation)!",
            speakText = "Water evaporates to clouds, condenses into droplets, and falls back as rain."
        ),
        LessonItem(
            id = "sci_weather",
            subjectId = SubjectId.SCIENCE,
            category = "Space & Earth",
            ageLevel = AgeLevel.BEGINNER,
            primarySymbol = "4",
            title = "Weather & Four Seasons",
            subtitle = "Spring, Summer, Autumn & Winter",
            detailText = "Spring brings blossoms, Summer is sunny and warm, Autumn drops colorful leaves, and Winter is chilly with cozy sweaters.",
            speakText = "The four seasons are Spring, Summer, Autumn, and Winter."
        ),
        LessonItem(
            id = "sci_physics",
            subjectId = SubjectId.SCIENCE,
            category = "Physics & Chemistry",
            ageLevel = AgeLevel.ADVANCED,
            primarySymbol = "E=?",
            title = "States of Matter & Magnets",
            subtitle = "Solid, Liquid & Gas",
            detailText = "Ice is solid, water is liquid, and steam is gas! Magnets pull iron objects and have North and South poles. Opposite poles attract!",
            speakText = "Matter exists as solid, liquid, or gas. Opposite magnet poles attract each other."
        ),
        LessonItem(
            id = "sci_exp_rainbow",
            subjectId = SubjectId.SCIENCE,
            category = "Safe Experiments",
            ageLevel = AgeLevel.INTERMEDIATE,
            primarySymbol = "LAB",
            title = "Safe Rainbow Glass Experiment",
            subtitle = "With a parent nearby!",
            detailText = "Fill a clear glass with water and place it in bright sunlight on white paper. Watch sunlight bend (refract) to reveal rainbow colors!",
            speakText = "Try the safe rainbow glass experiment with an adult using sunlight and a clear glass of water."
        ),
        LessonItem(
            id = "sci_exp_float",
            subjectId = SubjectId.SCIENCE,
            category = "Safe Experiments",
            ageLevel = AgeLevel.BEGINNER,
            primarySymbol = "FLOAT",
            title = "Sink or Float Test",
            subtitle = "Predict before you drop!",
            detailText = "Fill a bowl with water. Test a plastic spoon, a leaf, a coin, and a cork. Light airy things float while dense heavy things sink!",
            speakText = "Test which safe objects float or sink in a bowl of water."
        )
    )

    val computerLessons: List<LessonItem> = listOf(
        LessonItem(
            id = "comp_parts",
            subjectId = SubjectId.COMPUTER,
            category = "Parts of a Computer",
            ageLevel = AgeLevel.BEGINNER,
            primarySymbol = "CPU",
            title = "Monitor, Keyboard, Mouse & CPU",
            subtitle = "The 4 main friends of a computer",
            detailText = "Monitor shows pictures, Keyboard types letters, Mouse clicks icons, and the CPU is the smart brain inside!",
            speakText = "A computer has a monitor, keyboard, mouse, and a CPU which acts like its brain."
        ),
        LessonItem(
            id = "comp_kb",
            subjectId = SubjectId.COMPUTER,
            category = "Keyboard & Mouse",
            ageLevel = AgeLevel.BEGINNER,
            primarySymbol = "KEYS",
            title = "Special Keys & Clicking",
            subtitle = "Spacebar, Enter, Backspace & Shift",
            detailText = "Spacebar adds a space between words. Enter starts a new line. Backspace erases mistakes. Left-click selects; double-click opens!",
            speakText = "Press Spacebar for a space, Enter for a new line, and Backspace to erase."
        ),
        LessonItem(
            id = "comp_uses",
            subjectId = SubjectId.COMPUTER,
            category = "Computer Uses",
            ageLevel = AgeLevel.INTERMEDIATE,
            primarySymbol = "USE",
            title = "How Computers Help Us",
            subtitle = "Learning, Drawing, Science & Music",
            detailText = "Computers help doctors check health, engineers design bridges, pilots fly safely, and students learn coding, art, and math!",
            speakText = "Computers help us learn, paint, write stories, build robots, and explore space."
        ),
        LessonItem(
            id = "comp_typing",
            subjectId = SubjectId.COMPUTER,
            category = "Basic Typing",
            ageLevel = AgeLevel.INTERMEDIATE,
            primarySymbol = "TYPE",
            title = "Home Row Typing Practice",
            subtitle = "A S D F  and  J K L ;",
            detailText = "Rest your fingers gently on the home row keys! Try the interactive Mini Keyboard Typing Game below in this subject.",
            speakText = "Practice typing gently using all your fingers starting from the home row."
        ),
        LessonItem(
            id = "comp_safety",
            subjectId = SubjectId.COMPUTER,
            category = "Internet Safety",
            ageLevel = AgeLevel.ADVANCED,
            primarySymbol = "SAFE",
            title = "Smart Online Safety Rules",
            subtitle = "Be safe, kind & smart!",
            detailText = "1) Never share your real name, address, or school online. 2) Ask a parent before opening links. 3) Keep passwords secret. 4) Always be kind!",
            speakText = "Stay safe online: never share personal details and always ask a parent for help."
        )
    )
}
