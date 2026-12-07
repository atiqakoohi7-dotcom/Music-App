package utils

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class ValidateCategoryGenreTest {
    @Test
    fun genresReturnsFullGenreSet() {
        assertEquals(3, categories.size)
        assertTrue(categories.contains("Pop"))
        assertTrue(categories.contains("Rock"))
        assertFalse(categories.contains(""))
    }

    @Test
    fun isValidCategoryTrueWhenCategoryExists() {
        assertTrue(isValidCategory("Pop"))
        assertTrue(isValidCategory("pop"))
        assertTrue(isValidCategory("ROCK"))
    }

    @Test
    fun isValidCategoryFalseWhenCategoryDoesNotExist() {
        assertFalse(isValidCategory("Classical"))
        assertFalse(isValidCategory("P0p"))
        assertFalse(isValidCategory(""))
    }

    val categories = setOf("Pop", "Rock", "Kpop")

    fun isValidCategory(categoryToCheck: String?): Boolean {
        for (category in categories) {
            if (category.equals(categoryToCheck, ignoreCase = true)) {
                return true
            }
        }
        return false
    }
}
