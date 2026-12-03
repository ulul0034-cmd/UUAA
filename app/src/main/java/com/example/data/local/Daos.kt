package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ActivityLogDao {
    @Query("SELECT * FROM activity_logs ORDER BY completedAtMillis DESC")
    fun observeAllLogs(): Flow<List<ActivityLogEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLog(log: ActivityLogEntity)

    @Query("DELETE FROM activity_logs WHERE id = :id")
    suspend fun deleteLogById(id: Int)
}

@Dao
interface UserGoalDao {
    @Query("SELECT * FROM user_goals WHERE id = 1")
    fun observeUserGoal(): Flow<UserGoalEntity?>

    @Query("SELECT * FROM user_goals WHERE id = 1")
    suspend fun getUserGoalOnce(): UserGoalEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertUserGoal(goal: UserGoalEntity)
}

@Dao
interface TrialFeedbackDao {
    @Query("SELECT * FROM trial_feedback ORDER BY testedAtMillis DESC")
    fun observeAllFeedback(): Flow<List<TrialFeedbackEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFeedback(feedback: TrialFeedbackEntity)

    @Query("DELETE FROM trial_feedback WHERE id = :id")
    suspend fun deleteFeedbackById(id: Int)
}
