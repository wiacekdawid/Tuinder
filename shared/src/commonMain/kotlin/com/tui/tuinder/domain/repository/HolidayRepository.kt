package com.tui.tuinder.domain.repository

import com.tui.tuinder.domain.model.Holiday

interface HolidayRepository {
    suspend fun getHolidays(): List<Holiday>
    suspend fun likeHoliday(holidayId: String)
    suspend fun dislikeHoliday(holidayId: String)
}
