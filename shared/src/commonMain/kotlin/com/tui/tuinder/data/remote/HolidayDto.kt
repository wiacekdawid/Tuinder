package com.tui.tuinder.data.remote

import com.tui.tuinder.domain.model.Holiday

data class HolidayDto(
    val id: String,
    val name: String,
    val location: String,
    val pricePerPerson: Double,
    val previousPrice: Double?,
    val discountText: String?,
    val rating: Double,
    val board: String,
    val deal: String?,
    val imageUrl: String,
    val features: List<String>,
    val durationInNights: Int
)

fun HolidayDto.toDomain() = Holiday(
    id = id,
    name = name,
    location = location,
    pricePerPerson = pricePerPerson,
    previousPrice = previousPrice,
    discountText = discountText,
    rating = rating,
    board = board,
    deal = deal,
    imageUrl = imageUrl,
    features = features,
    durationInNights = durationInNights
)
