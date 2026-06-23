package com.tui.tuinder.presentation

import com.tui.tuinder.domain.model.Holiday
import com.tui.tuinder.domain.repository.HolidayRepository
import com.tui.tuinder.domain.usecase.GetHolidaysUseCase
import com.tui.tuinder.domain.usecase.SwipeHolidayUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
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

    @OptIn(ExperimentalCoroutinesApi::class)
    private val testDispatcher = UnconfinedTestDispatcher()

    private fun holiday(id: String, name: String) = Holiday(
        id = id, name = name, location = "Greece",
        pricePerPerson = 999.0, previousPrice = 1200.0, discountText = "£201 off",
        rating = 4.3, board = "All Inclusive", deal = null,
        imageUrl = "", features = listOf("Pool", "Beach"), durationInNights = 7
    )

    private val fakeHolidays = listOf(
        holiday("1", "Hotel Alpha"),
        holiday("2", "Hotel Beta"),
        holiday("3", "Hotel Gamma")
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

    @OptIn(ExperimentalCoroutinesApi::class)
    @BeforeTest
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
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
