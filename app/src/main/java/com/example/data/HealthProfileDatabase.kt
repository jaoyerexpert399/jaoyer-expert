package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [UserProfile::class, ScanHistoryItem::class, BusinessPlan::class], version = 2, exportSchema = false)
abstract class HealthProfileDatabase : RoomDatabase() {
    
    abstract fun profileDao(): ProfileDao

    companion object {
        @Volatile
        private var INSTANCE: HealthProfileDatabase? = null

        fun getDatabase(context: Context): HealthProfileDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    HealthProfileDatabase::class.java,
                    "health_profile_database"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
