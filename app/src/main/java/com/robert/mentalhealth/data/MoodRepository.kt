package com.robert.mentalhealth.data

import kotlinx.coroutines.flow.Flow

class MoodRepository(private val dao: MoodDao) {
    fun allEntries(): Flow<List<MoodEntry>> = dao.getAll()

    suspend fun addEntry(rating: Int, note: String, aiResponse: String = "") =
        dao.insert(MoodEntry(rating = rating, note = note, aiResponse = aiResponse, aiSeen = false))

    suspend fun updateEntry(entry: MoodEntry) =
        dao.update(entry)

    suspend fun deleteEntry(entry: MoodEntry) =
        dao.delete(entry)
}
