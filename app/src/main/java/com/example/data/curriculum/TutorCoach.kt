package com.example.data.curriculum

import com.example.data.model.AgeLevel

/**
 * Offline child-safe Friendly Teacher ("Pip the Owl").
 * Answers questions instantly with zero internet, zero external links, and age-appropriate warmth!
 */
object TutorCoach {

    val quickPrompts = listOf(
        "Tell me a fun science fact!",
        "Help me remember times tables",
        "Teach me an Arabic word",
        "Share a good habit tip",
        "Give me a Hindi greeting",
        "How do I draw a cute owl?"
    )

    fun answer(rawQuestion: String, childName: String, ageLevel: AgeLevel): String {
        val q = rawQuestion.lowercase().trim()
        return when {
            q.contains("hello") || q.contains("hi") || q.contains("hey") ->
                "Hoot-hoot, $childName! I'm Pip the Owl, your friendly offline teacher. Pick any subject or ask me a question about Maths, Science, Languages, Stories, or Art!"

            q.contains("science") || q.contains("space") || q.contains("planet") || q.contains("star") ->
                if (ageLevel == AgeLevel.BEGINNER) {
                    "Fun fact: The Sun is a giant glowing star that keeps our Earth warm and bright every day! And Saturn wears sparkling icy rings like a hula hoop!"
                } else {
                    "Space fact for you, $childName: Jupiter is so huge that over 1,300 Earths could fit inside it! Plus, Venus spins backwards compared to most planets."
                }

            q.contains("table") || q.contains("math") || q.contains("multiply") || q.contains("plus") || q.contains("count") ->
                "Super Maths trick! For the 9 times table, hold up 10 fingers. To solve 9 × 3, tuck your 3rd finger down: 2 fingers left, 7 right = 27! Open Maths to explore Tables 1–20."

            q.contains("arabic") || q.contains("alif") || q.contains("shukran") ->
                "Marhaban (مَرْحَبًا) means Hello, and Shukran (شُكْرًا) means Thank You in Arabic! Remember to read Arabic gently from right to left."

            q.contains("hindi") || q.contains("namaste") || q.contains("swar") ->
                "Namaste (नमस्ते) is a respectful Hindi greeting, and Dhanyavaad (धन्यवाद) means Thank You! Open Hindi to practice Swar and Vyanjan with voice audio."

            q.contains("urdu") ->
                "Assalamu Alaikum (السلام علیکم) means Peace be upon you, and Shukriya (شکریہ) means Thank You in Urdu! Notice how Urdu letters join together gracefully from right to left."

            q.contains("habit") || q.contains("moral") || q.contains("kind") || q.contains("good") ->
                "Golden Habit Tip: Use the 4 Magic Words every day — Please, Thank You, Sorry, and Excuse Me. Helping a friend or tidying your desk earns extra smiles!"

            q.contains("draw") || q.contains("art") || q.contains("paint") || q.contains("color") ->
                "To draw a cute owl: draw a fluffy oval body, two big circle eyes, a tiny triangle beak, and leaf-shaped wings! Mix Blue + Yellow to paint leafy green trees in our Art Studio."

            q.contains("computer") || q.contains("internet") || q.contains("safe") ->
                "Cyber Owl Safety Rule: The CPU is a computer's smart brain! Never share your name, school, or address online, and always ask a parent before clicking new links."

            q.contains("earth") || q.contains("water") || q.contains("recycle") || q.contains("tree") ->
                "Earth Hero Tip: Turn off the tap while brushing teeth and remember Reduce, Reuse, Recycle! One healthy tree gives fresh oxygen and cozy shade for birds."

            q.contains("story") ->
                "Visit Moral Stories to read 'The Lion & The Little Mouse' or 'The Honest Woodcutter' — I can even read every page aloud to you!"

            q.contains("history") || q.contains("geography") || q.contains("continent") || q.contains("ocean") ->
                "Our blue planet has 7 continents and 5 oceans! The Pacific is the biggest ocean, and Asia is the biggest continent. The Sun always rises in the East!"

            q.contains("sad") || q.contains("hard") || q.contains("tired") || q.contains("help") ->
                "You are doing wonderfully, $childName! Every great learner takes small steps. Let's take a deep breath, listen to a fun story, or play an easy Matching Game!"

            else ->
                "Great curiosity, $childName! Try tapping one of our 12 colorful subjects to explore flashcards with voice audio, or tap a quick question below for instant tips from me!"
        }
    }
}
