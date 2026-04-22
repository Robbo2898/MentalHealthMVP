package com.robert.mentalhealth.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "mood_entries")
data class MoodEntry(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val rating: Int,        // 1–5
    val note: String,
    val whatHelped: String = "",
    val whatDidntHelp: String = "",
    val aiResponse: String = "",
    val aiSeen: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
