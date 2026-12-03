package com.example.data.repository

import com.example.data.catalog.SportCatalog
import com.example.data.local.ActivityLogDao
import com.example.data.local.ActivityLogEntity
import com.example.data.local.TrialFeedbackDao
import com.example.data.local.TrialFeedbackEntity
import com.example.data.local.UserGoalDao
import com.example.data.local.UserGoalEntity
import com.example.data.model.FilterCriteria
import com.example.data.model.RecommendedProgram
import com.example.data.model.SportProgram
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RekreAktifRepository(
    private val activityLogDao: ActivityLogDao,
    private val userGoalDao: UserGoalDao,
    private val trialFeedbackDao: TrialFeedbackDao
) {
    val activityLogs: Flow<List<ActivityLogEntity>> = activityLogDao.observeAllLogs()

    val userGoal: Flow<UserGoalEntity> = userGoalDao.observeUserGoal()
        .map { it ?: UserGoalEntity() }

    val trialFeedbacks: Flow<List<TrialFeedbackEntity>> = trialFeedbackDao.observeAllFeedback()

    suspend fun ensureDefaultGoal() {
        if (userGoalDao.getUserGoalOnce() == null) {
            userGoalDao.upsertUserGoal(UserGoalEntity())
        }
    }

    suspend fun updateDailyTarget(minutes: Int) {
        val current = userGoalDao.getUserGoalOnce() ?: UserGoalEntity()
        userGoalDao.upsertUserGoal(current.copy(dailyTargetMinutes = minutes.coerceIn(5, 90)))
    }

    suspend fun updatePreferredLowImpact(lowImpact: Boolean) {
        val current = userGoalDao.getUserGoalOnce() ?: UserGoalEntity()
        userGoalDao.upsertUserGoal(current.copy(preferredLowImpact = lowImpact))
    }

    suspend fun updateDisplayName(name: String) {
        val current = userGoalDao.getUserGoalOnce() ?: UserGoalEntity()
        val trimmed = name.trim().ifEmpty { "Sahabat Aktif" }
        userGoalDao.upsertUserGoal(current.copy(userDisplayName = trimmed))
    }

    suspend fun logCompletedWorkout(
        program: SportProgram,
        actualDurationMinutes: Int,
        moodAfter: String,
        lowImpactUsed: Boolean
    ) {
        activityLogDao.insertLog(
            ActivityLogEntity(
                programId = program.id,
                programTitle = program.title,
                spaceCategory = program.spaceCategory.label,
                durationMinutes = actualDurationMinutes.coerceAtLeast(1),
                estimatedCalories = program.estimatedCalories,
                costSavedIdr = program.estimatedGymCostSavedIdr,
                moodAfter = moodAfter,
                lowImpactUsed = lowImpactUsed
            )
        )
    }

    suspend fun deleteActivityLog(id: Int) {
        activityLogDao.deleteLogById(id)
    }

    suspend fun submitTrialFeedback(
        testerName: String,
        testerBackground: String,
        rating: Int,
        feedbackNote: String
    ) {
        trialFeedbackDao.insertFeedback(
            TrialFeedbackEntity(
                testerName = testerName.trim(),
                testerBackground = testerBackground.trim(),
                rating = rating.coerceIn(1, 5),
                feedbackNote = feedbackNote.trim()
            )
        )
    }

    suspend fun deleteTrialFeedback(id: Int) {
        trialFeedbackDao.deleteFeedbackById(id)
    }

    fun getRecommendations(criteria: FilterCriteria): List<RecommendedProgram> {
        return SportCatalog.recommendPrograms(criteria)
    }

    fun getProgramById(id: String): SportProgram {
        return SportCatalog.getProgramById(id)
    }
}
