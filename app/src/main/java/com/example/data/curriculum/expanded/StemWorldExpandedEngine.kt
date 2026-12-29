package com.example.data.curriculum.expanded

import com.example.data.model.AgeLevel
import com.example.data.model.SubjectId

private data class FactItem(
    val badge: String,
    val title: String,
    val answer: String,
    val fact: String,
    val hint: String
)

/**
 * Complete 20-chapter engines for Science, General Knowledge, Computer Basics,
 * Environmental Studies, Moral Stories & Good Habits, History & Geography, and Art & Drawing.
 */
object StemWorldExpandedEngine {

    private fun makeTopics(subj: SubjectId, prefix: String, items: List<Pair<String, String>>): List<TopicDef> =
        items.mapIndexed { i, (title, sub) ->
            TopicDef(
                id = "${prefix}_t_${i + 1}",
                subjectId = subj,
                order = i + 1,
                title = title,
                subtitle = sub,
                badgeSymbol = (i + 1).toString().padStart(2, '0'),
                ageLevel = if (i < 6) AgeLevel.BEGINNER else if (i < 14) AgeLevel.INTERMEDIATE else AgeLevel.ADVANCED
            )
        }

    val scienceTopics = makeTopics(SubjectId.SCIENCE, "sci", listOf(
        "Human Body & Senses" to "Five senses, organs & how we move",
        "Animals & Habitats" to "Mammals, reptiles, amphibians & homes",
        "Birds & Flight" to "Feathers, beaks, nests & migration",
        "Insects & Bugs" to "Pollinators, life cycles & ants",
        "Plants & Trees" to "Roots, stems, leaves & photosynthesis",
        "Flowers & Seeds" to "Pollination, sprouting & dispersal",
        "Solar System" to "Sun, 8 planets, moons & asteroids",
        "Moon & Stars" to "Phases of the Moon & constellations",
        "Water Cycle" to "Evaporation, clouds, rain & rivers",
        "Weather & Seasons" to "Spring, summer, autumn, winter & storms",
        "States of Matter" to "Solids, liquids, gases & phase changes",
        "Light & Shadows" to "Reflection, refraction & rainbows",
        "Sound & Vibrations" to "How ears hear pitch & volume",
        "Forces & Motion" to "Gravity, friction, push & pull",
        "Magnets & Electricity" to "Poles, circuits, conductors & safety",
        "Simple Machines" to "Lever, pulley, wheel, wedge & ramp",
        "Food & Nutrition" to "Vitamins, proteins, energy & digestion",
        "Rocks, Soil & Fossils" to "Minerals, clay, humus & ancient clues",
        "Basic Chemistry" to "Mixtures, solutions, acids & bubbles",
        "Safe Home Experiments" to "Kid-safe curiosity labs with parents"
    ))

    val gkTopics = makeTopics(SubjectId.GK, "gk", listOf(
        "Countries & Capitals" to "Major world nations & capital cities",
        "National Flags" to "Colors, emblems & flag stories",
        "World Landmarks" to "Taj Mahal, Pyramids, Eiffel Tower & more",
        "Famous Personalities" to "Leaders, scientists, artists & dreamers",
        "Great Inventions" to "Wheel, bulb, phone, plane & computer",
        "World Sports" to "Rules, teams, balls & Olympic events",
        "Currencies of the World" to "Rupee, Dollar, Euro, Yen & Dirham",
        "National Symbols" to "Animals, birds & flowers of nations",
        "Superlatives (Biggest/Tallest)" to "Highest mountain, longest river, fastest",
        "Space Discoveries" to "Rockets, telescopes & moon landings",
        "Books & Authors" to "Classic children's tales & writers",
        "Festivals Around the World" to "Diwali, Eid, New Year & lantern fests",
        "Transport & Vehicles" to "Trains, ships, airplanes & submarines",
        "Occupations & Helpers" to "Doctors, pilots, teachers & firefighters",
        "Days, Months & Time Facts" to "Leap years, calendars & seasons",
        "Musical Instruments" to "Strings, wind, keys & percussion",
        "Oceans & Deserts" to "Deep seas, coral reefs & sand dunes",
        "Languages of the World" to "How millions greet across continents",
        "Safety & Emergency Numbers" to "Smart safety awareness for children",
        "Daily GK Quiz Mix" to "Fun everyday brain-booster trivia"
    ))

    val computerTopics = makeTopics(SubjectId.COMPUTER, "cmp", listOf(
        "Parts of a Computer" to "Monitor, CPU, keyboard, mouse & speakers",
        "Input Devices" to "Keyboard, mouse, mic, webcam & scanner",
        "Output Devices" to "Screen, printer, headphones & projector",
        "Storage Devices" to "SSD, USB drive, memory card & cloud",
        "CPU — The Brain" to "Processing, memory & speed basics",
        "Keyboard Mastery" to "Home row, Enter, Shift, Ctrl & Backspace",
        "Mouse & Touch Gestures" to "Click, double-click, drag & scroll",
        "Computer Uses in Life" to "Schools, hospitals, banks & space",
        "Operating Systems" to "Android, Windows, Linux & icons",
        "Files & Folders" to "Saving, naming & organizing neatly",
        "Basic Typing Practice" to "Speed, posture & accuracy drills",
        "Paint & Digital Art" to "Brushes, layers, shapes & undo",
        "Coding Logic for Kids" to "Sequences, loops & simple conditions",
        "Algorithms & Patterns" to "Step-by-step recipes computers follow",
        "Internet Basics" to "Browsers, websites & safe searching",
        "Internet Safety Rules" to "Privacy, strong passwords & kind chat",
        "Cyber Bullying & Help" to "Speak up to parents and teachers",
        "Robots & AI Helpers" to "How smart machines sense & learn",
        "Healthy Screen Posture" to "20-20-20 eye rule & stretch breaks",
        "Computer Trivia & Quizzes" to "History from abacus to tablets"
    ))

    val evsTopics = makeTopics(SubjectId.EVS, "evs", listOf(
        "Personal Cleanliness" to "Handwashing, brushing & tidy habits",
        "Healthy Food Plate" to "Balanced meals, water & sleep",
        "Our Family & Home" to "Caring, chores & helping together",
        "Our Neighborhood" to "Parks, markets, hospitals & libraries",
        "Community Helpers" to "Respecting those who keep towns safe",
        "Trees & Forests" to "Fresh oxygen, shade & soil care",
        "Wildlife Protection" to "Endangered animals & habitats",
        "Water Conservation" to "Saving every drop at home & school",
        "Clean Air & Sky" to "Reducing smoke & planting saplings",
        "Soil & Composting" to "How kitchen scraps feed plants",
        "Reduce, Reuse, Recycle" to "The 3 R's and sorting waste bins",
        "Plastic-Free Habits" to "Cloth bags & reusable steel bottles",
        "Energy Conservation" to "Switching off lights & solar power",
        "Noise & Land Pollution" to "Keeping streets quiet & litter-free",
        "Seasons & Clothing" to "Dressing smart for heat, rain & cold",
        "Types of Houses" to "Huts, igloos, stilt & eco homes",
        "Safe Road Habits" to "Zebra crossings, helmets & traffic lights",
        "First Aid Basics" to "Calm steps for bumps & telling adults",
        "Festivals & Environment" to "Celebrating cleanly & joyfully",
        "Becoming an Earth Hero" to "Daily green pledges for kids"
    ))

    val moralTopics = makeTopics(SubjectId.MORAL, "mor", listOf(
        "Golden Magic Words" to "Please, Thank You, Sorry & Excuse Me",
        "Honesty & Truthfulness" to "Why truth builds courage & trust",
        "Kindness Every Day" to "Helping hands & gentle words",
        "Respect for Parents" to "Listening gladly & showing gratitude",
        "Respect for Teachers" to "Attentive ears & grateful hearts",
        "Sharing & Generosity" to "Multiplying joy with friends",
        "Friendship & Empathy" to "Understanding how others feel",
        "Patience & Calmness" to "Waiting turns & deep breathing",
        "Discipline & Routine" to "Waking on time, study & tidy desks",
        "Responsibility" to "Owning mistakes & caring for belongings",
        "Courage & Confidence" to "Trying new things without fear",
        "Teamwork & Cooperation" to "Winning together with fairness",
        "Gratitude & Contentment" to "Appreciating blessings big & small",
        "Forgiveness" to "Letting go of anger & moving forward",
        "Care for Animals" to "Gentle kindness to pets & birds",
        "Care for Elders" to "Stories, patience & warm smiles",
        "Clean Speech & Manners" to "Speaking politely everywhere",
        "Helping at Home" to "Small daily chores that build pride",
        "Time Management" to "Balancing play, reading & rest",
        "Classic Moral Fables" to "Timeless lessons from wise tales"
    ))

    val historyGeoTopics = makeTopics(SubjectId.HISTORY_GEO, "hg", listOf(
        "Directions & Compass" to "North, East, South, West & maps",
        "The 7 Continents" to "Landmasses, wildlife & cultures",
        "The 5 Oceans" to "Pacific, Atlantic, Indian, Southern, Arctic",
        "Mountains & Valleys" to "Everest, Andes, Alps & high peaks",
        "Rivers & Lakes" to "Nile, Amazon, Ganges & water lifelines",
        "Deserts & Forests" to "Sahara, Amazon rainforest & wildlife",
        "Islands & Volcanoes" to "Archipelagos, magma & island life",
        "Reading Maps & Legends" to "Symbols, scales, equator & poles",
        "Climate Zones" to "Tropical, temperate & polar lands",
        "Ancient Egypt" to "Pyramids, Pharaohs & the Nile River",
        "Indus Valley Civilization" to "Planned cities, drains & trade seals",
        "Ancient Greece & Rome" to "Olympics, arches & thinkers",
        "Ancient China & Silk Road" to "Paper, compass, silk & discoveries",
        "Medieval Castles & Trade" to "Knights, libraries & caravan routes",
        "Great World Wonders" to "Petra, Machu Picchu, Great Wall & more",
        "Famous Explorers" to "Ibn Battuta, Marco Polo & voyages",
        "Freedom & Peace Leaders" to "Courageous voices for justice",
        "Space Age History" to "From Sputnik to Mars rovers",
        "Heritage & Museums" to "Preserving art & stories of the past",
        "Our Local Geography" to "Towns, farms, cities & transport"
    ))

    val artTopics = makeTopics(SubjectId.ART, "art", listOf(
        "Primary Colors" to "Red, Yellow & Blue magic starters",
        "Secondary Color Mixing" to "Orange, Green & Purple formulas",
        "Warm & Cool Colors" to "Sunny moods vs calm ocean moods",
        "Colors of the Rainbow" to "VIBGYOR arch painting guide",
        "Lines & Strokes" to "Straight, wavy, zigzag & spiral lines",
        "Drawing with Shapes" to "Circles + triangles = cute animals!",
        "Drawing Cute Faces" to "Smiles, eyes, eyebrows & expressions",
        "Drawing Trees & Flowers" to "Petals, leaves, bark & meadows",
        "Drawing Vehicles" to "Cars, rockets, boats & trains",
        "Drawing Houses & Castles" to "Roofs, arches, windows & paths",
        "Shading & Light" to "Highlights, shadows & 3D pop",
        "Patterns & Mandalas" to "Repeating symmetry & calm designs",
        "Texture in Art" to "Dots, cross-hatch, fluffy & smooth",
        "Origami Paper Folding" to "Boats, planes, cranes & frogs",
        "Clay & Play-Dough Craft" to "Coils, balls & tiny sculptures",
        "Watercolor Blending" to "Wet-on-wet skies & gentle gradients",
        "Poster & Card Making" to "Bold titles, borders & gift cards",
        "Nature Art & Collages" to "Leaf rubbing & safe pebble painting",
        "Famous Artists for Kids" to "Van Gogh, Monet & playful styles",
        "Art Showcase & Critique" to "Presenting your paintings proudly"
    ))

    private val scienceFacts = listOf(
        FactItem("5", "Human Senses", "Nose (smell)", "Eyes see, ears hear, nose smells, tongue tastes, and skin feels touch!", "You use this part to sniff a rose."),
        FactItem("SUN", "Solar System Center", "Sun", "The Sun is a huge glowing star holding all 8 planets in orbit with gravity.", "It lights up our daytime sky."),
        FactItem("SAT", "Ringed Planet", "Saturn", "Saturn wears gleaming rings made of ice chunks, rock, and sparkling dust!", "Its name starts with S and has bright rings."),
        FactItem("JUP", "Largest Planet", "Jupiter", "Jupiter is so massive that over 1,300 Earths could fit inside!", "First gas giant after Mars."),
        FactItem("H₂O", "Evaporation", "Water vapor", "Sunlight warms lakes and oceans, lifting liquid water up into invisible vapor.", "Liquid turns into rising gas."),
        FactItem("AIR", "Photosynthesis", "Oxygen", "Green leaves combine sunlight, water, and carbon dioxide to cook food and release oxygen!", "The fresh gas we breathe in."),
        FactItem("ICE", "States of Matter", "Solid, Liquid, Gas", "Ice is solid, drinking water is liquid, and steam from a kettle is gas.", "Count the three main states."),
        FactItem("MAG", "Magnet Poles", "Opposite poles attract", "North pulls South together, while North pushes North away!", "N and S love to stick."),
        FactItem("7", "Prism Rainbow", "Refraction", "Sunlight bends through raindrops or glass water to split into 7 rainbow colors!", "Bending of light waves."),
        FactItem("BIO", "Herbivores", "Plant-eating animals", "Cows, deer, rabbits, and elephants munch plants, grass, and leaves.", "Think of cows and elephants."),
        FactItem("BONE", "Human Skeleton", "206 bones", "An adult skeleton has 206 sturdy bones protecting organs and helping us stand.", "Just over two hundred."),
        FactItem("SND", "How Sound Travels", "Vibrations", "Plucking a guitar string makes tiny back-and-forth vibrations that travel through air.", "Shake-shake motion makes sound.")
    )

    private val gkFacts = listOf(
        FactItem("IND", "Capital of India", "New Delhi", "India is home to the Taj Mahal, vibrant festivals, and the capital New Delhi.", "Located in northern India."),
        FactItem("JPN", "Capital of Japan", "Tokyo", "Japan is called the Land of the Rising Sun; its flag has a red sun circle.", "Starts with T."),
        FactItem("FRA", "Capital of France", "Paris", "The sparkling Eiffel Tower rises high over the city of Paris.", "City of Lights."),
        FactItem("EGY", "Capital of Egypt", "Cairo", "Ancient pyramids and the Sphinx stand near Cairo beside the Nile River.", "Starts with C."),
        FactItem("GBR", "Capital of UK", "London", "Big Ben and double-decker red buses shine across London.", "On the River Thames."),
        FactItem("UAE", "Capital of UAE", "Abu Dhabi", "Abu Dhabi is the capital; Dubai also features the towering Burj Khalifa.", "Not Dubai — starts with A!"),
        FactItem("AIR", "First Powered Airplane", "Wright Brothers", "Orville and Wilbur Wright flew at Kitty Hawk in 1903.", "Two clever brothers!"),
        FactItem("CH", "Board Game Squares", "64 squares", "A chessboard is an 8 × 8 grid giving 64 black and white squares!", "Multiply 8 × 8."),
        FactItem("MT", "Highest Mountain", "Mount Everest", "Mount Everest rises 8,849 meters in the Himalayas.", "Found in Asia."),
        FactItem("RAD", "Nobel Scientist", "Marie Curie", "Marie Curie won two Nobel Prizes for pioneering discoveries in science.", "Famous woman scientist."),
        FactItem("GRV", "Gravity Story", "Isaac Newton", "Watching a falling apple helped Newton explain gravity pulling toward Earth.", "Starts with Isaac."),
        FactItem("CAN", "Maple Leaf Flag", "Canada", "Canada's red-and-white flag proudly displays a red maple leaf.", "In North America.")
    )

    private val computerFacts = listOf(
        FactItem("CPU", "Brain of Computer", "CPU", "The Central Processing Unit solves math, runs apps, and controls tasks.", "Three-letter brain name."),
        FactItem("SPC", "Long Space Key", "Spacebar", "The widest key on the bottom row inserts clean spaces between words.", "Widest key on the board."),
        FactItem("ENT", "New Line Key", "Enter", "Press Enter to start a new line or confirm a button click.", "Starts with E."),
        FactItem("BKS", "Erase Left Key", "Backspace", "Backspace removes the character right behind your blinking cursor.", "Moves back and erases."),
        FactItem("OUT", "Screen Display", "Monitor", "Monitors are output devices showing text, videos, and colorful games.", "Looks like a TV screen."),
        FactItem("PRT", "Paper Copy", "Printer", "A printer turns digital homework or art onto crisp paper sheets.", "Creates printed sheets."),
        FactItem("SAFE", "Personal Info Rule", "Never share online", "Keep your real name, address, phone, and school private at all times!", "Protect your privacy."),
        FactItem("EYE", "20-20-20 Eye Rule", "Rest eyes every 20 min", "Look 20 feet away for 20 seconds every 20 minutes to keep eyes happy!", "Healthy screen habit."),
        FactItem("DIR", "Organizing Work", "Folders", "Group drawings, stories, and photos neatly inside labeled folders.", "Like school binders."),
        FactItem("ALG", "Step-by-Step Guide", "Algorithm", "An algorithm is a clear numbered recipe telling a computer what to do.", "Starts with A."),
        FactItem("LP", "Repeat Command", "Loop", "Loops repeat steps automatically so programmers save time!", "Goes round and round."),
        FactItem("PSW", "Strong Password", "Mix letters & numbers", "Never share passwords with friends or strangers — keep them secret!", "Make it hard to guess.")
    )

    private val evsFacts = listOf(
        FactItem("20s", "Handwashing Time", "20 seconds", "Scrub palms, backs, and between fingers with soap for 20 full seconds!", "Sing Happy Birthday twice."),
        FactItem("3Rs", "Eco Promise", "Reduce, Reuse, Recycle", "Use less plastic, reuse jars, and recycle clean paper and cans.", "Three words starting with R."),
        FactItem("H₂O", "Saving Water", "Turn off the tap", "Shut the faucet while brushing teeth to save gallons of clean water daily.", "Simple bathroom habit."),
        FactItem("TR", "Why Plant Trees", "Clean air & shade", "Trees give oxygen, fruit, cool shade, and safe nests for birds.", "Green lung helpers."),
        FactItem("RED", "Red Traffic Light", "STOP", "Red means stop, yellow means wait carefully, green means go safely!", "Always check both ways."),
        FactItem("BIN", "Litter Rule", "Use a dustbin", "Keeping wrappers in bins protects rivers, pets, and neighborhood parks.", "Never toss on the ground."),
        FactItem("SLP", "Kids Sleep Goal", "9–11 hours", "Good sleep repairs growing bodies and sharpens memory for school.", "Between 9 and 11."),
        FactItem("SUN", "Clean Energy", "Solar power", "Solar panels turn bright sunlight into clean electricity with zero smoke!", "Comes from the Sun."),
        FactItem("CMP", "Green Waste", "Compost", "Fruit peels and dry leaves turn into rich soil food for gardens!", "Natural garden fertilizer."),
        FactItem("BAG", "Plastic-Free Swap", "Cloth bag", "Reusable cloth bags replace dozens of single-use plastic bags every month.", "Strong & washable.")
    )

    private val moralFacts = listOf(
        FactItem("PLS", "Asking Politely", "Please", "Saying 'Please' shows respect whenever you ask someone for help.", "First magic word."),
        FactItem("THX", "Showing Gratitude", "Thank You", "Always thank parents, teachers, helpers, and friends for kindness.", "Two grateful words."),
        FactItem("SRY", "After a Mistake", "Sorry", "Admitting a mistake with 'Sorry' heals feelings and rebuilds trust.", "Caring apology word."),
        FactItem("TRU", "Honesty Rule", "Tell the truth", "Even when scared, honesty makes you brave and earns lasting respect.", "Opposite of a lie."),
        FactItem("SHR", "Sharing Joy", "Share & take turns", "Sharing toys and books keeps play cheerful for every friend.", "Fairness in play."),
        FactItem("LST", "Good Listener", "Wait until they finish", "Listening kindly without interrupting shows true respect!", "Use two ears first."),
        FactItem("TID", "Daily Discipline", "Tidy your desk", "Packing your bag at night keeps mornings peaceful and stress-free.", "Evening habit."),
        FactItem("EMP", "Empathy", "Care for others' feelings", "Ask a quiet classmate if they would like to play together!", "Put yourself in their shoes."),
        FactItem("PET", "Animal Kindness", "Gentle & caring", "Give animals fresh water, kind voices, and safe space.", "Never tease creatures."),
        FactItem("TM", "Teamwork", "Help each other", "Teams win more smiles when everyone contributes and cheers teammates!", "Together is stronger.")
    )

    private val historyGeoFacts = listOf(
        FactItem("7", "Continents Count", "7 continents", "Asia, Africa, Europe, North America, South America, Australia, Antarctica.", "Count from Asia to icy pole."),
        FactItem("5", "Oceans Count", "5 oceans", "Pacific, Atlantic, Indian, Southern, and Arctic cover over 70% of Earth!", "One hand of fingers."),
        FactItem("PAC", "Biggest Ocean", "Pacific Ocean", "The Pacific is the widest and deepest ocean on our blue planet.", "Starts with P."),
        FactItem("ASI", "Largest Continent", "Asia", "Asia holds over half the world's people and Mount Everest!", "Starts with A."),
        FactItem("EST", "Sunrise Direction", "East", "The Sun rises in the East every morning and sets in the West.", "Opposite of West."),
        FactItem("NIL", "Ancient Egypt River", "Nile River", "Egypt's ancient farms and pyramids thrived along the fertile Nile.", "Flows north in Africa."),
        FactItem("IND", "Planned Ancient Cities", "Indus Valley", "Mohenjo-daro and Harappa built neat brick streets and water drains long ago.", "In South Asia."),
        FactItem("GRC", "First Olympic Games", "Ancient Greece", "Athletes gathered in Olympia every four years in ancient Greece!", "Starts with G."),
        FactItem("PER", "Rose-Red Wonder", "Petra", "Petra's grand temples were carved straight into pink desert rock.", "In Jordan."),
        FactItem("INC", "Cloud City", "Machu Picchu", "Built high atop green Andean mountains in Peru!", "In South America.")
    )

    private val artFacts = listOf(
        FactItem("ORG", "Red + Yellow =", "Orange", "Two sunny primary colors blend into warm glowing Orange!", "Fruit color!"),
        FactItem("GRN", "Blue + Yellow =", "Green", "Mix cool Blue with sunny Yellow to paint fresh leafy Green!", "Color of trees & grass."),
        FactItem("PUR", "Red + Blue =", "Purple", "Blend Red and Blue together for royal berry Purple!", "Color of grapes."),
        FactItem("7", "Rainbow Colors", "7 (VIBGYOR)", "Violet, Indigo, Blue, Green, Yellow, Orange, and Red!", "Same as days in a week."),
        FactItem("WRM", "Warm Colors", "Red, Orange, Yellow", "Warm hues remind us of sunshine, cozy campfires, and joy!", "Feel bright & sunny."),
        FactItem("COL", "Cool Colors", "Blue, Green, Purple", "Cool hues feel peaceful like lakes, forest shade, and twilight!", "Feel calm & breezy."),
        FactItem("CAT", "Shape Drawing", "Circle + Triangles", "Start with a circle head and add two pointy triangle ears!", "Simple geometric shapes."),
        FactItem("SHD", "3D Depth Trick", "Light & Shadow", "Keep the side facing the sun bright, and shade the opposite side gently.", "Darker on away side."),
        FactItem("ORG", "Paper Folding Art", "Origami", "Origami is the joyful Japanese art of folding flat paper into shapes!", "Starts with O."),
        FactItem("WHT", "Making Tints", "Add White", "Adding White to any paint makes a softer pastel tint (Red + White = Pink!).", "Lightest color on palette.")
    )

    private fun factsFor(subj: SubjectId): List<FactItem> = when (subj) {
        SubjectId.SCIENCE -> scienceFacts
        SubjectId.GK -> gkFacts
        SubjectId.COMPUTER -> computerFacts
        SubjectId.EVS -> evsFacts
        SubjectId.MORAL -> moralFacts
        SubjectId.HISTORY_GEO -> historyGeoFacts
        SubjectId.ART -> artFacts
        else -> gkFacts
    }

    fun topicsFor(subj: SubjectId): List<TopicDef> = when (subj) {
        SubjectId.SCIENCE -> scienceTopics
        SubjectId.GK -> gkTopics
        SubjectId.COMPUTER -> computerTopics
        SubjectId.EVS -> evsTopics
        SubjectId.MORAL -> moralTopics
        SubjectId.HISTORY_GEO -> historyGeoTopics
        SubjectId.ART -> artTopics
        else -> emptyList()
    }

    fun lessonsFor(topic: TopicDef): List<ExpandedLesson> {
        val bank = factsFor(topic.subjectId)
        val base = (topic.order - 1) * 2
        val angles = listOf("Big Idea", "Key Fact", "Closer Look", "Real-World Example", "Did You Know?", "Compare & Contrast", "How It Works", "Practice Challenge", "Daily Habit / Use", "Quick Review")
        return (1..topic.lessonCount).map { n ->
            val f = bank[(base + n - 1) % bank.size]
            val f2 = bank[(base + n + 2) % bank.size]
            ExpandedLesson(
                id = "${topic.id}_l_$n",
                topicId = topic.id,
                subjectId = topic.subjectId,
                lessonNumber = n,
                title = "${f.title} — ${angles[(n - 1) % angles.size]}",
                ageLevel = if (n <= 3) AgeLevel.BEGINNER else if (n <= 7) AgeLevel.INTERMEDIATE else AgeLevel.ADVANCED,
                symbol = f.badge,
                summary = "${topic.title} • Core answer: ${f.answer}",
                keyConcept = f.fact,
                examples = listOf(
                    "Key Fact: ${f.title} → ${f.answer}",
                    "Connected Idea: ${f2.title} → ${f2.answer}",
                    "Memory Hint: ${f.hint}",
                    "Explain this concept in your own words to a parent or friend!"
                ),
                activityTip = "Try answering the 10 practice questions right below to earn bonus stars!",
                speakText = "${topic.title}. ${f.title}: ${f.answer}. ${f.fact}"
            )
        }
    }

    fun questionsFor(topic: TopicDef, count: Int = 10, seedOffset: Int = 0): List<ExpandedQuestion> {
        val bank = factsFor(topic.subjectId)
        val safeCount = count.coerceIn(10, 20)
        val base = (topic.order - 1) + seedOffset
        val out = mutableListOf<ExpandedQuestion>()
        val used = mutableSetOf<String>()
        var step = 0
        while (out.size < safeCount && step < safeCount * 5) {
            val idx = base + step
            val f = bank[idx % bank.size]
            val mode = step % 2
            val prompt = if (mode == 0) {
                "[${topic.title}] ${f.title}: which answer is correct?"
            } else {
                "[${topic.title}] Which topic clue matches '${f.answer}'?"
            }
            if (used.add(prompt)) {
                val (opts, cIdx) = if (mode == 0) {
                    makeStringOptions(f.answer, bank.map { it.answer }, idx)
                } else {
                    makeStringOptions(f.title, bank.map { it.title }, idx)
                }
                out.add(
                    ExpandedQuestion(
                        id = "${topic.id}_q_$idx",
                        subjectId = topic.subjectId,
                        topicId = topic.id,
                        prompt = prompt,
                        options = opts,
                        correctIndex = cIdx,
                        hint = f.hint,
                        explanation = "${f.title} → ${f.answer}. ${f.fact}",
                        ageLevel = if (step < 4) AgeLevel.BEGINNER else if (step < 8) AgeLevel.INTERMEDIATE else AgeLevel.ADVANCED,
                        symbolHint = f.badge
                    )
                )
            }
            step++
        }
        return out
    }
}
