package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ProfileDao {
    
    // User Profile Queries
    @Query("SELECT * FROM user_profiles ORDER BY updatedAt DESC")
    fun getAllProfilesFlow(): Flow<List<UserProfile>>

    @Query("SELECT * FROM user_profiles WHERE id = :id LIMIT 1")
    suspend fun getProfileById(id: Int): UserProfile?

    @Query("SELECT * FROM user_profiles WHERE isLastActive = 1 LIMIT 1")
    suspend fun getLastActiveProfile(): UserProfile?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProfile(profile: UserProfile): Long

    @Query("UPDATE user_profiles SET isLastActive = 0")
    suspend fun clearLastActiveStatus()

    @Query("DELETE FROM user_profiles WHERE id = :id")
    suspend fun deleteProfileById(id: Int)

    // Scan History Queries
    @Query("SELECT * FROM scan_history ORDER BY timestamp DESC")
    fun getAllScanHistoryFlow(): Flow<List<ScanHistoryItem>>

    @Query("SELECT * FROM scan_history WHERE profileId = :profileId ORDER BY timestamp DESC")
    fun getScanHistoryByProfileFlow(profileId: Int): Flow<List<ScanHistoryItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertScanHistory(item: ScanHistoryItem): Long

    @Query("DELETE FROM scan_history WHERE id = :id")
    suspend fun deleteHistoryItemById(id: Int)

    @Query("DELETE FROM scan_history")
    suspend fun clearAllHistory()

    // Business Plan Queries
    @Query("SELECT * FROM business_plans ORDER BY updatedAt DESC")
    fun getAllBusinessPlansFlow(): Flow<List<BusinessPlan>>

    @Query("SELECT * FROM business_plans WHERE id = :id LIMIT 1")
    suspend fun getBusinessPlanById(id: Int): BusinessPlan?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBusinessPlan(plan: BusinessPlan): Long

    @Query("DELETE FROM business_plans WHERE id = :id")
    suspend fun deleteBusinessPlanById(id: Int)
}
