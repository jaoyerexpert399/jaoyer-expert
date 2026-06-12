package com.example.data

import kotlinx.coroutines.flow.Flow

class ProfileRepository(private val profileDao: ProfileDao) {
    
    val allProfiles: Flow<List<UserProfile>> = profileDao.getAllProfilesFlow()
    val allScanHistory: Flow<List<ScanHistoryItem>> = profileDao.getAllScanHistoryFlow()

    suspend fun getProfileById(id: Int): UserProfile? = profileDao.getProfileById(id)

    suspend fun getLastActiveProfile(): UserProfile? = profileDao.getLastActiveProfile()

    suspend fun saveProfile(profile: UserProfile): Long {
        if (profile.isLastActive) {
            profileDao.clearLastActiveStatus()
        }
        return profileDao.insertProfile(profile)
    }

    suspend fun deleteProfile(id: Int) = profileDao.deleteProfileById(id)

    suspend fun deleteHistoryItem(id: Int) = profileDao.deleteHistoryItemById(id)

    suspend fun clearHistory() = profileDao.clearAllHistory()

    suspend fun saveScanHistory(item: ScanHistoryItem): Long = profileDao.insertScanHistory(item)

    fun getScanHistoryForProfile(profileId: Int): Flow<List<ScanHistoryItem>> =
        profileDao.getScanHistoryByProfileFlow(profileId)

    suspend fun setProfileActive(profileId: Int) {
        val currentProfile = profileDao.getProfileById(profileId)
        if (currentProfile != null) {
            profileDao.clearLastActiveStatus()
            profileDao.insertProfile(
                currentProfile.copy(
                    isLastActive = true,
                    updatedAt = System.currentTimeMillis()
                )
            )
        }
    }

    // Business Plan methods
    val allBusinessPlans: Flow<List<BusinessPlan>> = profileDao.getAllBusinessPlansFlow()

    suspend fun getBusinessPlanById(id: Int): BusinessPlan? = profileDao.getBusinessPlanById(id)

    suspend fun saveBusinessPlan(plan: BusinessPlan): Long = profileDao.insertBusinessPlan(plan)

    suspend fun deleteBusinessPlan(id: Int) = profileDao.deleteBusinessPlanById(id)
}
