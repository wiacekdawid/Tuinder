package com.tui.tuinder.data.remote

import com.tui.tuinder.domain.model.Holiday

data class HolidayDto(
    val id: String,
    val name: String,
    val date: String,
    val country: String,
    val description: String
)

fun HolidayDto.toDomain() = Holiday(
    id = id,
    name = name,
    date = date,
    country = country,
    description = description
)
