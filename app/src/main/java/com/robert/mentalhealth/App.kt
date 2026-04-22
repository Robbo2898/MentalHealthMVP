package com.robert.mentalhealth

import android.app.Application
import androidx.room.Room
import com.robert.mentalhealth.data.AppDatabase
import com.robert.mentalhealth.data.MoodRepository

class App : Application() {
    lateinit var repo: MoodRepository
        private set

    override fun onCreate() {
        super.onCreate()

        // Build the Room database with fallback to destructive migration
        // This prevents the "force close" when we change the data schema
        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "mh.db"
        )
        .fallbackToDestructiveMigration()
        .build()

        // Repository instance
        repo = MoodRepository(db.moodDao())
    }
}
