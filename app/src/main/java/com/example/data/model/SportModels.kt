package com.example.data.model

import androidx.compose.runtime.Immutable

enum class SpaceCategory(val label: String, val subLabel: String) {
    NARROW_INDOOR("Ruang Sempit", "Kamar/Kos 2x2m"),
    PORCH_YARD("Teras & Halaman", "Area Rumah"),
    PUBLIC_PARK("Taman Publik", "Ruang Terbuka")
}

enum class FitnessLevel(val label: String) {
    BEGINNER("Beginner"),
    LOW_IMPACT("Low-Impact"),
    MODERATE("Moderate")
}

@Immutable
data class ExerciseStep(
    val id: String,
    val nameEn: String,
    val subtitleId: String,
    val durationSeconds: Int,
    val restAfterSeconds: Int,
    val targetMuscles: String,
    val instructionsId: List<String>,
    val lowImpactMod: String,
    val breathingCue: String
)

@Immutable
data class SportProgram(
    val id: String,
    val title: String,
    val tagline: String,
    val spaceCategory: SpaceCategory,
    val fitnessLevel: FitnessLevel,
    val durationMinutes: Int,
    val estimatedCalories: Int,
    val estimatedGymCostSavedIdr: Int,
    val sdg1Note: String,
    val sdg3Note: String,
    val inclusivityBadges: List<String>,
    val steps: List<ExerciseStep>
)

@Immutable
data class FilterCriteria(
    val selectedSpace: SpaceCategory? = null,
    val selectedLevel: FitnessLevel? = null,
    val maxDurationMinutes: Int? = null,
    val lowImpactOnly: Boolean = false,
    val searchQuery: String = ""
)

@Immutable
data class RecommendedProgram(
    val program: SportProgram,
    val matchScore: Int,
    val matchReason: String
)
