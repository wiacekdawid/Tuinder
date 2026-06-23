package com.tui.tuinder.domain.usecase

import com.tui.tuinder.domain.model.Holiday
import com.tui.tuinder.domain.repository.HolidayRepository
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class GetHolidaysUseCaseTest {

    private val fakeHolidays = listOf(
        Holiday("026470T", "TUI BLUE Sensatori", "Crete, Greece", 1378.0, 1937.0, "£559 off", 4.2, "All Inclusive", null, "", listOf("Beachfront"), 7),
        Holiday("029476T", "TUI BLUE Nastro Azzurro", "Sorrento, Italy", 1250.0, 1888.0, "£638 off", 4.5, "All Inclusive", null, "", listOf("Rooftop bar"), 7)
    )

    private val successRepository = object : HolidayRepository {
        override suspend fun getHolidays() = fakeHolidays
        override suspend fun likeHoliday(holidayId: String) {}
        override suspend fun dislikeHoliday(holidayId: String) {}
    }

    private val failingRepository = object : HolidayRepository {
        override suspend fun getHolidays() = throw RuntimeException("Network error")
        override suspend fun likeHoliday(holidayId: String) {}
        override suspend fun dislikeHoliday(holidayId: String) {}
    }

    @Test
    fun `returns holidays from repository`() = runTest {
        val useCase = GetHolidaysUseCase(successRepository)
        val result = useCase()
        assertEquals(fakeHolidays, result)
    }

    @Test
    fun `returns correct number of holidays`() = runTest {
        val useCase = GetHolidaysUseCase(successRepository)
        val result = useCase()
        assertEquals(2, result.size)
    }

    @Test
    fun `propagates exceptions from repository`() = runTest {
        val useCase = GetHolidaysUseCase(failingRepository)
        assertFailsWith<RuntimeException> { useCase() }
    }
}
