package com.robert.mentalhealth.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.robert.mentalhealth.ai.SupportCoach
import com.robert.mentalhealth.data.MoodEntry
import com.robert.mentalhealth.data.MoodRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.*
import java.util.concurrent.TimeUnit

data class MoodInsightData(
    val message: String,
    val emoji: String,
    val trendColor: Long
)

class HomeViewModel(private val repo: MoodRepository) : ViewModel() {
    val entries = repo.allEntries()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val weeklyAverage = entries.map { list ->
        if (list.isEmpty()) 0f
        else list.take(7).map { it.rating }.average().toFloat()
    }.stateIn(viewModelScope, SharingStarted.Lazily, 0f)

    // 🔥 Streak Calculation Logic
    val streakCount = entries.map { list ->
        calculateStreak(list)
    }.stateIn(viewModelScope, SharingStarted.Lazily, 0)

    val moodInsight = entries.map { list ->
        if (list.size < 2) return@map MoodInsightData("Keep tracking to see your patterns.", "✨", 0xFF5E8B88)
        
        val currentWeek = list.take(7)
        val previousWeek = list.drop(7).take(7)
        
        if (previousWeek.isEmpty()) return@map MoodInsightData("First week of data! You're doing great.", "🌟", 0xFF5E8B88)
        
        val currentAvg = currentWeek.map { it.rating }.average()
        val previousAvg = previousWeek.map { it.rating }.average()
        
        val diff = currentAvg - previousAvg
        
        when {
            diff > 0.5 -> MoodInsightData("You've been feeling much better this week!", "🔥", 0xFF4CAF50)
            diff > 0.1 -> MoodInsightData("Your mood is on the rise. Keep it up!", "📈", 0xFF8BC34A)
            diff < -0.5 -> MoodInsightData("You've had a tough run. Be kind to yourself.", "🧡", 0xFFFF7043)
            diff < -0.1 -> MoodInsightData("Feeling a bit lower than last week. Take a breather.", "☁️", 0xFFFFB74D)
            else -> MoodInsightData("You're staying steady and balanced.", "🌿", 0xFF5E8B88)
        }
    }.stateIn(viewModelScope, SharingStarted.Lazily, MoodInsightData("Analyzing...", "🧠", 0xFF5E8B88))

    fun addEntry(rating: Int, note: String, onDone: () -> Unit) {
        viewModelScope.launch {
            // Memory Logic: Collect all non-blank past wins from history
            val pastWins = entries.value
                .map { it.whatHelped }
                .filter { it.isNotBlank() }

            val aiResponse = SupportCoach.tipFor(note, rating, pastWins)
            repo.addEntry(rating, note, aiResponse)
            onDone()
        }
    }

    fun addReflection(entry: MoodEntry, helped: String, didntHelp: String) {
        viewModelScope.launch {
            repo.updateEntry(entry.copy(whatHelped = helped, whatDidntHelp = didntHelp))
        }
    }

    fun markAiAsSeen(entry: MoodEntry) {
        viewModelScope.launch {
            repo.updateEntry(entry.copy(aiSeen = true))
        }
    }

    fun deleteEntry(entry: MoodEntry) {
        viewModelScope.launch {
            repo.deleteEntry(entry)
        }
    }

    private fun calculateStreak(list: List<MoodEntry>): Int {
        if (list.isEmpty()) return 0
        
        val sortedDates = list.map { 
            val cal = Calendar.getInstance()
            cal.timeInMillis = it.createdAt
            cal.set(Calendar.HOUR_OF_DAY, 0)
            cal.set(Calendar.MINUTE, 0)
            cal.set(Calendar.SECOND, 0)
            cal.set(Calendar.MILLISECOND, 0)
            cal.timeInMillis
        }.distinct().sortedDescending()

        val today = Calendar.getInstance()
        today.set(Calendar.HOUR_OF_DAY, 0)
        today.set(Calendar.MINUTE, 0)
        today.set(Calendar.SECOND, 0)
        today.set(Calendar.MILLISECOND, 0)
        val todayMs = today.timeInMillis

        var currentStreak = 0
        var expectedDate = todayMs

        // Check if the most recent entry is today or yesterday to continue streak
        val firstDate = sortedDates.firstOrNull() ?: return 0
        if (firstDate < todayMs - TimeUnit.DAYS.toMillis(1)) return 0
        
        // If the latest entry was yesterday, we start checking from yesterday
        if (firstDate == todayMs - TimeUnit.DAYS.toMillis(1)) {
            expectedDate = firstDate
        }

        for (date in sortedDates) {
            if (date == expectedDate) {
                currentStreak++
                expectedDate -= TimeUnit.DAYS.toMillis(1)
            } else if (date < expectedDate) {
                break
            }
        }
        return currentStreak
    }
}
