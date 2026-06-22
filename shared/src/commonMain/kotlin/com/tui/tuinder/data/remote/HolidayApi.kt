package com.tui.tuinder.data.remote

interface HolidayApi {
    suspend fun fetchHolidays(): List<HolidayDto>
}
