package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profiles")
data class UserProfile(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val gender: String, // "ຊາຍ" or "ຍິງ"
    val age: Int,
    val height: Double,
    val weight: Double,
    val selectedSymptomId: Int,
    val isLastActive: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "scan_history")
data class ScanHistoryItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val profileId: Int, // Can link to a UserProfile id (or -1/0 if a generic scan)
    val customerName: String,
    val gender: String,
    val age: Int,
    val height: Double,
    val weight: Double,
    val symptomId: Int,
    val bmr: Double,
    val tdee: Double,
    val water: Double,
    val protein: Double,
    val calcium: Int,
    val timestamp: Long = System.currentTimeMillis()
)
