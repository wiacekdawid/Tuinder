package com.tui.tuinder.data.repository

import com.tui.tuinder.data.remote.HolidayApi
import com.tui.tuinder.data.remote.toDomain
import com.tui.tuinder.domain.model.Holiday
import com.tui.tuinder.domain.repository.HolidayRepository

class HolidayRepositoryImpl(private val api: HolidayApi) : HolidayRepository {

    private val likedIds = mutableSetOf<String>()
    private val dislikedIds = mutableSetOf<String>()

    override suspend fun getHolidays(): List<Holiday> =
        api.fetchHolidays().map { it.toDomain() }

    override suspend fun likeHoliday(holidayId: String) {
        likedIds.add(holidayId)
    }

    override suspend fun dislikeHoliday(holidayId: String) {
        dislikedIds.add(holidayId)
    }
}
