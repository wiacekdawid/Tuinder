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
            assertTrue(holiday.date.isNotEmpty(), "date must not be empty")
            assertTrue(holiday.country.isNotEmpty(), "country must not be empty")
            assertTrue(holiday.description.isNotEmpty(), "description must not be empty")
        }
    }

    @Test
    fun `likeHoliday does not throw`() = runTest {
        repository.getHolidays()
        repository.likeHoliday("1")
    }

    @Test
    fun `dislikeHoliday does not throw`() = runTest {
        repository.getHolidays()
        repository.dislikeHoliday("1")
    }

    @Test
    fun `DTOs are correctly mapped to domain models`() = runTest {
        val holidays = repository.getHolidays()
        val first = holidays.first()
        assertEquals("1", first.id)
        assertEquals("Christmas", first.name)
        assertEquals("United States", first.country)
    }
}
