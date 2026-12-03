package com.example

import com.example.data.catalog.SportCatalog
import com.example.data.model.FilterCriteria
import com.example.data.model.FitnessLevel
import com.example.data.model.SpaceCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SportCatalogTest {

    @Test
    fun `recommendPrograms returns all programs when criteria is empty`() {
        val results = SportCatalog.recommendPrograms(FilterCriteria())
        assertEquals(SportCatalog.programs.size, results.size)
    }

    @Test
    fun `recommendPrograms prioritizes matching space and low impact`() {
        val results = SportCatalog.recommendPrograms(
            FilterCriteria(
                selectedSpace = SpaceCategory.NARROW_INDOOR,
                lowImpactOnly = true,
                maxDurationMinutes = 10
            )
        )
        assertTrue(results.isNotEmpty())
        assertTrue(results.all { it.program.durationMinutes <= 10 })
        assertTrue(
            results.all {
                it.program.fitnessLevel == FitnessLevel.LOW_IMPACT ||
                    it.program.fitnessLevel == FitnessLevel.BEGINNER
            }
        )
        assertEquals(SpaceCategory.NARROW_INDOOR, results.first().program.spaceCategory)
    }

    @Test
    fun `search query matches exercise names in English`() {
        val results = SportCatalog.recommendPrograms(FilterCriteria(searchQuery = "Wall Push-Up"))
        assertTrue(results.any { it.program.id == "chair_wall_joint_care" })
    }
}
