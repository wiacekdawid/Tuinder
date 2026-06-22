package com.tui.tuinder.domain.usecase

import com.tui.tuinder.domain.model.Holiday
import com.tui.tuinder.domain.repository.HolidayRepository

class GetHolidaysUseCase(private val repository: HolidayRepository) {
    suspend operator fun invoke(): List<Holiday> = repository.getHolidays()
}
