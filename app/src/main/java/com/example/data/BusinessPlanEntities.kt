package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "business_plans")
data class BusinessPlan(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val focusProductName: String, // e.g. "VOLTEN VR4 CAPSULE"
    val targetPackage: String,    // Basic (LAK 1.5M), Super (LAK 15M), etc.
    val agentRecruitmentGoal: Int,
    val rewardGoalLabel: String,  // Smartphone, Laptop, Gold Bar, Car, House
    val marketingStrategy: String,// Social Media, Dropshipping, Home Seminars
    val actionPlanNotes: String,  // Hand-written action steps & schedule
    val timelineMonths: Int,      // 1, 3, 6, 12 months
    val forecastRevenue: Long,    // Predicted Commission in LAK
    val forecastRp: Double,       // Predicted RP
    val status: String,           // "Draft", "Active", "Completed"
    val updatedAt: Long = System.currentTimeMillis()
)
