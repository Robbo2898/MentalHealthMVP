package com.robert.mentalhealth.ai

object SupportCoach {
    const val CRISIS_MESSAGE = "You’re not alone. I’m really sorry you’re feeling this way. Talking to someone right now could really help."

    private val crisisKeywords = listOf(
        "want to die", "kill myself", "end it", "don't want to live", "suicide", "hurt myself", "better off dead"
    )

    private val positiveTips = listOf(
        "You're doing great! Celebrate a little win. 🌟",
        "Keep that energy going — maybe share your good mood with a friend. 🌈",
        "Note what helped today so you can reuse it. 📝",
        "Stay kind to yourself — balance is key. ⚖️",
        "Wonderful to see you feeling good! Take a moment to soak it in. ✨",
        "Your positive energy is a gift. Keep shining! ☀️",
        "High five! You're crushing it today. ✋🎊",
        "Your smile could light up a room! Keep that vibe. 😊",
        "It's a beautiful day to have a beautiful day. 🌻",
        "You're on a roll! What's your secret? 🌀"
    )

    private val neutralTips = listOf(
        "Take a 5-minute break — breathe and stretch your shoulders. 🧘‍♂️",
        "Jot one thought from today and one intention for tomorrow. 💭",
        "Step outside for a quick walk or fresh air. 🌳",
        "Progress doesn’t have to be perfect — small steps count. 🐾",
        "Steady as she goes. You're doing just fine. 🌊",
        "A calm day is a good day. Enjoy the peace. 🍵",
        "Taking it one step at a time is the best way to move forward. 🚶",
        "Hydrate and appreciate. You're doing okay. 💧",
        "Balance is not something you find, it's something you create. 🧘",
        "Silence is sometimes the best answer. Enjoy the quiet. 🤫"
    )

    private val lowTips = listOf(
        "Tough day. Try box breathing (4-4-4-4) and write one small win. 🌬️",
        "You’ve made it this far — unwind with music or a warm drink. ☕",
        "Feeling low? Reach out to someone you trust for a small chat. 🫂",
        "Rest, hydrate, and remind yourself this moment will pass. 💧",
        "It's okay not to be okay. Be extra gentle with yourself right now. ☁️",
        "Even the sun hides behind clouds sometimes. This too shall pass. 🌦️",
        "Sending you a little extra strength today. You've got this. 💪🧡",
        "Small steps are still steps. Just breathe. 🐢",
        "You are stronger than you feel right now. Hang in there. ⚓",
        "Be patient with yourself. Self-growth is tender. 🌱"
    )

    fun tipFor(note: String, rating: Int, pastWins: List<String> = emptyList()): String {
        val text = note.lowercase()

        // 1. Detect high-risk phrases
        if (crisisKeywords.any { text.contains(it) }) {
            return CRISIS_MESSAGE
        }

        // 2. Memory Logic: If feeling low, remind them of a past win
        if (rating <= 2 && pastWins.isNotEmpty()) {
            val win = pastWins.random()
            return "I know it's hard right now, but remember when you said \"$win\" helped? Maybe that could help again today. 🧡"
        }

        // 3. Keyword detection for celebration
        if (text.contains("helped") || text.contains("worked") || text.contains("grateful")) {
            return "It's wonderful that you've identified what works for you! Keep leaning into those positive habits. ✨"
        }

        return when {
            text.contains("stress") || text.contains("anxious") || text.contains("panic") ->
                "Try 5-4-3-2-1 grounding: 5 see, 4 feel, 3 hear, 2 smell, 1 taste. 🖐️"
            text.contains("sleep") || text.contains("tired") || text.contains("exhausted") ->
                "Wind-down: dim lights, no screens 30 mins, short body-scan meditation. 🌙"
            text.contains("work") || text.contains("job") || text.contains("busy") || text.contains("deadline") ->
                "Work can be a lot. Remember to set a small boundary for your peace today. 💼"
            text.contains("sad") || text.contains("lonely") || text.contains("cry") || text.contains("miss") ->
                "It's brave to acknowledge these feelings. Treat yourself with the kindness you'd show a friend. 🧸"
            text.contains("angry") || text.contains("frustrat") || text.contains("mad") || text.contains("annoy") ->
                "Let it out safely. Maybe write it all down and then tear up the paper? 📄💥"
            text.contains("happy") || text.contains("great") || text.contains("excited") || text.contains("love") ->
                "Love to see it! Capture this feeling and keep it in your heart. ❤️🔥"
            text.contains("food") || text.contains("eat") || text.contains("hungry") ->
                "Nourish your body and your soul. What's for dinner? 🍲"
            text.contains("exercise") || text.contains("gym") || text.contains("run") || text.contains("walk") ->
                "Moving your body is a great way to clear your mind. Keep it up! 🏃‍♀️"
            rating <= 2 -> lowTips.random()
            rating >= 4 -> positiveTips.random()
            else -> neutralTips.random()
        }
    }
}
