package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.model.ExerciseStep
import com.example.data.model.SportProgram
import com.example.data.repository.RekreAktifRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class WorkoutPhase {
    ACTIVE,
    REST,
    COMPLETED
}

data class WorkoutPlayerUiState(
    val program: SportProgram? = null,
    val currentStepIndex: Int = 0,
    val phase: WorkoutPhase = WorkoutPhase.ACTIVE,
    val remainingSeconds: Int = 0,
    val totalPhaseSeconds: Int = 1,
    val isRunning: Boolean = false,
    val lowImpactMode: Boolean = false,
    val elapsedSeconds: Int = 0,
    val selectedMood: String = "Segar",
    val isSaved: Boolean = false
) {
    val currentStep: ExerciseStep?
        get() = program?.steps?.getOrNull(currentStepIndex)
}

class WorkoutPlayerViewModel(
    private val repository: RekreAktifRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(WorkoutPlayerUiState())
    val uiState: StateFlow<WorkoutPlayerUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null

    fun startSession(programId: String, lowImpactMode: Boolean) {
        timerJob?.cancel()
        val program = repository.getProgramById(programId)
        val firstDuration = program.steps.firstOrNull()?.durationSeconds ?: 30
        _uiState.value = WorkoutPlayerUiState(
            program = program,
            currentStepIndex = 0,
            phase = WorkoutPhase.ACTIVE,
            remainingSeconds = firstDuration,
            totalPhaseSeconds = firstDuration,
            isRunning = true,
            lowImpactMode = lowImpactMode,
            elapsedSeconds = 0,
            selectedMood = "Segar",
            isSaved = false
        )
        startTicker()
    }

    private fun startTicker() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                val state = _uiState.value
                if (!state.isRunning || state.phase == WorkoutPhase.COMPLETED) {
                    continue
                }
                if (state.remainingSeconds > 1) {
                    _uiState.update {
                        it.copy(
                            remainingSeconds = it.remainingSeconds - 1,
                            elapsedSeconds = it.elapsedSeconds + 1
                        )
                    }
                } else {
                    advancePhase()
                }
            }
        }
    }

    private fun advancePhase() {
        val state = _uiState.value
        val program = state.program ?: return
        val currentStep = program.steps.getOrNull(state.currentStepIndex) ?: return

        when (state.phase) {
            WorkoutPhase.ACTIVE -> {
                val hasNextStep = state.currentStepIndex < program.steps.lastIndex
                if (hasNextStep && currentStep.restAfterSeconds > 0) {
                    _uiState.update {
                        it.copy(
                            phase = WorkoutPhase.REST,
                            remainingSeconds = currentStep.restAfterSeconds,
                            totalPhaseSeconds = currentStep.restAfterSeconds,
                            elapsedSeconds = it.elapsedSeconds + 1
                        )
                    }
                } else if (hasNextStep) {
                    val nextIdx = state.currentStepIndex + 1
                    val nextDur = program.steps[nextIdx].durationSeconds
                    _uiState.update {
                        it.copy(
                            currentStepIndex = nextIdx,
                            phase = WorkoutPhase.ACTIVE,
                            remainingSeconds = nextDur,
                            totalPhaseSeconds = nextDur,
                            elapsedSeconds = it.elapsedSeconds + 1
                        )
                    }
                } else {
                    _uiState.update {
                        it.copy(
                            phase = WorkoutPhase.COMPLETED,
                            remainingSeconds = 0,
                            isRunning = false,
                            elapsedSeconds = it.elapsedSeconds + 1
                        )
                    }
                    timerJob?.cancel()
                }
            }

            WorkoutPhase.REST -> {
                val nextIdx = state.currentStepIndex + 1
                if (nextIdx <= program.steps.lastIndex) {
                    val nextDur = program.steps[nextIdx].durationSeconds
                    _uiState.update {
                        it.copy(
                            currentStepIndex = nextIdx,
                            phase = WorkoutPhase.ACTIVE,
                            remainingSeconds = nextDur,
                            totalPhaseSeconds = nextDur,
                            elapsedSeconds = it.elapsedSeconds + 1
                        )
                    }
                } else {
                    _uiState.update {
                        it.copy(
                            phase = WorkoutPhase.COMPLETED,
                            remainingSeconds = 0,
                            isRunning = false
                        )
                    }
                    timerJob?.cancel()
                }
            }

            WorkoutPhase.COMPLETED -> Unit
        }
    }

    fun togglePlayPause() {
        _uiState.update { it.copy(isRunning = !it.isRunning) }
    }

    fun skipToNextStep() {
        val state = _uiState.value
        val program = state.program ?: return
        if (state.phase == WorkoutPhase.REST) {
            val nextIdx = state.currentStepIndex + 1
            if (nextIdx <= program.steps.lastIndex) {
                val dur = program.steps[nextIdx].durationSeconds
                _uiState.update {
                    it.copy(
                        currentStepIndex = nextIdx,
                        phase = WorkoutPhase.ACTIVE,
                        remainingSeconds = dur,
                        totalPhaseSeconds = dur
                    )
                }
            }
            return
        }

        val nextIdx = state.currentStepIndex + 1
        if (nextIdx <= program.steps.lastIndex) {
            val dur = program.steps[nextIdx].durationSeconds
            _uiState.update {
                it.copy(
                    currentStepIndex = nextIdx,
                    phase = WorkoutPhase.ACTIVE,
                    remainingSeconds = dur,
                    totalPhaseSeconds = dur
                )
            }
        } else {
            _uiState.update {
                it.copy(
                    phase = WorkoutPhase.COMPLETED,
                    remainingSeconds = 0,
                    isRunning = false
                )
            }
            timerJob?.cancel()
        }
    }

    fun previousStep() {
        val state = _uiState.value
        val program = state.program ?: return
        val prevIdx = (state.currentStepIndex - 1).coerceAtLeast(0)
        val dur = program.steps[prevIdx].durationSeconds
        _uiState.update {
            it.copy(
                currentStepIndex = prevIdx,
                phase = WorkoutPhase.ACTIVE,
                remainingSeconds = dur,
                totalPhaseSeconds = dur
            )
        }
    }

    fun toggleLowImpactMode() {
        _uiState.update { it.copy(lowImpactMode = !it.lowImpactMode) }
    }

    fun completeEarly() {
        timerJob?.cancel()
        _uiState.update {
            it.copy(
                phase = WorkoutPhase.COMPLETED,
                remainingSeconds = 0,
                isRunning = false
            )
        }
    }

    fun selectMood(mood: String) {
        _uiState.update { it.copy(selectedMood = mood) }
    }

    fun saveWorkoutLog(onSaved: () -> Unit) {
        val state = _uiState.value
        val program = state.program ?: return
        if (state.isSaved) {
            onSaved()
            return
        }
        val minutes = (state.elapsedSeconds / 60).coerceAtLeast(
            if (state.elapsedSeconds >= 30) 1 else program.durationMinutes
        )
        viewModelScope.launch {
            repository.logCompletedWorkout(
                program = program,
                actualDurationMinutes = minutes,
                moodAfter = state.selectedMood,
                lowImpactUsed = state.lowImpactMode
            )
            _uiState.update { it.copy(isSaved = true) }
            onSaved()
        }
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }

    class Factory(private val repository: RekreAktifRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return WorkoutPlayerViewModel(repository) as T
        }
    }
}
