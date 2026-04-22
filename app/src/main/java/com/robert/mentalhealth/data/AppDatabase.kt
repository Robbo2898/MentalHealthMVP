package com.robert.mentalhealth.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [MoodEntry::class], version = 4) // Bumped to version 4 for whatHelped/whatDidntHelp fields
abstract class AppDatabase : RoomDatabase() {
    abstract fun moodDao(): MoodDao
}
