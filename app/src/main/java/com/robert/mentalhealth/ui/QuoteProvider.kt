package com.robert.mentalhealth.ui

import java.util.Calendar

object QuoteProvider {
    private val quotes = listOf(
        "It is not the mountain we conquer, but ourselves.",
        "Peace comes from within. Do not seek it without.",
        "Your present circumstances don't determine where you can go; they merely determine where you start.",
        "Breathe. Let go. And remind yourself that this very moment is the only one you know you have for sure.",
        "Self-care is how you take your power back.",
        "You don't have to see the whole staircase, just take the first step.",
        "Small steps in the right direction can turn out to be the biggest steps of your life.",
        "Be patient with yourself. Self-growth is tender; it's holy ground. There's no greater investment.",
        "Happiness is not something readymade. It comes from your own actions.",
        "The best way to predict the future is to create it."
    )

    fun getDailyQuote(): String {
        val dayOfYear = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
        return quotes[dayOfYear % quotes.size]
    }
}
