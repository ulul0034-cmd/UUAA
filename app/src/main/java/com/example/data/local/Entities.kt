package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "activity_logs")
data class ActivityLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val programId: String,
    val programTitle: String,
    val spaceCategory: String,
    val durationMinutes: Int,
    val estimatedCalories: Int,
    val costSavedIdr: Int,
    val moodAfter: String,
    val lowImpactUsed: Boolean,
    val completedAtMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "user_goals")
data class UserGoalEntity(
    @PrimaryKey val id: Int = 1,
    val userDisplayName: String = "Sahabat Aktif",
    val dailyTargetMinutes: Int = 20,
    val weeklyTargetSessions: Int = 4,
    val preferredLowImpact: Boolean = false
)

@Entity(tableName = "trial_feedback")
data class TrialFeedbackEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val testerName: String,
    val testerBackground: String,
    val rating: Int,
    val feedbackNote: String,
    val testedAtMillis: Long = System.currentTimeMillis()
)
