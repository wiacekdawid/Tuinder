package com.tui.tuinder.presentation

import com.tui.tuinder.domain.model.Holiday
import com.tui.tuinder.domain.repository.HolidayRepository
import com.tui.tuinder.domain.usecase.GetHolidaysUseCase
import com.tui.tuinder.domain.usecase.SwipeHolidayUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class HolidayViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()

    private val fakeHolidays = listOf(
        Holiday("1", "Christmas", "December 25", "United States", "A winter holiday."),
        Holiday("2", "Diwali", "November 1", "India", "Festival of Lights."),
        Holiday("3", "Carnival", "February 28", "Brazil", "Colorful parade festival.")
    )

    private val fakeRepository = object : HolidayRepository {
        override suspend fun getHolidays() = fakeHolidays
        override suspend fun likeHoliday(holidayId: String) {}
        override suspend fun dislikeHoliday(holidayId: String) {}
    }

    private fun buildViewModel() = HolidayViewModel(
        getHolidaysUseCase = GetHolidaysUseCase(fakeRepository),
        swipeHolidayUseCase = SwipeHolidayUseCase(fakeRepository)
    )

    @BeforeTest
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `after init state is loaded with holidays`() {
        val viewModel = buildViewModel()
        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertNull(state.error)
        assertEquals(fakeHolidays, state.holidays)
    }

    @Test
    fun `first holiday is shown as current`() {
        val viewModel = buildViewModel()
        assertEquals(fakeHolidays.first(), viewModel.uiState.value.currentHoliday)
    }

    @Test
    fun `swipe right increments index and liked count`() {
        val viewModel = buildViewModel()
        viewModel.onSwipeRight()
        val state = viewModel.uiState.value
        assertEquals(1, state.currentIndex)
        assertEquals(1, state.likedCount)
    }

    @Test
    fun `swipe left increments index without incrementing liked count`() {
        val viewModel = buildViewModel()
        viewModel.onSwipeLeft()
        val state = viewModel.uiState.value
        assertEquals(1, state.currentIndex)
        assertEquals(0, state.likedCount)
    }

    @Test
    fun `swiping all cards marks state as finished`() {
        val viewModel = buildViewModel()
        repeat(fakeHolidays.size) { viewModel.onSwipeRight() }
        assertTrue(viewModel.uiState.value.isFinished)
        assertNull(viewModel.uiState.value.currentHoliday)
    }

    @Test
    fun `remaining count decreases on each swipe`() {
        val viewModel = buildViewModel()
        assertEquals(3, viewModel.uiState.value.remaining)
        viewModel.onSwipeLeft()
        assertEquals(2, viewModel.uiState.value.remaining)
        viewModel.onSwipeRight()
        assertEquals(1, viewModel.uiState.value.remaining)
    }

    @Test
    fun `loadHolidays resets state`() {
        val viewModel = buildViewModel()
        viewModel.onSwipeRight()
        viewModel.onSwipeRight()
        viewModel.loadHolidays()
        val state = viewModel.uiState.value
        assertEquals(0, state.currentIndex)
        assertEquals(0, state.likedCount)
        assertNotNull(state.currentHoliday)
    }
}
