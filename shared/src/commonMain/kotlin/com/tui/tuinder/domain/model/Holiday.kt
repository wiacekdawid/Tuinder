package com.tui.tuinder.domain.model

data class Holiday(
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
