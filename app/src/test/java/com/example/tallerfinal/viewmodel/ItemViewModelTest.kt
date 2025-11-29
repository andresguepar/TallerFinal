package com.example.tallerfinal.viewmodel

import org.junit.Assert.*
import org.junit.Test

class ItemViewModelTest {

    @Test
    fun `given blank title when validating then returns false`() {
        // Given: a blank title
        val title = "   "

        // When: validation is executed
        val result = ItemViewModel.isValidTitle(title)

        // Then: result must be false
        assertFalse("Blank titles should be invalid", result)
    }

    @Test
    fun `given non blank title when validating then returns true`() {
        // Given: a proper title
        val title = "Mi nueva tarea"

        // When: validation is executed
        val result = ItemViewModel.isValidTitle(title)

        // Then: result must be true
        assertTrue("Non-blank title should be valid", result)
    }
}
