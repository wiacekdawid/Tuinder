package com.tui.tuinder.data.remote

import kotlinx.coroutines.delay

class MockHolidayApi : HolidayApi {
    override suspend fun fetchHolidays(): List<HolidayDto> {
        delay(800) // simulate network latency
        return listOf(
            HolidayDto(
                id = "1",
                name = "Christmas",
                date = "December 25",
                country = "United States",
                description = "Celebrates the birth of Jesus Christ with gift-giving and family gatherings."
            ),
            HolidayDto(
                id = "2",
                name = "Diwali",
                date = "November 1",
                country = "India",
                description = "The Festival of Lights symbolizing the victory of light over darkness."
            ),
            HolidayDto(
                id = "3",
                name = "Carnival",
                date = "February 28",
                country = "Brazil",
                description = "A vibrant festival with massive parades, costumes, and samba dancing."
            ),
            HolidayDto(
                id = "4",
                name = "Hanami",
                date = "March 27",
                country = "Japan",
                description = "Cherry blossom viewing — a centuries-old tradition celebrating nature's renewal."
            ),
            HolidayDto(
                id = "5",
                name = "Oktoberfest",
                date = "September 21",
                country = "Germany",
                description = "The world's largest beer festival, rooted in Bavarian folk culture."
            ),
            HolidayDto(
                id = "6",
                name = "Day of the Dead",
                date = "November 1",
                country = "Mexico",
                description = "A colorful celebration honoring deceased loved ones with altars and marigolds."
            ),
            HolidayDto(
                id = "7",
                name = "Midsummer",
                date = "June 21",
                country = "Sweden",
                description = "Celebrating the summer solstice with dancing around a maypole and flower crowns."
            ),
            HolidayDto(
                id = "8",
                name = "Lunar New Year",
                date = "January 29",
                country = "China",
                description = "The most important Chinese festival, welcoming the new year with fireworks and family."
            ),
            HolidayDto(
                id = "9",
                name = "Thanksgiving",
                date = "November 28",
                country = "United States",
                description = "A harvest festival of gratitude, celebrated with a large family meal."
            ),
            HolidayDto(
                id = "10",
                name = "Holi",
                date = "March 14",
                country = "India",
                description = "The Festival of Colors celebrating spring and the triumph of good over evil."
            )
        )
    }
}
