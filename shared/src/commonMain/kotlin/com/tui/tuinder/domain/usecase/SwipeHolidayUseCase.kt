package com.tui.tuinder.domain.usecase

import com.tui.tuinder.domain.repository.HolidayRepository

class SwipeHolidayUseCase(private val repository: HolidayRepository) {
    suspend operator fun invoke(holidayId: String, liked: Boolean) {
        if (liked) repository.likeHoliday(holidayId)
        else repository.dislikeHoliday(holidayId)
    }
}
