package com.tui.tuinder.data.repository

import com.tui.tuinder.data.remote.MockHolidayApi
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class HolidayRepositoryImplTest {

    private val api = MockHolidayApi()
    private val repository = HolidayRepositoryImpl(api)

    @Test
    fun `getHolidays returns non-empty list`() = runTest {
        val holidays = repository.getHolidays()
        assertTrue(holidays.isNotEmpty())
    }

    @Test
    fun `all holidays have non-empty fields`() = runTest {
        val holidays = repository.getHolidays()
        holidays.forEach { holiday ->
            assertTrue(holiday.id.isNotEmpty(), "id must not be empty")
            assertTrue(holiday.name.isNotEmpty(), "name must not be empty")
            assertTrue(holiday.location.isNotEmpty(), "location must not be empty")
            assertTrue(holiday.board.isNotEmpty(), "board must not be empty")
            assertTrue(holiday.features.isNotEmpty(), "features must not be empty")
            assertTrue(holiday.pricePerPerson > 0, "price must be positive")
        }
    }

    @Test
    fun `likeHoliday does not throw`() = runTest {
        repository.likeHoliday("026470T")
    }

    @Test
    fun `dislikeHoliday does not throw`() = runTest {
        repository.dislikeHoliday("026470T")
    }

    @Test
    fun `DTOs are correctly mapped to domain models`() = runTest {
        val holidays = repository.getHolidays()
        val first = holidays.first()
        assertEquals("026470T", first.id)
        assertEquals("TUI BLUE Sensatori Atlantica Caldera Palace", first.name)
        assertEquals("Lyttos Beach, Crete, Greece", first.location)
        assertEquals(1378.0, first.pricePerPerson)
        assertEquals(7, first.durationInNights)
    }

    @Test
    fun `all holidays are loaded`() = runTest {
        val holidays = repository.getHolidays()
        assertEquals(50, holidays.size)
    }
}
