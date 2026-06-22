package com.tui.tuinder.domain.usecase

import com.tui.tuinder.domain.model.Holiday
import com.tui.tuinder.domain.repository.HolidayRepository
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class GetHolidaysUseCaseTest {

    private val fakeHolidays = listOf(
        Holiday("1", "Christmas", "December 25", "United States", "A winter holiday."),
        Holiday("2", "Diwali", "November 1", "India", "Festival of Lights.")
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
