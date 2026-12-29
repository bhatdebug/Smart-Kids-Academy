package com.example.data.curriculum.expanded

import com.example.data.model.AgeLevel
import com.example.data.model.SubjectId
import kotlin.math.abs

/**
 * Complete 20-chapter Mathematics curriculum:
 * Counting 1–1000, Addition, Subtraction, Multiplication, Division, Tables 1–20,
 * Fractions (all 12 required sub-topics!), Decimals, Percentages, Geometry, Shapes,
 * Measurements, Time, Money, Word Problems, Place Value, Patterns, Factors & Multiples,
 * Area & Perimeter, and Data & Graphs.
 */
object MathsExpandedEngine {

    val topics: List<TopicDef> = listOf(
        TopicDef("math_counting", SubjectId.MATHS, 1, "Counting 1–1000", "Forward, backward, skip counting & number names", "123", AgeLevel.BEGINNER),
        TopicDef("math_place_value", SubjectId.MATHS, 2, "Place Value & Rounding", "Ones, tens, hundreds, expanded form & rounding", "HTU", AgeLevel.INTERMEDIATE),
        TopicDef("math_addition", SubjectId.MATHS, 3, "Addition", "Single-digit, carry-over, mental sums & 3-digit", "+", AgeLevel.BEGINNER),
        TopicDef("math_subtraction", SubjectId.MATHS, 4, "Subtraction", "Take away, regrouping, number line & differences", "−", AgeLevel.BEGINNER),
        TopicDef("math_multiplication", SubjectId.MATHS, 5, "Multiplication", "Equal groups, arrays, 2-digit & properties", "×", AgeLevel.INTERMEDIATE),
        TopicDef("math_division", SubjectId.MATHS, 6, "Division", "Fair sharing, remainders & inverse facts", "÷", AgeLevel.INTERMEDIATE),
        TopicDef("math_tables", SubjectId.MATHS, 7, "Tables 1–20", "Complete rhythmic mastery of times tables 1 to 20", "1×20", AgeLevel.INTERMEDIATE),
        TopicDef("math_fractions", SubjectId.MATHS, 8, "Fractions Mastery", "All 12 fraction skills: ½, ¼, ops, mixed & decimals", "½", AgeLevel.INTERMEDIATE, lessonCount = 12, quizCount = 15),
        TopicDef("math_decimals", SubjectId.MATHS, 9, "Decimals", "Tenths, hundredths, comparing & adding decimals", "0.5", AgeLevel.ADVANCED),
        TopicDef("math_percentages", SubjectId.MATHS, 10, "Percentages", "Out of 100, discounts, marks & conversions", "%", AgeLevel.ADVANCED),
        TopicDef("math_shapes", SubjectId.MATHS, 11, "Shapes (2D & 3D)", "Sides, corners, faces, edges & symmetry", "▲", AgeLevel.BEGINNER),
        TopicDef("math_geometry", SubjectId.MATHS, 12, "Geometry", "Lines, rays, angles, triangles & polygons", "∠", AgeLevel.ADVANCED),
        TopicDef("math_area_perimeter", SubjectId.MATHS, 13, "Area & Perimeter", "Boundary lengths & square-unit space", "m²", AgeLevel.ADVANCED),
        TopicDef("math_measurements", SubjectId.MATHS, 14, "Measurements", "Length, mass, capacity & metric conversion", "cm", AgeLevel.INTERMEDIATE),
        TopicDef("math_time", SubjectId.MATHS, 15, "Time & Calendar", "Clocks, AM/PM, elapsed time, weeks & months", "3:15", AgeLevel.INTERMEDIATE),
        TopicDef("math_money", SubjectId.MATHS, 16, "Money Calculations", "Coins, notes, shopping totals & change", "$/₹", AgeLevel.INTERMEDIATE),
        TopicDef("math_patterns", SubjectId.MATHS, 17, "Number Patterns", "Growing rules, sequences, odd & even numbers", "2,4", AgeLevel.BEGINNER),
        TopicDef("math_factors", SubjectId.MATHS, 18, "Factors & Multiples", "Prime numbers, LCM, HCF & divisibility rules", "LCM", AgeLevel.ADVANCED),
        TopicDef("math_data", SubjectId.MATHS, 19, "Data & Bar Graphs", "Tally marks, pictographs, averages & reading charts", "BAR", AgeLevel.INTERMEDIATE),
        TopicDef("math_word_problems", SubjectId.MATHS, 20, "Word Problems Lab", "Real-life multi-step stories across all operations", "?", AgeLevel.ADVANCED)
    )

    private val fractionSubTopics = listOf(
        Triple("What Are Fractions?", "Equal parts of a whole", "A fraction shows equal slices of one whole pizza, cake, or chocolate bar. All pieces MUST be the exact same size!"),
        Triple("Half and Whole (½ & 1)", "Two equal parts make one whole", "Split 1 whole into 2 equal parts — each part is one half (½). Put 2 halves together (½ + ½) and you get 1 whole!"),
        Triple("One-Quarter (¼)", "Four equal parts make one whole", "Cut a circle into 4 equal quarters. Each slice is ¼! Two quarters (2/4) equal one half (½), and 4 quarters make 1 whole."),
        Triple("Numerator & Denominator", "Top part vs bottom part", "The top number (Numerator) counts how many slices you take. The bottom number (Denominator) counts total equal slices in the whole."),
        Triple("Equivalent Fractions", "Same value, different look", "Multiply or divide top and bottom by the same number! Example: 1/2 = 2/4 = 3/6 = 4/8 = 5/10."),
        Triple("Comparing Fractions", "Which fraction is bigger?", "With the same bottom number, bigger top wins (5/8 > 3/8). With the same top number, smaller bottom wins (1/3 > 1/6)!"),
        Triple("Adding Fractions", "Like & unlike denominators", "When bottoms match, add the tops and keep the bottom: 2/7 + 3/7 = 5/7. When different, make equivalent fractions first!"),
        Triple("Subtracting Fractions", "Taking away equal parts", "With matching bottoms, subtract tops: 5/6 − 2/6 = 3/6 = 1/2. For unlike bottoms, match them first: 3/4 − 1/2 = 1/4."),
        Triple("Multiplying Fractions", "Top × Top, Bottom × Bottom", "Multiply straight across! Example: 2/3 × 3/4 = 6/12 = 1/2. Multiplying by a proper fraction makes a smaller piece!"),
        Triple("Dividing Fractions", "Keep • Change • Flip (KCF)", "Keep the first fraction, Change ÷ to ×, and Flip the second fraction! Example: 1/2 ÷ 1/4 = 1/2 × 4/1 = 2."),
        Triple("Mixed Numbers & Improper", "Whole numbers + fractions", "A mixed number has a whole part and a fraction, like 2½. Convert: (2×2+1)/2 = 5/2! Divide 7 ÷ 3 = 2 remainder 1 → 2⅓."),
        Triple("Fraction to Decimal", "Divide top by bottom", "Divide the numerator by the denominator! Key facts: ½ = 0.5, ¼ = 0.25, ¾ = 0.75, 1/5 = 0.2, 1/10 = 0.1, 1/8 = 0.125.")
    )

    fun lessonsFor(topic: TopicDef): List<ExpandedLesson> {
        if (topic.id == "math_fractions") {
            return fractionSubTopics.mapIndexed { idx, (title, sub, concept) ->
                val examples = when (idx) {
                    0 -> listOf("1 cookie shared by 2 kids → each gets ½", "3 of 5 balloons are red → 3/5", "A bar has 8 equal squares, 3 eaten → 3/8", "Unequal slices are NOT proper fractions!")
                    1 -> listOf("½ of 10 apples = 5 apples", "½ + ½ = 1 whole pie", "½ of 24 stars = 12 stars", "Half an hour = 30 minutes")
                    2 -> listOf("¼ of 12 marbles = 3 marbles", "¼ of 16 cookies = 4 cookies", "¼ + ¼ = 2/4 = ½", "15 minutes = ¼ of an hour")
                    3 -> listOf("In 3/7 → Numerator = 3, Denominator = 7", "In 5/9 → 5 shaded out of 9 equal parts", "In 1/4 → 1 is top, 4 is bottom", "If numerator = denominator (5/5), value is 1!")
                    4 -> listOf("1/2 = 2/4 = 3/6 = 5/10", "1/3 = 2/6 = 3/9 = 4/12", "2/5 = 4/10 = 6/15", "Simplify 6/8 ÷ 2 = 3/4")
                    5 -> listOf("5/8 > 3/8 (same denominator 8)", "1/2 > 1/4 (halves are larger than quarters!)", "2/3 > 1/2 (cross-multiply: 4 > 3)", "3/6 = 1/2 (both equal half!)")
                    6 -> listOf("1/5 + 2/5 = 3/5", "2/8 + 4/8 = 6/8 = 3/4", "1/2 + 1/4 = 2/4 + 1/4 = 3/4", "1/3 + 1/6 = 2/6 + 1/6 = 3/6 = ½")
                    7 -> listOf("4/5 − 1/5 = 3/5", "7/8 − 3/8 = 4/8 = ½", "3/4 − 1/4 = 2/4 = ½", "5/6 − 1/2 = 5/6 − 3/6 = 2/6 = 1/3")
                    8 -> listOf("1/2 × 1/3 = 1/6", "2/3 × 3/5 = 6/15 = 2/5", "3/4 × 8 = 24/4 = 6", "2/5 × 1/2 = 2/10 = 1/5")
                    9 -> listOf("1/2 ÷ 1/4 = 1/2 × 4/1 = 2", "3/4 ÷ 1/2 = 3/4 × 2/1 = 3/2 = 1½", "2/3 ÷ 2/3 = 1", "4 ÷ 1/2 = 4 × 2 = 8")
                    10 -> listOf("1½ = 3/2 (1×2+1 over 2)", "2¼ = 9/4 (2×4+1 over 4)", "7/3 = 2⅓ (7 ÷ 3 = 2 R1)", "11/4 = 2¾ (11 ÷ 4 = 2 R3)")
                    else -> listOf("1/2 = 1 ÷ 2 = 0.5", "1/4 = 1 ÷ 4 = 0.25", "3/4 = 3 ÷ 4 = 0.75", "3/5 = 6/10 = 0.6")
                }
                ExpandedLesson(
                    id = "math_frac_l_${idx + 1}",
                    topicId = topic.id,
                    subjectId = SubjectId.MATHS,
                    lessonNumber = idx + 1,
                    title = title,
                    ageLevel = if (idx < 4) AgeLevel.BEGINNER else if (idx < 8) AgeLevel.INTERMEDIATE else AgeLevel.ADVANCED,
                    symbol = listOf("½", "1=2×½", "¼", "N/D", "½=2/4", "> <", "+", "−", "×", "÷", "2½", "0.5")[idx],
                    summary = sub,
                    keyConcept = concept,
                    examples = examples,
                    activityTip = "Fold a strip of paper into equal sections and shade the parts shown in this lesson!",
                    speakText = "$title. $concept Example: ${examples.first()}."
                )
            }
        }

        return (1..topic.lessonCount).map { n ->
            buildGenericMathsLesson(topic, n)
        }
    }

    private fun buildGenericMathsLesson(topic: TopicDef, n: Int): ExpandedLesson {
        val level = if (n <= 3) AgeLevel.BEGINNER else if (n <= 7) AgeLevel.INTERMEDIATE else AgeLevel.ADVANCED
        return when (topic.id) {
            "math_counting" -> {
                val start = (n - 1) * 100 + 1
                val end = n * 100
                ExpandedLesson(
                    id = "${topic.id}_l_$n", topicId = topic.id, subjectId = SubjectId.MATHS, lessonNumber = n,
                    title = "Counting $start to $end", ageLevel = level, symbol = "$start–$end",
                    summary = "Master number order & skip counting in the $start–$end block",
                    keyConcept = "Numbers grow by 1 each step forward and shrink by 1 backward. Grouping by tens helps you count all the way to 1,000 smoothly!",
                    examples = listOf(
                        "Forward: $start, ${start + 1}, ${start + 2}, ${start + 3}, ${start + 4}",
                        "Skip by 5s: ${start + 4}, ${start + 9}, ${start + 14}, ${start + 19}",
                        "Skip by 10s: ${start + 9}, ${start + 19}, ${start + 29}, ${start + 39}",
                        "Milestone: halfway is ${start + 49}, finish at $end!"
                    ),
                    activityTip = "Clap aloud every time you count a multiple of 10 between $start and $end.",
                    speakText = "Counting from $start to $end. Let's count: $start, ${start + 1}, ${start + 2}, ${start + 3}, ${start + 4}!"
                )
            }
            "math_tables" -> {
                val tA = (n * 2 - 1).coerceAtMost(19)
                val tB = (n * 2).coerceAtMost(20)
                ExpandedLesson(
                    id = "${topic.id}_l_$n", topicId = topic.id, subjectId = SubjectId.MATHS, lessonNumber = n,
                    title = "Times Tables of $tA & $tB", ageLevel = level, symbol = "${tA} & ${tB}",
                    summary = "Fast patterns and skip-count chants for $tA× and $tB×",
                    keyConcept = "Multiplication is repeated addition! Knowing Tables $tA and $tB makes division, fractions, and shopping super fast.",
                    examples = listOf(
                        "$tA×1=$tA, $tA×2=${tA * 2}, $tA×3=${tA * 3}, $tA×4=${tA * 4}, $tA×5=${tA * 5}",
                        "$tA×6=${tA * 6}, $tA×7=${tA * 7}, $tA×8=${tA * 8}, $tA×9=${tA * 9}, $tA×10=${tA * 10}",
                        "$tB×1=$tB, $tB×2=${tB * 2}, $tB×3=${tB * 3}, $tB×4=${tB * 4}, $tB×5=${tB * 5}",
                        "$tB×6=${tB * 6}, $tB×7=${tB * 7}, $tB×8=${tB * 8}, $tB×9=${tB * 9}, $tB×10=${tB * 10}"
                    ),
                    activityTip = "Recite table of $tB forwards and then try saying every second product!",
                    speakText = "Table of $tA: $tA times 2 is ${tA * 2}, $tA times 3 is ${tA * 3}, $tA times 4 is ${tA * 4}."
                )
            }
            "math_addition" -> {
                val a = n * 4 + 3
                val b = n * 3 + 2
                ExpandedLesson(
                    id = "${topic.id}_l_$n", topicId = topic.id, subjectId = SubjectId.MATHS, lessonNumber = n,
                    title = "Addition Strategy #$n: Sums to ${a + b + 10}", ageLevel = level, symbol = "+$n",
                    summary = if (n <= 4) "Counting on & doubles facts" else if (n <= 7) "Making 10s & carry-over sums" else "Multi-digit & mental addition",
                    keyConcept = "Break numbers into tens and ones to add quickly! Changing order (a + b = b + a) never changes the sum.",
                    examples = listOf("$a + $b = ${a + b}", "${a + 10} + $b = ${a + 10 + b}", "${n * 5} + ${n * 2} = ${n * 7}", "Double check: ${a + b} − $b = $a!"),
                    activityTip = "Add the ones digit first, then carry any 10 into the tens column!",
                    speakText = "Addition lesson $n. For example, $a plus $b equals ${a + b}."
                )
            }
            "math_subtraction" -> {
                val big = n * 12 + 15
                val small = n * 4 + 6
                ExpandedLesson(
                    id = "${topic.id}_l_$n", topicId = topic.id, subjectId = SubjectId.MATHS, lessonNumber = n,
                    title = "Subtraction Strategy #$n: Differences", ageLevel = level, symbol = "−$n",
                    summary = if (n <= 4) "Counting back on a number line" else if (n <= 7) "Borrowing & regrouping tens" else "3-digit differences & checks",
                    keyConcept = "Subtraction finds how many are left or the gap between two numbers. Always verify your answer by adding back!",
                    examples = listOf("$big − $small = ${big - small}", "${big + 5} − 10 = ${big - 5}", "${n * 10} − ${n * 3} = ${n * 7}", "Check: ${big - small} + $small = $big"),
                    activityTip = "Think: 'What do I add to $small to reach $big?'",
                    speakText = "Subtraction lesson $n. $big minus $small equals ${big - small}."
                )
            }
            "math_multiplication" -> {
                val x = n + 2
                val y = n + 4
                ExpandedLesson(
                    id = "${topic.id}_l_$n", topicId = topic.id, subjectId = SubjectId.MATHS, lessonNumber = n,
                    title = "Multiplying Groups — Set $n ($x×)", ageLevel = level, symbol = "×$x",
                    summary = "Arrays, repeated addition & commutative pairs",
                    keyConcept = "$x × $y means $x equal groups of $y objects! Notice that $x × $y always equals $y × $x.",
                    examples = listOf("$x × $y = ${x * y}", "$x × 10 = ${x * 10}", "$x × 11 = ${x * 11}", "Area model: $x rows of $y dots = ${x * y} dots"),
                    activityTip = "Draw $x rows with $y stars in each row to see multiplication visually!",
                    speakText = "$x times $y equals ${x * y}."
                )
            }
            "math_division" -> {
                val div = n + 1
                val quot = n + 3
                val total = div * quot
                ExpandedLesson(
                    id = "${topic.id}_l_$n", topicId = topic.id, subjectId = SubjectId.MATHS, lessonNumber = n,
                    title = "Fair Sharing by $div (Division #$n)", ageLevel = level, symbol = "÷$div",
                    summary = "Equal groups, inverse facts & remainders",
                    keyConcept = "Division splits a total into equal groups! Every division matches a multiplication: $total ÷ $div = $quot because $div × $quot = $total.",
                    examples = listOf("$total ÷ $div = $quot", "${total + div} ÷ $div = ${quot + 1}", "${total + 1} ÷ $div = $quot R1", "Check: $quot × $div = $total"),
                    activityTip = "Use beads or coins and deal them one-by-one into $div bowls!",
                    speakText = "$total divided by $div equals $quot."
                )
            }
            "math_decimals" -> {
                val t = n
                ExpandedLesson(
                    id = "${topic.id}_l_$n", topicId = topic.id, subjectId = SubjectId.MATHS, lessonNumber = n,
                    title = listOf("Tenths (0.1)", "Hundredths (0.01)", "Reading Decimals", "Comparing Decimals", "Ordering Decimals", "Adding Decimals", "Subtracting Decimals", "Multiplying by 10/100", "Rounding Decimals", "Money & Decimals")[n - 1],
                    ageLevel = level, symbol = "0.$t",
                    summary = "Master decimal place values & real-world uses",
                    keyConcept = "The decimal point separates whole numbers on the left from parts smaller than 1 (tenths, hundredths) on the right!",
                    examples = listOf("0.$t = $t/10", "0.$t + 0.2 = ${"%.1f".format(t / 10.0 + 0.2)}", "${t}.5 − 0.3 = ${"%.1f".format(t + 0.2)}", "0.$t × 10 = $t.0"),
                    activityTip = "Line up the decimal points vertically before adding or subtracting!",
                    speakText = "Decimal lesson $n. Zero point $t equals $t tenths."
                )
            }
            "math_percentages" -> {
                val pct = listOf(10, 20, 25, 50, 75, 100, 5, 15, 30, 40)[n - 1]
                val base = 200
                val result = (base * pct) / 100
                ExpandedLesson(
                    id = "${topic.id}_l_$n", topicId = topic.id, subjectId = SubjectId.MATHS, lessonNumber = n,
                    title = "Finding $pct% of Numbers", ageLevel = level, symbol = "$pct%",
                    summary = "Per cent means 'out of 100'!",
                    keyConcept = "$pct% = $pct/100 = ${"%.2f".format(pct / 100.0)}. Percentages help calculate school marks, discounts, and battery levels!",
                    examples = listOf("$pct% of 100 = $pct", "$pct% of 200 = $result", "$pct% of 400 = ${result * 2}", "Fraction form: ${formatFrac(pct, 100)}"),
                    activityTip = "Find 10% first by dividing by 10, then build other percentages from it!",
                    speakText = "$pct percent of 200 equals $result."
                )
            }
            else -> {
                val subTitles = fallbackSubTitles(topic.id)
                val title = subTitles[(n - 1) % subTitles.size]
                ExpandedLesson(
                    id = "${topic.id}_l_$n", topicId = topic.id, subjectId = SubjectId.MATHS, lessonNumber = n,
                    title = title, ageLevel = level, symbol = topic.badgeSymbol,
                    summary = "${topic.subtitle} — Step $n of ${topic.lessonCount}",
                    keyConcept = conceptForTopic(topic.id, n),
                    examples = examplesForTopic(topic.id, n),
                    activityTip = "Look around your room or notebook and spot 2 real examples of '$title'!",
                    speakText = "${topic.title}. $title. ${conceptForTopic(topic.id, n)}"
                )
            }
        }
    }

    private fun fallbackSubTitles(topicId: String): List<String> = when (topicId) {
        "math_place_value" -> listOf("Ones & Tens", "Hundreds Place", "Thousands Place", "Expanded Form", "Standard Form", "Comparing Numbers", "Ascending Order", "Descending Order", "Rounding to Nearest 10", "Rounding to Nearest 100")
        "math_shapes" -> listOf("Circles & Ovals", "Triangles", "Squares & Rectangles", "Pentagons & Hexagons", "Symmetry Lines", "Cubes & Cuboids", "Spheres & Cylinders", "Cones & Pyramids", "Faces, Edges & Vertices", "Shapes in Everyday Life")
        "math_geometry" -> listOf("Points & Line Segments", "Lines & Rays", "Parallel & Perpendicular", "Right Angles (90°)", "Acute Angles (<90°)", "Obtuse Angles (>90°)", "Types of Triangles", "Quadrilaterals", "Polygons & Circles", "Using a Protractor")
        "math_area_perimeter" -> listOf("What is Perimeter?", "Perimeter of a Square", "Perimeter of a Rectangle", "What is Area?", "Counting Unit Squares", "Area of a Square", "Area of a Rectangle", "Area of a Triangle", "Same Area, Different Shapes", "Garden Fence Puzzles")
        "math_measurements" -> listOf("Centimeters & Meters", "Meters & Kilometers", "Non-Standard Length", "Grams & Kilograms", "Comparing Weights", "Milliliters & Liters", "Capacity at Home", "Temperature (°C)", "Reading a Ruler", "Metric Word Problems")
        "math_time" -> listOf("Hours on a Clock", "O'Clock Times", "Half Past (:30)", "Quarter Past (:15)", "Quarter To (:45)", "Counting Minutes by 5s", "AM vs PM", "Elapsed Time", "Days & Weeks", "Months & Leap Years")
        "math_money" -> listOf("Recognizing Coins", "Recognizing Notes", "Adding Small Prices", "Making Equal Amounts", "Shopping Totals", "Calculating Change", "Saving in a Piggy Bank", "Comparing Best Deals", "Receipts & Budgets", "Money Word Problems")
        "math_patterns" -> listOf("AB Color Patterns", "Skip Count by 2s", "Skip Count by 5s", "Skip Count by 10s", "Odd & Even Numbers", "Growing +n Rules", "Shrinking −n Rules", "Doubling Patterns", "Square Numbers", "Missing Number Puzzles")
        "math_factors" -> listOf("What Are Factors?", "Factor Pairs", "What Are Multiples?", "Prime vs Composite", "Divisible by 2, 5 & 10", "Divisible by 3 & 9", "Common Factors", "Highest Common Factor", "Least Common Multiple", "Factor Tree Practice")
        "math_data" -> listOf("Sorting Objects", "Tally Marks", "Reading Pictographs", "Reading Bar Graphs", "Making a Bar Chart", "Finding the Maximum", "Finding the Difference", "Finding the Mean/Average", "Line Graph Trends", "Survey Projects")
        else -> listOf("1-Step Addition Stories", "1-Step Subtraction Stories", "Equal Group Stories", "Fair Sharing Stories", "Shopping Stories", "Time & Travel Stories", "Fraction Pizza Stories", "Area & Fence Stories", "2-Step Mixed Stories", "Logic Challenge Stories")
    }

    private fun conceptForTopic(topicId: String, n: Int): String = when (topicId) {
        "math_place_value" -> "Every digit's value depends on its place! In ${n * 123 + 4}, the hundreds digit represents hundreds, tens represents tens, and ones represents singles."
        "math_shapes" -> "2D shapes lie flat (like a drawn square); 3D shapes pop out and hold space (like a dice cube or soccer sphere)!"
        "math_geometry" -> "Angles measure how wide two rays open from a corner vertex. A right angle forms a crisp L-shape measuring exactly 90°."
        "math_area_perimeter" -> "Perimeter walks AROUND the edge (add all sides). Area covers the INSIDE flat space (multiply length × width for rectangles)!"
        "math_measurements" -> "Metric units grow by tens and thousands: 100 cm = 1 m, 1000 m = 1 km, 1000 g = 1 kg, and 1000 mL = 1 L."
        "math_time" -> "There are 60 seconds in 1 minute, 60 minutes in 1 hour, 24 hours in 1 day, and 12 months in 1 year!"
        "math_money" -> "Total cost adds every item together. Change returned = Amount Paid − Total Cost!"
        "math_patterns" -> "Look at the jump between neighbors! Finding the constant rule lets you predict the very next number with ease."
        "math_factors" -> "Factors divide a number evenly with 0 remainder. Multiples are the skip-count answers in that number's times table!"
        "math_data" -> "Charts turn big lists of numbers into clear pictures so you can spot the most popular, least popular, and average values fast."
        else -> "Follow the 4 steps: 1) Read slowly, 2) Circle the numbers, 3) Choose +, −, ×, or ÷, 4) Solve and check if the answer makes sense!"
    }

    private fun examplesForTopic(topicId: String, n: Int): List<String> = when (topicId) {
        "math_place_value" -> listOf("${n}45 = ${n}00 + 40 + 5", "Round ${n * 10 + 3} → ${n * 10}", "Round ${n * 10 + 8} → ${(n + 1) * 10}", "${n}82 > ${n}28")
        "math_shapes" -> listOf("Triangle: 3 sides, 3 corners", "Rectangle: 4 sides, opposite equal", "Cube: 6 flat faces, 12 edges, 8 vertices", "Hexagon: 6 sides (like honeycomb!)")
        "math_geometry" -> listOf("Right angle = 90° (book corner)", "Acute angle = 45° (sharp slice)", "Obtuse angle = 120° (wide fan)", "Straight line = 180°")
        "math_area_perimeter" -> listOf("Square side ${n + 2}: P = ${4 * (n + 2)}", "Square side ${n + 2}: A = ${(n + 2) * (n + 2)}", "Rect ${n + 3}×4: P = ${2 * (n + 7)}", "Rect ${n + 3}×4: A = ${4 * (n + 3)}")
        "math_measurements" -> listOf("$n m = ${n * 100} cm", "$n kg = ${n * 1000} g", "$n L = ${n * 1000} mL", "${n * 2} km = ${n * 2000} m")
        "math_time" -> listOf("${(n % 12) + 1}:00 = o'clock", "${(n % 12) + 1}:15 = quarter past", "${(n % 12) + 1}:30 = half past", "2 hours = 120 minutes")
        "math_money" -> listOf("Book $${n + 5} + Pen $3 = $${n + 8}", "Pay $20 for $${n + 4} → Change $${16 - n.coerceAtMost(15)}", "4 coins of 25¢ = $1.00", "3 notes of 10 = 30")
        "math_patterns" -> listOf("2, 4, 6, 8, 10 (+2 rule)", "${n}, ${n + 5}, ${n + 10}, ${n + 15} (+5)", "1, 2, 4, 8, 16 (×2 rule)", "Odd: 1,3,5,7 • Even: 2,4,6,8")
        "math_factors" -> listOf("Factors of 12: 1, 2, 3, 4, 6, 12", "First 4 multiples of ${n + 2}: ${n + 2}, ${(n + 2) * 2}, ${(n + 2) * 3}, ${(n + 2) * 4}", "Prime: 2, 3, 5, 7, 11, 13", "HCF(12,18)=6 • LCM(4,6)=12")
        "math_data" -> listOf("|||| = 4 tallies; cross 5th = 5", "Mean of 4, 6, 8 = (4+6+8)÷3 = 6", "1 star = 2 kids → 4 stars = 8 kids", "Max minus Min = Range")
        else -> listOf("Ria has ${n * 4} apples & picks ${n * 2} more → ${n * 6}", "Box of 24 toys shared by 4 kids → 6 each", "${n + 3} trays × 5 buns = ${(n + 3) * 5} buns", "Had 50 stars, spent ${n * 3} → ${50 - n * 3} left")
    }

    /**
     * Generates 10–20 guaranteed-unique questions with step-by-step hints and explanations.
     */
    fun questionsFor(topic: TopicDef, count: Int = 10, seedOffset: Int = 0): List<ExpandedQuestion> {
        val safeCount = count.coerceIn(10, 20)
        val out = mutableListOf<ExpandedQuestion>()
        val usedPrompts = mutableSetOf<String>()
        var step = 0
        while (out.size < safeCount && step < safeCount * 4) {
            val idx = step + seedOffset
            val q = generateQuestion(topic, idx)
            if (usedPrompts.add(q.prompt)) {
                out.add(q)
            }
            step++
        }
        return out
    }

    private fun generateQuestion(topic: TopicDef, idx: Int): ExpandedQuestion {
        val level = if (idx % 3 == 0) AgeLevel.BEGINNER else if (idx % 3 == 1) AgeLevel.INTERMEDIATE else AgeLevel.ADVANCED
        return when (topic.id) {
            "math_fractions" -> generateFractionQuestion(topic, idx)
            "math_counting" -> {
                val base = (idx * 37 % 850) + 12
                val stepVal = listOf(1, 2, 5, 10)[idx % 4]
                val ans = base + stepVal * 3
                val (opts, cIdx) = makeNumericOptions(ans, idx, 1)
                ExpandedQuestion(
                    id = "${topic.id}_q_$idx", subjectId = SubjectId.MATHS, topicId = topic.id,
                    prompt = "What comes next: $base, ${base + stepVal}, ${base + stepVal * 2}, ___ ?",
                    options = opts, correctIndex = cIdx,
                    hint = "Look at the jump between the first two numbers: it goes up by +$stepVal each time!",
                    explanation = "Add $stepVal to ${base + stepVal * 2}: ${base + stepVal * 2} + $stepVal = $ans.",
                    ageLevel = level, symbolHint = "+$stepVal"
                )
            }
            "math_place_value" -> {
                val h = (idx % 8) + 1
                val t = ((idx * 3) % 9)
                val o = ((idx * 5) % 9) + 1
                val num = h * 100 + t * 10 + o
                val ans = h * 100
                val (opts, cIdx) = makeStringOptions("$ans", listOf("$h", "${h * 10}", "${t * 10}"), idx)
                ExpandedQuestion(
                    id = "${topic.id}_q_$idx", subjectId = SubjectId.MATHS, topicId = topic.id,
                    prompt = "What is the place value of '$h' in the number $num?",
                    options = opts, correctIndex = cIdx,
                    hint = "'$h' sits in the hundreds spot (third digit from the right).",
                    explanation = "$num = ${h * 100} + ${t * 10} + $o, so the place value of $h is $ans.",
                    ageLevel = level, symbolHint = "$num"
                )
            }
            "math_addition" -> {
                val a = (idx * 13 % 70) + 6
                val b = (idx * 7 % 45) + 4
                val ans = a + b
                val (opts, cIdx) = makeNumericOptions(ans, idx)
                ExpandedQuestion(
                    id = "${topic.id}_q_$idx", subjectId = SubjectId.MATHS, topicId = topic.id,
                    prompt = "Solve: $a + $b = ?",
                    options = opts, correctIndex = cIdx,
                    hint = "Split $b into tens (${(b / 10) * 10}) and ones (${b % 10}), then add them one at a time to $a.",
                    explanation = "$a + ${(b / 10) * 10} = ${a + (b / 10) * 10}, plus ${b % 10} equals $ans!",
                    ageLevel = level, symbolHint = "+"
                )
            }
            "math_subtraction" -> {
                val b = (idx * 7 % 40) + 5
                val ans = (idx * 11 % 60) + 8
                val a = ans + b
                val (opts, cIdx) = makeNumericOptions(ans, idx)
                ExpandedQuestion(
                    id = "${topic.id}_q_$idx", subjectId = SubjectId.MATHS, topicId = topic.id,
                    prompt = "Solve: $a − $b = ?",
                    options = opts, correctIndex = cIdx,
                    hint = "Subtract the tens of $b first, then the ones. Check by adding back!",
                    explanation = "$a − $b = $ans because $ans + $b = $a.",
                    ageLevel = level, symbolHint = "−"
                )
            }
            "math_multiplication", "math_tables" -> {
                val a = if (topic.id == "math_tables") (idx % 19) + 2 else (idx % 12) + 2
                val b = ((idx * 3) % 10) + 2
                val ans = a * b
                val (opts, cIdx) = makeNumericOptions(ans, idx, 2)
                ExpandedQuestion(
                    id = "${topic.id}_q_$idx", subjectId = SubjectId.MATHS, topicId = topic.id,
                    prompt = "What is $a × $b ?",
                    options = opts, correctIndex = cIdx,
                    hint = "Add $a together $b times (or split $b into friendly parts like 5 + ${b - 5}).",
                    explanation = "$a × $b = $ans.",
                    ageLevel = level, symbolHint = "$a×$b"
                )
            }
            "math_division" -> {
                val d = (idx % 10) + 2
                val q = ((idx * 3) % 11) + 2
                val total = d * q
                val (opts, cIdx) = makeNumericOptions(q, idx, 1)
                ExpandedQuestion(
                    id = "${topic.id}_q_$idx", subjectId = SubjectId.MATHS, topicId = topic.id,
                    prompt = "What is $total ÷ $d ?",
                    options = opts, correctIndex = cIdx,
                    hint = "Ask yourself: $d times WHAT equals $total?",
                    explanation = "$total ÷ $d = $q because $d × $q = $total.",
                    ageLevel = level, symbolHint = "÷"
                )
            }
            "math_decimals" -> {
                val a = (idx % 9) + 1
                val b = ((idx * 3) % 8) + 1
                val sum = (a + b) / 10.0
                val ans = "%.1f".format(sum)
                val (opts, cIdx) = makeStringOptions(ans, listOf("%.1f".format(sum + 0.1), "%.1f".format(sum + 0.3), "%.1f".format((sum - 0.1).coerceAtLeast(0.1)), "%.2f".format(sum / 10.0)), idx)
                ExpandedQuestion(
                    id = "${topic.id}_q_$idx", subjectId = SubjectId.MATHS, topicId = topic.id,
                    prompt = "Calculate: 0.$a + 0.$b = ?",
                    options = opts, correctIndex = cIdx,
                    hint = "Line up the decimal points and add $a tenths + $b tenths = ${a + b} tenths.",
                    explanation = "0.$a + 0.$b = $ans.",
                    ageLevel = AgeLevel.ADVANCED, symbolHint = "0.x"
                )
            }
            "math_percentages" -> {
                val pct = listOf(10, 20, 25, 50, 75)[idx % 5]
                val base = listOf(40, 80, 100, 120, 200, 400)[(idx / 2) % 6]
                val ans = (pct * base) / 100
                val (opts, cIdx) = makeNumericOptions(ans, idx, 1)
                ExpandedQuestion(
                    id = "${topic.id}_q_$idx", subjectId = SubjectId.MATHS, topicId = topic.id,
                    prompt = "What is $pct% of $base?",
                    options = opts, correctIndex = cIdx,
                    hint = "Multiply $pct × $base, then divide by 100!",
                    explanation = "($pct / 100) × $base = $ans.",
                    ageLevel = AgeLevel.ADVANCED, symbolHint = "$pct%"
                )
            }
            "math_shapes" -> {
                val shapes = listOf(
                    Triple("Triangle", "3", "3 straight sides and 3 corners"),
                    Triple("Square", "4", "4 equal sides and 4 square corners"),
                    Triple("Pentagon", "5", "5 sides — like a little house!"),
                    Triple("Hexagon", "6", "6 sides — like a beehive cell!"),
                    Triple("Heptagon", "7", "7 equal sides"),
                    Triple("Octagon", "8", "8 sides — like a STOP sign!"),
                    Triple("Nonagon", "9", "9 straight sides"),
                    Triple("Decagon", "10", "10 straight sides"),
                    Triple("Circle", "0", "Curved all around with 0 corners"),
                    Triple("Cube (faces)", "6", "6 flat square faces on a dice"),
                    Triple("Cuboid (edges)", "12", "12 edges on a cereal box")
                )
                val item = shapes[idx % shapes.size]
                val (opts, cIdx) = makeStringOptions(item.second, listOf("0", "3", "4", "5", "6", "8", "10", "12"), idx)
                ExpandedQuestion(
                    id = "${topic.id}_q_$idx", subjectId = SubjectId.MATHS, topicId = topic.id,
                    prompt = "How many sides/parts does a ${item.first} have?",
                    options = opts, correctIndex = cIdx,
                    hint = "Picture a ${item.first} in your mind and count carefully!",
                    explanation = "${item.first}: ${item.third}. Answer = ${item.second}.",
                    ageLevel = level, symbolHint = "▲■"
                )
            }
            "math_geometry" -> {
                val angle = listOf(30, 45, 60, 75, 90, 110, 120, 135, 150, 180, 25, 95)[idx % 12]
                val kind = when {
                    angle == 90 -> "Right Angle"
                    angle == 180 -> "Straight Angle"
                    angle < 90 -> "Acute Angle"
                    else -> "Obtuse Angle"
                }
                val (opts, cIdx) = makeStringOptions(kind, listOf("Acute Angle", "Right Angle", "Obtuse Angle", "Straight Angle"), idx)
                ExpandedQuestion(
                    id = "${topic.id}_q_$idx", subjectId = SubjectId.MATHS, topicId = topic.id,
                    prompt = "What type of angle measures $angle°?",
                    options = opts, correctIndex = cIdx,
                    hint = "< 90° is Acute, exactly 90° is Right, between 90° and 180° is Obtuse, and 180° is Straight.",
                    explanation = "An angle of $angle° is a $kind!",
                    ageLevel = AgeLevel.ADVANCED, symbolHint = "$angle°"
                )
            }
            "math_area_perimeter" -> {
                val l = (idx % 9) + 3
                val w = ((idx * 2) % 7) + 2
                val askArea = idx % 2 == 0
                val ans = if (askArea) l * w else 2 * (l + w)
                val (opts, cIdx) = makeNumericOptions(ans, idx, 4)
                ExpandedQuestion(
                    id = "${topic.id}_q_$idx", subjectId = SubjectId.MATHS, topicId = topic.id,
                    prompt = if (askArea) "Find the AREA of a $l cm × $w cm rectangle:" else "Find the PERIMETER of a $l cm × $w cm rectangle:",
                    options = opts, correctIndex = cIdx,
                    hint = if (askArea) "Area = Length × Width." else "Perimeter = 2 × (Length + Width).",
                    explanation = if (askArea) "$l × $w = $ans sq cm." else "2 × ($l + $w) = $ans cm.",
                    ageLevel = AgeLevel.ADVANCED, symbolHint = if (askArea) "m²" else "P"
                )
            }
            "math_measurements" -> {
                val v = (idx % 17) + 1
                val kind = idx % 3
                val (prompt, ans, hint, exp) = when (kind) {
                    0 -> listOf("Convert $v m into centimeters:", "${v * 100} cm", "1 meter = 100 cm!", "$v × 100 = ${v * 100} cm.")
                    1 -> listOf("Convert $v kg into grams:", "${v * 1000} g", "1 kilogram = 1,000 g!", "$v × 1000 = ${v * 1000} g.")
                    else -> listOf("Convert $v L into milliliters:", "${v * 1000} mL", "1 liter = 1,000 mL!", "$v × 1000 = ${v * 1000} mL.")
                }
                val unit = ans.substringAfter(" ")
                val num = ans.substringBefore(" ").toInt()
                val (opts, cIdx) = makeStringOptions(ans, listOf("${num / 10} $unit", "${num * 10} $unit", "${num + 100} $unit"), idx)
                ExpandedQuestion(
                    id = "${topic.id}_q_$idx", subjectId = SubjectId.MATHS, topicId = topic.id,
                    prompt = prompt, options = opts, correctIndex = cIdx, hint = hint, explanation = exp,
                    ageLevel = level, symbolHint = unit
                )
            }
            "math_time" -> {
                val hrs = (idx % 10) + 1
                val mins = listOf(0, 15, 30, 45)[idx % 4]
                val addMin = listOf(15, 30, 45, 60)[(idx / 2) % 4]
                val totalMin = hrs * 60 + mins + addMin
                val resH = ((totalMin / 60 - 1) % 12) + 1
                val resM = totalMin % 60
                val ans = "%d:%02d".format(resH, resM)
                val startTxt = "%d:%02d".format(hrs, mins)
                val (opts, cIdx) = makeStringOptions(ans, listOf("%d:%02d".format(resH, (resM + 15) % 60), "%d:%02d".format((resH % 12) + 1, resM), "%d:%02d".format(hrs, (mins + 15) % 60)), idx)
                ExpandedQuestion(
                    id = "${topic.id}_q_$idx", subjectId = SubjectId.MATHS, topicId = topic.id,
                    prompt = "If it is $startTxt now, what time is it after $addMin minutes?",
                    options = opts, correctIndex = cIdx,
                    hint = "Remember 60 minutes make 1 full hour!",
                    explanation = "$startTxt + $addMin min = $ans.",
                    ageLevel = level, symbolHint = startTxt
                )
            }
            "math_money" -> {
                val itemA = (idx % 15) + 4
                val itemB = ((idx * 2) % 12) + 3
                val paid = 50
                val total = itemA + itemB
                val change = paid - total
                val (opts, cIdx) = makeNumericOptions(change, idx, 1)
                ExpandedQuestion(
                    id = "${topic.id}_q_$idx", subjectId = SubjectId.MATHS, topicId = topic.id,
                    prompt = "A toy costs $itemA and a book costs $itemB. You pay $paid. What is your change?",
                    options = opts, correctIndex = cIdx,
                    hint = "First add $itemA + $itemB, then subtract from $paid.",
                    explanation = "Total = $itemA + $itemB = $total. Change = $paid − $total = $change.",
                    ageLevel = level, symbolHint = "$"
                )
            }
            "math_patterns" -> {
                val start = (idx % 25) + 1
                val mult = 2
                val v1 = start
                val v2 = start * mult
                val v3 = v2 * mult
                val ans = v3 * mult
                val (opts, cIdx) = makeNumericOptions(ans, idx, 2)
                ExpandedQuestion(
                    id = "${topic.id}_q_$idx", subjectId = SubjectId.MATHS, topicId = topic.id,
                    prompt = "Doubling pattern: $v1, $v2, $v3, ___ ?",
                    options = opts, correctIndex = cIdx,
                    hint = "Each number is doubled (×2) to get the next!",
                    explanation = "$v3 × 2 = $ans.",
                    ageLevel = level, symbolHint = "×2"
                )
            }
            "math_factors" -> {
                val nums = listOf(
                    Triple(12, 18, 6), Triple(8, 12, 4), Triple(10, 15, 5), Triple(6, 9, 3),
                    Triple(14, 21, 7), Triple(16, 24, 8), Triple(9, 12, 3), Triple(15, 25, 5),
                    Triple(20, 30, 10), Triple(18, 27, 9), Triple(24, 36, 12), Triple(6, 15, 3)
                )
                val (x, y, hcf) = nums[idx % nums.size]
                val (opts, cIdx) = makeNumericOptions(hcf, idx, 1)
                ExpandedQuestion(
                    id = "${topic.id}_q_$idx", subjectId = SubjectId.MATHS, topicId = topic.id,
                    prompt = "What is the Highest Common Factor (HCF) of $x and $y?",
                    options = opts, correctIndex = cIdx,
                    hint = "Find the biggest number that divides BOTH $x and $y with zero remainder.",
                    explanation = "Both $x and $y divide cleanly by $hcf — so HCF($x, $y) = $hcf!",
                    ageLevel = AgeLevel.ADVANCED, symbolHint = "HCF"
                )
            }
            "math_data" -> {
                val a = (idx % 19) + 2
                val step = ((idx / 5) % 3) + 2
                val b = a + step
                val c = a + step * 2
                val ans = b
                val (opts, cIdx) = makeNumericOptions(ans, idx, 1)
                ExpandedQuestion(
                    id = "${topic.id}_q_$idx", subjectId = SubjectId.MATHS, topicId = topic.id,
                    prompt = "Find the average (mean) of: $a, $b, and $c",
                    options = opts, correctIndex = cIdx,
                    hint = "Add all 3 numbers together, then divide by 3!",
                    explanation = "($a + $b + $c) ÷ 3 = ${a + b + c} ÷ 3 = $ans.",
                    ageLevel = AgeLevel.INTERMEDIATE, symbolHint = "AVG"
                )
            }
            else -> { // Word problems
                val kids = (idx % 7) + 3
                val each = ((idx * 3) % 8) + 2
                val extra = (idx % 11) + 1
                val ans = kids * each + extra
                val (opts, cIdx) = makeNumericOptions(ans, idx, 2)
                ExpandedQuestion(
                    id = "${topic.id}_q_$idx", subjectId = SubjectId.MATHS, topicId = topic.id,
                    prompt = "$kids friends each hold $each stickers, plus $extra extra sticker(s) on the table. How many in total?",
                    options = opts, correctIndex = cIdx,
                    hint = "Multiply $kids × $each first, then add $extra!",
                    explanation = "$kids × $each = ${kids * each}. Adding $extra gives $ans stickers!",
                    ageLevel = AgeLevel.ADVANCED, symbolHint = "?"
                )
            }
        }
    }

    private fun fq(
        id: String,
        topicId: String,
        prompt: String,
        opts: List<String>,
        cIdx: Int,
        hint: String,
        explanation: String,
        ageLevel: AgeLevel,
        symbolHint: String
    ) = ExpandedQuestion(
        id = id,
        subjectId = SubjectId.MATHS,
        topicId = topicId,
        prompt = prompt,
        options = opts,
        correctIndex = cIdx,
        hint = hint,
        explanation = explanation,
        ageLevel = ageLevel,
        symbolHint = symbolHint
    )

    private fun generateFractionQuestion(topic: TopicDef, idx: Int): ExpandedQuestion {
        val kind = idx % 12
        return when (kind) {
            0 -> {
                val den = (idx % 5) + 3
                val num = (idx % (den - 1)) + 1
                val ans = "$num/$den"
                val (opts, cIdx) = makeStringOptions(ans, listOf("$den/$num", "${num + 1}/$den", "$num/${den + 1}"), idx)
                fq("math_fq_$idx", topic.id, "A pizza is cut into $den equal slices. You eat $num. What fraction did you eat?", opts, cIdx, "Top = slices eaten ($num), Bottom = total equal slices ($den).", "$num out of $den equal slices is written as $ans!", AgeLevel.BEGINNER, ans)
            }
            1 -> {
                val total = ((idx % 12) + 2) * 2
                val ans = total / 2
                val (opts, cIdx) = makeNumericOptions(ans, idx, 1)
                fq("math_fq_$idx", topic.id, "What is ½ (half) of $total apples?", opts, cIdx, "Divide $total into 2 equal groups.", "$total ÷ 2 = $ans apples!", AgeLevel.BEGINNER, "½")
            }
            2 -> {
                val total = ((idx % 10) + 1) * 4
                val ans = total / 4
                val (opts, cIdx) = makeNumericOptions(ans, idx, 1)
                fq("math_fq_$idx", topic.id, "What is ¼ (one-quarter) of $total stars?", opts, cIdx, "Split $total equally into 4 groups!", "$total ÷ 4 = $ans stars!", AgeLevel.BEGINNER, "¼")
            }
            3 -> {
                val n = (idx % 6) + 2
                val d = n + 3
                val (opts, cIdx) = makeStringOptions("$n", listOf("$d", "${n + d}", "${d - n}"), idx)
                fq("math_fq_$idx", topic.id, "In the fraction $n/$d, which number is the NUMERATOR?", opts, cIdx, "Numerator is on top (North = Numerator)!", "The top number $n is the numerator; $d is the denominator.", AgeLevel.BEGINNER, "$n/$d")
            }
            4 -> {
                val mult = (idx % 4) + 2
                val ans = "${mult}/${mult * 2}"
                val (opts, cIdx) = makeStringOptions(ans, listOf("1/3", "2/5", "${mult}/${mult * 3}"), idx)
                fq("math_fq_$idx", topic.id, "Which fraction is EQUIVALENT to ½?", opts, cIdx, "Multiply top and bottom of 1/2 by $mult!", "1×$mult = $mult and 2×$mult = ${mult * 2}, so $ans = ½!", AgeLevel.INTERMEDIATE, "½=?")
            }
            5 -> {
                val d = (idx % 5) + 5
                val a = (idx % (d - 2)) + 1
                val b = a + 1
                val ans = "$b/$d"
                val (opts, cIdx) = makeStringOptions(ans, listOf("$a/$d", "Equal", "Cannot tell"), idx)
                fq("math_fq_$idx", topic.id, "Which fraction is GREATER: $a/$d or $b/$d?", opts, cIdx, "When denominators match, the bigger numerator wins!", "$b > $a, so $b/$d is larger than $a/$d!", AgeLevel.INTERMEDIATE, ">")
            }
            6 -> {
                val d = listOf(5, 6, 7, 8, 9, 10)[idx % 6]
                val a = 1 + (idx % 2)
                val b = 2 + (idx % 2)
                val ans = formatFrac(a + b, d)
                val (opts, cIdx) = makeStringOptions(ans, listOf("${a + b}/${d * 2}", "${abs(a - b)}/$d", formatFrac(a + b + 1, d)), idx)
                fq("math_fq_$idx", topic.id, "Add: $a/$d + $b/$d = ?", opts, cIdx, "Keep the bottom number $d and add the tops!", "($a + $b) / $d = ${a + b}/$d = $ans.", AgeLevel.INTERMEDIATE, "+")
            }
            7 -> {
                val d = listOf(5, 6, 7, 8, 9)[idx % 5]
                val a = d - 1
                val b = 2
                val ans = formatFrac(a - b, d)
                val (opts, cIdx) = makeStringOptions(ans, listOf("${a + b}/$d", "${a - 1}/$d", formatFrac(a - b + 1, d)), idx)
                fq("math_fq_$idx", topic.id, "Subtract: $a/$d − $b/$d = ?", opts, cIdx, "Keep the bottom number $d and subtract the tops!", "($a − $b) / $d = $ans.", AgeLevel.INTERMEDIATE, "−")
            }
            8 -> {
                val num1 = 1
                val den1 = (idx % 3) + 2
                val num2 = (idx % 2) + 1
                val den2 = 3
                val ans = formatFrac(num1 * num2, den1 * den2)
                val (opts, cIdx) = makeStringOptions(ans, listOf(formatFrac(num1 + num2, den1 + den2), formatFrac(num1 * num2, den1), formatFrac(num2, den1 + 1)), idx)
                fq("math_fq_$idx", topic.id, "Multiply: $num1/$den1 × $num2/$den2 = ?", opts, cIdx, "Multiply top × top and bottom × bottom!", "($num1×$num2) / ($den1×$den2) = $ans.", AgeLevel.ADVANCED, "×")
            }
            9 -> {
                val den = listOf(2, 3, 4, 5, 6, 7, 8, 9, 10, 12)[idx % 10]
                val num = (idx % 3) + 1
                val ans = "${den * num}"
                val (opts, cIdx) = makeStringOptions(ans, listOf("1/$den", "${den * num + den}", "${(den * num - 1).coerceAtLeast(1)}"), idx)
                fq("math_fq_$idx", topic.id, "Divide: $num ÷ 1/$den = ?", opts, cIdx, "Keep • Change • Flip → $num × $den/1!", "There are $ans pieces of size 1/$den inside $num whole(s)!", AgeLevel.ADVANCED, "÷")
            }
            10 -> {
                val whole = (idx % 3) + 1
                val den = listOf(2, 3, 4, 5)[idx % 4]
                val num = 1
                val imp = whole * den + num
                val ans = "$imp/$den"
                val (opts, cIdx) = makeStringOptions(ans, listOf("${whole + num}/$den", "${whole * num}/$den", "${imp + 1}/$den"), idx)
                fq("math_fq_$idx", topic.id, "Convert mixed number $whole $num/$den to an improper fraction:", opts, cIdx, "Multiply ($whole × $den), then add $num on top!", "($whole×$den+$num)/$den = $ans.", AgeLevel.ADVANCED, "M→I")
            }
            else -> {
                val map = listOf("½" to "0.5", "¼" to "0.25", "¾" to "0.75", "1/5" to "0.2", "2/5" to "0.4", "3/5" to "0.6", "4/5" to "0.8", "1/10" to "0.1", "3/10" to "0.3", "7/10" to "0.7")
                val (frac, dec) = map[idx % map.size]
                val (opts, cIdx) = makeStringOptions(dec, listOf("0.5", "0.25", "0.75", "0.2", "0.4", "0.6", "0.8", "0.1"), idx)
                fq("math_fq_$idx", topic.id, "Convert the fraction $frac into a decimal:", opts, cIdx, "Divide the numerator by the denominator!", "$frac equals $dec!", AgeLevel.ADVANCED, frac)
            }
        }
    }
}
