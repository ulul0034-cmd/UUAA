package com.example.ui.viewmodel

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.ActivityLogEntity
import com.example.data.local.TrialFeedbackEntity
import com.example.data.local.UserGoalEntity
import com.example.data.model.FilterCriteria
import com.example.data.model.FitnessLevel
import com.example.data.model.RecommendedProgram
import com.example.data.model.SpaceCategory
import com.example.data.model.SportProgram
import com.example.data.repository.RekreAktifRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Calendar

@Immutable
data class RekreAktifUiState(
    val userGoal: UserGoalEntity = UserGoalEntity(),
    val activityLogs: List<ActivityLogEntity> = emptyList(),
    val todayActiveMinutes: Int = 0,
    val totalMinutes: Int = 0,
    val totalCalories: Int = 0,
    val totalCostSavedIdr: Int = 0,
    val weeklyDayMinutes: List<Pair<String, Int>> = emptyList(),
    val activeStreakDays: Int = 0,
    val trialFeedbacks: List<TrialFeedbackEntity> = emptyList()
)

class RekreAktifViewModel(
    private val repository: RekreAktifRepository
) : ViewModel() {

    private val _filterCriteria = MutableStateFlow(FilterCriteria())
    val filterCriteria: StateFlow<FilterCriteria> = _filterCriteria.asStateFlow()

    val recommendations: StateFlow<List<RecommendedProgram>> = _filterCriteria
        .map { criteria -> repository.getRecommendations(criteria) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = repository.getRecommendations(FilterCriteria())
        )

    init {
        viewModelScope.launch {
            repository.ensureDefaultGoal()
        }
    }

    val uiState: StateFlow<RekreAktifUiState> = combine(
        repository.userGoal,
        repository.activityLogs,
        repository.trialFeedbacks
    ) { goal, logs, feedbacks ->
        val todayMinutes = computeTodayMinutes(logs)
        val totalMinutes = logs.sumOf { it.durationMinutes }
        val totalCalories = logs.sumOf { it.estimatedCalories }
        val totalCostSaved = logs.sumOf { it.costSavedIdr }
        val weeklySeries = computeLast7DaysSeries(logs)
        val streakDays = computeStreakDays(logs)

        RekreAktifUiState(
            userGoal = goal,
            activityLogs = logs,
            todayActiveMinutes = todayMinutes,
            totalMinutes = totalMinutes,
            totalCalories = totalCalories,
            totalCostSavedIdr = totalCostSaved,
            weeklyDayMinutes = weeklySeries,
            activeStreakDays = streakDays,
            trialFeedbacks = feedbacks
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = RekreAktifUiState()
    )

    fun selectSpace(space: SpaceCategory?) {
        _filterCriteria.update { current ->
            current.copy(selectedSpace = if (current.selectedSpace == space) null else space)
        }
    }

    fun selectLevel(level: FitnessLevel?) {
        _filterCriteria.update { current ->
            current.copy(selectedLevel = if (current.selectedLevel == level) null else level)
        }
    }

    fun selectMaxDuration(minutes: Int?) {
        _filterCriteria.update { current ->
            current.copy(maxDurationMinutes = if (current.maxDurationMinutes == minutes) null else minutes)
        }
    }

    fun toggleLowImpactOnly() {
        _filterCriteria.update { current ->
            current.copy(lowImpactOnly = !current.lowImpactOnly)
        }
    }

    fun updateSearchQuery(query: String) {
        _filterCriteria.update { current ->
            current.copy(searchQuery = query)
        }
    }

    fun clearFilters() {
        _filterCriteria.value = FilterCriteria()
    }

    fun adjustDailyTarget(deltaMinutes: Int) {
        val currentTarget = uiState.value.userGoal.dailyTargetMinutes
        viewModelScope.launch {
            repository.updateDailyTarget(currentTarget + deltaMinutes)
        }
    }

    fun updateDisplayName(name: String) {
        viewModelScope.launch {
            repository.updateDisplayName(name)
        }
    }

    fun getProgramById(id: String): SportProgram {
        return repository.getProgramById(id)
    }

    fun deleteActivityLog(id: Int) {
        viewModelScope.launch {
            repository.deleteActivityLog(id)
        }
    }

    fun submitTrialFeedback(
        testerName: String,
        testerBackground: String,
        rating: Int,
        feedbackNote: String
    ) {
        viewModelScope.launch {
            repository.submitTrialFeedback(testerName, testerBackground, rating, feedbackNote)
        }
    }

    fun deleteTrialFeedback(id: Int) {
        viewModelScope.launch {
            repository.deleteTrialFeedback(id)
        }
    }

    private fun startOfDayMillis(daysAgo: Int): Long {
        val cal = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
            add(Calendar.DAY_OF_YEAR, -daysAgo)
        }
        return cal.timeInMillis
    }

    private fun computeTodayMinutes(logs: List<ActivityLogEntity>): Int {
        val todayStart = startOfDayMillis(0)
        return logs.filter { it.completedAtMillis >= todayStart }.sumOf { it.durationMinutes }
    }

    private fun computeLast7DaysSeries(logs: List<ActivityLogEntity>): List<Pair<String, Int>> {
        val dayLabels = arrayOf("Min", "Sen", "Sel", "Rab", "Kam", "Jum", "Sab")
        val result = mutableListOf<Pair<String, Int>>()
        for (daysAgo in 6 downTo 0) {
            val dayStart = startOfDayMillis(daysAgo)
            val dayEnd = dayStart + 86_400_000L
            val cal = Calendar.getInstance().apply { timeInMillis = dayStart }
            val label = dayLabels[cal.get(Calendar.DAY_OF_WEEK) - 1]
            val mins = logs
                .filter { it.completedAtMillis in dayStart until dayEnd }
                .sumOf { it.durationMinutes }
            result.add(label to mins)
        }
        return result
    }

    private fun computeStreakDays(logs: List<ActivityLogEntity>): Int {
        if (logs.isEmpty()) return 0
        var streak = 0
        var daysAgo = 0
        while (true) {
            val start = startOfDayMillis(daysAgo)
            val end = start + 86_400_000L
            val hasActivity = logs.any { it.completedAtMillis in start until end }
            if (hasActivity) {
                streak++
                daysAgo++
            } else if (daysAgo == 0) {
                daysAgo++
            } else {
                break
            }
        }
        return streak
    }

    class Factory(private val repository: RekreAktifRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return RekreAktifViewModel(repository) as T
        }
    }
}
