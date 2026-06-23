package com.tui.tuinder.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tui.tuinder.domain.model.Holiday
import com.tui.tuinder.domain.usecase.GetHolidaysUseCase
import com.tui.tuinder.domain.usecase.SwipeHolidayUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class HolidayUiState(
    val holidays: List<Holiday> = emptyList(),
    val currentIndex: Int = 0,
    val likedCount: Int = 0,
    val isLoading: Boolean = false,
    val error: String? = null
) {
    val currentHoliday: Holiday? get() = holidays.getOrNull(currentIndex)
    val isFinished: Boolean get() = !isLoading && error == null && holidays.isNotEmpty() && currentIndex >= holidays.size
    val remaining: Int get() = (holidays.size - currentIndex).coerceAtLeast(0)
}

class HolidayViewModel(
    private val getHolidaysUseCase: GetHolidaysUseCase,
    private val swipeHolidayUseCase: SwipeHolidayUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HolidayUiState())
    val uiState: StateFlow<HolidayUiState> = _uiState.asStateFlow()

    init {
        loadHolidays()
    }

    fun loadHolidays() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            try {
                val holidays = getHolidaysUseCase()
                _uiState.update { it.copy(holidays = holidays, currentIndex = 0, likedCount = 0, isLoading = false) }
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = e.message ?: "Unknown error") }
            }
        }
    }

    fun onSwipeRight() {
        // TODO [Exercise 1a]: Record that the user liked this holiday using swipeHolidayUseCase,
        //  then advance to the next card by incrementing currentIndex and likedCount.
    }

    fun onSwipeLeft() {
        // TODO [Exercise 1b]: Record that the user disliked this holiday using swipeHolidayUseCase,
        //  then advance to the next card by incrementing currentIndex.
    }
}
