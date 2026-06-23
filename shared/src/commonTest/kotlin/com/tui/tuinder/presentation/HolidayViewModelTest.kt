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
        // TODO [Exercise 2a]: Assert that currentIndex is 1 after swiping right
        // TODO [Exercise 2a]: Assert that likedCount is 1 after swiping right
    }

    @Test
    fun `swipe left increments index without incrementing liked count`() {
        val viewModel = buildViewModel()
        viewModel.onSwipeLeft()
        val state = viewModel.uiState.value
        // TODO [Exercise 2b]: Assert that currentIndex is 1 after swiping left
        // TODO [Exercise 2b]: Assert that likedCount is still 0 (swipe left does not like)
    }

    @Test
    fun `swiping all cards marks state as finished`() {
        val viewModel = buildViewModel()
        repeat(fakeHolidays.size) { viewModel.onSwipeRight() }
        // TODO [Exercise 2c]: Assert that isFinished is true once all cards have been swiped
        // TODO [Exercise 2c]: Assert that currentHoliday is null when there are no more cards
    }

    @Test
    fun `remaining count decreases on each swipe`() {
        val viewModel = buildViewModel()
        // TODO [Exercise 2d]: Assert that remaining starts at 3 (fakeHolidays.size)
        viewModel.onSwipeLeft()
        // TODO [Exercise 2d]: Assert that remaining is 2 after one swipe
        viewModel.onSwipeRight()
        // TODO [Exercise 2d]: Assert that remaining is 1 after two swipes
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
