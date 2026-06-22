package com.tui.tuinder.di

import com.tui.tuinder.data.remote.HolidayApi
import com.tui.tuinder.data.remote.MockHolidayApi
import com.tui.tuinder.data.repository.HolidayRepositoryImpl
import com.tui.tuinder.domain.repository.HolidayRepository
import com.tui.tuinder.domain.usecase.GetHolidaysUseCase
import com.tui.tuinder.domain.usecase.SwipeHolidayUseCase
import com.tui.tuinder.presentation.HolidayViewModel

/**
 * Manual dependency injection container.
 *
 * Each dependency is constructed once and reused (singleton scope).
 * Dependencies flow inward: data → domain → presentation.
 * No layer reaches outward; each depends only on the interface above it.
 */
object AppModule {

    private val holidayApi: HolidayApi = MockHolidayApi()

    private val holidayRepository: HolidayRepository = HolidayRepositoryImpl(holidayApi)

    private val getHolidaysUseCase: GetHolidaysUseCase = GetHolidaysUseCase(holidayRepository)

    private val swipeHolidayUseCase: SwipeHolidayUseCase = SwipeHolidayUseCase(holidayRepository)

    fun provideHolidayViewModel(): HolidayViewModel =
        HolidayViewModel(
            getHolidaysUseCase = getHolidaysUseCase,
            swipeHolidayUseCase = swipeHolidayUseCase
        )
}
