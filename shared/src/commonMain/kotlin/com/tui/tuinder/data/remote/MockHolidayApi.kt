package com.tui.tuinder.data.remote

import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

private val images = listOf(
    "https://images.unsplash.com/photo-1571896349842-33c89424de2d?w=800&q=80",
    "https://images.unsplash.com/photo-1516483638261-f4dbaf036963?w=800&q=80",
    "https://images.unsplash.com/photo-1544551763-46a013bb70d5?w=800&q=80",
    "https://images.unsplash.com/photo-1501854140801-50d01698950b?w=800&q=80",
    "https://images.unsplash.com/photo-1555993539-1732b0258235?w=800&q=80",
    "https://images.unsplash.com/photo-1528360983277-13d401cdc186?w=800&q=80",
    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=800&q=80",
    "https://images.unsplash.com/photo-1476514525535-07fb3b4ae5f1?w=800&q=80",
    "https://images.unsplash.com/photo-1520250497591-112f2f40a3f4?w=800&q=80",
    "https://images.unsplash.com/photo-1519046904884-53103b34b206?w=800&q=80",
    "https://images.unsplash.com/photo-1436491865332-7a61a109cc05?w=800&q=80",
    "https://images.unsplash.com/photo-1469474968028-56623f02e42e?w=800&q=80",
)

private fun img(index: Int) = images[index % images.size]

class MockHolidayApi : HolidayApi {
    override suspend fun fetchHolidays(): List<HolidayDto> {
        delay(800.milliseconds)
        return listOf(
            HolidayDto(
                id = "026470T", name = "TUI BLUE Sensatori Atlantica Caldera Palace",
                location = "Lyttos Beach, Crete, Greece",
                pricePerPerson = 1378.00, previousPrice = 1937.00,
                discountText = "Includes £559pp discount",
                rating = 4.2, board = "All Inclusive", deal = null,
                imageUrl = img(0),
                features = listOf("Zones for adults and families", "Luxe rooms, swim-ups and suites", "Beachfront setting"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "029476T", name = "TUI BLUE Nastro Azzurro",
                location = "Piano di Sorrento, Sorrento Coast, Italy",
                pricePerPerson = 1250.00, previousPrice = 1888.00,
                discountText = "Includes £638pp discount",
                rating = 4.5, board = "All Inclusive", deal = null,
                imageUrl = img(1),
                features = listOf("As seen on The World Cook", "Views of the Bay of Naples", "Rooftop bar"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "972951T", name = "Bellevue Club",
                location = "Alcudia, Majorca, Spain",
                pricePerPerson = 684.00, previousPrice = 1080.00,
                discountText = "Includes £396pp discount",
                rating = 2.7, board = "Self Catering", deal = "Great Deal - Now 37% OFF",
                imageUrl = img(2),
                features = listOf("11 pools", "5 restaurants", "Lots of activities"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "047367T", name = "Coral Sea Aqua Club",
                location = "Sharm El Sheikh, Egypt",
                pricePerPerson = 889.00, previousPrice = 1290.00,
                discountText = "Includes £401pp discount",
                rating = 4.6, board = "All Inclusive", deal = "Great Deal - Now 31% OFF",
                imageUrl = img(3),
                features = listOf("10-minute walk to a beach", "Wave pool and waterpark", "4 restaurants"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "013885T", name = "Hotel Sun Palace",
                location = "Faliraki, Rhodes, Greece",
                pricePerPerson = 731.00, previousPrice = 1428.00,
                discountText = "Includes £697pp discount",
                rating = 4.0, board = "All Inclusive", deal = "Great Deal - Now 49% OFF",
                imageUrl = img(4),
                features = listOf("10-minute walk to a beach", "Slide-filled waterpark", "Greek à la carte restaurant"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "971928T", name = "TUI BLUE Matta Village",
                location = "Olbia Area, Sardinia, Italy",
                pricePerPerson = 1189.00, previousPrice = 1791.00,
                discountText = "Includes £602pp discount",
                rating = 4.3, board = "All Inclusive", deal = "Great Deal - Now 34% OFF",
                imageUrl = img(5),
                features = listOf("Peaceful atmosphere", "4 bars and restaurants", "Beachfront location"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "960130T", name = "Riu Cabo Verde",
                location = "Sal, Cape Verde",
                pricePerPerson = 818.00, previousPrice = 1406.00,
                discountText = "Includes £588pp discount",
                rating = 4.3, board = "All Inclusive", deal = "Great Deal - Now 42% OFF",
                imageUrl = img(6),
                features = listOf("Adults only", "Around-the-clock All Inclusive", "On a beach"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "046945T", name = "Grand Sirenis Riviera Maya Resort and Spa",
                location = "Riviera Maya, Mexico",
                pricePerPerson = 1459.00, previousPrice = 1569.00,
                discountText = "Includes £110pp discount",
                rating = 4.3, board = "All Inclusive", deal = null,
                imageUrl = img(7),
                features = listOf("On a beach", "10 restaurants", "Luxury spa"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "027826T", name = "Ekati Mare Lifestyle Resort",
                location = "Kavos, Corfu, Greece",
                pricePerPerson = 610.00, previousPrice = 1077.00,
                discountText = "Includes £467pp discount",
                rating = 4.4, board = "Half Board", deal = "Great Deal - Now 43% OFF",
                imageUrl = img(8),
                features = listOf("Laidback atmosphere", "Beachy location", "2 outdoor pools"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "946717T", name = "Barcelo Marine Boa Vista",
                location = "Boa Vista, Cape Verde",
                pricePerPerson = 827.00, previousPrice = 1426.00,
                discountText = "Includes £599pp discount",
                rating = 4.3, board = "All Inclusive", deal = "Great Deal - Now 42% OFF",
                imageUrl = img(9),
                features = listOf("New from 2025", "Just for adults", "Beachfront postcode"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "002334T", name = "Leonardo Laura Beach & Splash Resort",
                location = "Paphos, Cyprus",
                pricePerPerson = 1087.00, previousPrice = 1169.00,
                discountText = "Includes £82pp discount",
                rating = 4.0, board = "All Inclusive", deal = null,
                imageUrl = img(10),
                features = listOf("Beachfront setting", "Free access to a waterpark", "Onsite cinema"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "038201T", name = "IBEROSTAR Selection Anthelia",
                location = "Costa Adeje, Tenerife, Spain",
                pricePerPerson = 1125.00, previousPrice = 1450.00,
                discountText = "Includes £325pp discount",
                rating = 4.7, board = "All Inclusive", deal = null,
                imageUrl = img(11),
                features = listOf("Swim-up rooms available", "Beachfront location", "Adults only"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "051234T", name = "Labranda Sandy Beach",
                location = "Corralejo, Fuerteventura, Spain",
                pricePerPerson = 679.00, previousPrice = 925.00,
                discountText = "Includes £246pp discount",
                rating = 3.9, board = "All Inclusive", deal = "Great Deal - Now 27% OFF",
                imageUrl = img(0),
                features = listOf("Direct beach access", "Kids club", "5 swimming pools"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "064512T", name = "Sunprime Alanya Beach",
                location = "Alanya, Turkey",
                pricePerPerson = 695.00, previousPrice = 1050.00,
                discountText = "Includes £355pp discount",
                rating = 4.1, board = "All Inclusive", deal = "Great Deal - Now 34% OFF",
                imageUrl = img(1),
                features = listOf("Adults only", "Rooftop infinity pool", "On the beach"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "073489T", name = "TUI BLUE Sarigerme Park",
                location = "Dalaman, Turkey",
                pricePerPerson = 895.00, previousPrice = 1240.00,
                discountText = "Includes £345pp discount",
                rating = 4.4, board = "All Inclusive", deal = "Great Deal - Now 28% OFF",
                imageUrl = img(2),
                features = listOf("Beachfront setting", "Kids water park", "Multiple dining options"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "082156T", name = "Labranda Marine Aquapark Resort",
                location = "Kos, Greece",
                pricePerPerson = 765.00, previousPrice = 1180.00,
                discountText = "Includes £415pp discount",
                rating = 3.8, board = "All Inclusive", deal = "Great Deal - Now 35% OFF",
                imageUrl = img(3),
                features = listOf("Huge waterpark on-site", "Steps from the beach", "Entertainment every night"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "091823T", name = "Melia Buenavista",
                location = "Costa Adeje, Tenerife, Spain",
                pricePerPerson = 985.00, previousPrice = 1320.00,
                discountText = "Includes £335pp discount",
                rating = 4.5, board = "Half Board", deal = null,
                imageUrl = img(4),
                features = listOf("Clifftop infinity pool", "Spa & wellness centre", "Fine dining restaurant"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "104672T", name = "Hard Rock Hotel Tenerife",
                location = "Playa Paraiso, Tenerife, Spain",
                pricePerPerson = 1350.00, previousPrice = 1650.00,
                discountText = "Includes £300pp discount",
                rating = 4.8, board = "All Inclusive", deal = null,
                imageUrl = img(5),
                features = listOf("Rock Spa on site", "7 pools including adults only", "Live entertainment nightly"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "113445T", name = "Elba Lanzarote Royal Village Resort",
                location = "Playa Blanca, Lanzarote, Spain",
                pricePerPerson = 879.00, previousPrice = 1295.00,
                discountText = "Includes £416pp discount",
                rating = 4.2, board = "All Inclusive", deal = "Great Deal - Now 32% OFF",
                imageUrl = img(6),
                features = listOf("Volcanic landscape views", "Beachside setting", "4 pools"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "122789T", name = "Calypso Palace",
                location = "Zante Town, Zakynthos, Greece",
                pricePerPerson = 632.00, previousPrice = 950.00,
                discountText = "Includes £318pp discount",
                rating = 3.6, board = "All Inclusive", deal = "Great Deal - Now 34% OFF",
                imageUrl = img(7),
                features = listOf("Seafront location", "Family-friendly pools", "Beach bar"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "131056T", name = "Wyndham Grand Crete Mirabello Bay",
                location = "Elounda, Crete, Greece",
                pricePerPerson = 1190.00, previousPrice = 1580.00,
                discountText = "Includes £390pp discount",
                rating = 4.6, board = "Half Board", deal = null,
                imageUrl = img(8),
                features = listOf("Private beach", "Thalasso spa", "Panoramic bay views"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "140334T", name = "TUI BLUE Colonia Sant Jordi",
                location = "Colonia Sant Jordi, Mallorca, Spain",
                pricePerPerson = 998.00, previousPrice = 1390.00,
                discountText = "Includes £392pp discount",
                rating = 4.4, board = "All Inclusive", deal = null,
                imageUrl = img(9),
                features = listOf("Private beach", "Adults only", "Kayaking and paddle surfing"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "159678T", name = "Barcelo Fuerteventura Beach",
                location = "Caleta de Fuste, Fuerteventura, Spain",
                pricePerPerson = 742.00, previousPrice = 1025.00,
                discountText = "Includes £283pp discount",
                rating = 4.0, board = "All Inclusive", deal = "Great Deal - Now 28% OFF",
                imageUrl = img(10),
                features = listOf("Beachfront resort", "Watersports centre", "3 restaurants"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "168923T", name = "Salmakis Beach Resort & Spa",
                location = "Bodrum, Turkey",
                pricePerPerson = 842.00, previousPrice = 1210.00,
                discountText = "Includes £368pp discount",
                rating = 4.3, board = "Half Board", deal = "Great Deal - Now 30% OFF",
                imageUrl = img(11),
                features = listOf("Tiered gardens to the sea", "Spa & hammam", "Watersports on site"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "177234T", name = "Sunprime Miramare Beach",
                location = "Ialyssos, Rhodes, Greece",
                pricePerPerson = 755.00, previousPrice = 1095.00,
                discountText = "Includes £340pp discount",
                rating = 4.2, board = "All Inclusive", deal = "Great Deal - Now 31% OFF",
                imageUrl = img(0),
                features = listOf("Adults only", "Beachfront setting", "Champagne on arrival"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "186445T", name = "Princess Andriana Resort & Spa",
                location = "Kiotari, Rhodes, Greece",
                pricePerPerson = 1089.00, previousPrice = 1450.00,
                discountText = "Includes £361pp discount",
                rating = 4.7, board = "All Inclusive", deal = null,
                imageUrl = img(1),
                features = listOf("Private beach", "Thalassotherapy centre", "Butler service"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "195712T", name = "TUI BLUE Medusa",
                location = "Marmari, Kos, Greece",
                pricePerPerson = 895.00, previousPrice = 1280.00,
                discountText = "Includes £385pp discount",
                rating = 4.1, board = "All Inclusive", deal = "Great Deal - Now 30% OFF",
                imageUrl = img(2),
                features = listOf("Beachside pool bar", "TUI Entertainment team", "Watersports"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "204189T", name = "Grand Palladium Sicilia Resort & Spa",
                location = "Campofelice di Roccella, Sicily, Italy",
                pricePerPerson = 1145.00, previousPrice = 1520.00,
                discountText = "Includes £375pp discount",
                rating = 4.5, board = "All Inclusive", deal = null,
                imageUrl = img(3),
                features = listOf("Private beach", "6 restaurants", "Luxury spa & gym"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "213567T", name = "Carema Park",
                location = "Santo Tomas, Menorca, Spain",
                pricePerPerson = 612.00, previousPrice = 870.00,
                discountText = "Includes £258pp discount",
                rating = 3.7, board = "Half Board", deal = "Great Deal - Now 30% OFF",
                imageUrl = img(4),
                features = listOf("Tranquil location", "Kids pool", "1km to beach"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "222834T", name = "TUI BLUE Atlantica Sungarden Beach",
                location = "Ayia Napa, Cyprus",
                pricePerPerson = 823.00, previousPrice = 1155.00,
                discountText = "Includes £332pp discount",
                rating = 4.2, board = "All Inclusive", deal = "Great Deal - Now 29% OFF",
                imageUrl = img(5),
                features = listOf("Beachfront location", "Aqua park on site", "Adults and families"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "231098T", name = "Secrets Wild Orchid",
                location = "Montego Bay, Jamaica",
                pricePerPerson = 2189.00, previousPrice = 2650.00,
                discountText = "Includes £461pp discount",
                rating = 4.8, board = "All Inclusive", deal = null,
                imageUrl = img(6),
                features = listOf("Adults only", "Swim-up suites", "Unlimited premium drinks"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "240456T", name = "Hard Rock Hotel Cancun",
                location = "Cancun, Mexico - Caribbean Coast",
                pricePerPerson = 1789.00, previousPrice = 2100.00,
                discountText = "Includes £311pp discount",
                rating = 4.6, board = "All Inclusive", deal = null,
                imageUrl = img(7),
                features = listOf("On Cancun's Hotel Zone beach", "Casino on site", "Rock Spa treatments"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "259123T", name = "Bahia Principe Grand Jamaica",
                location = "Runaway Bay, Jamaica",
                pricePerPerson = 1875.00, previousPrice = 2350.00,
                discountText = "Includes £475pp discount",
                rating = 4.4, board = "All Inclusive", deal = null,
                imageUrl = img(8),
                features = listOf("Lush tropical gardens", "6 restaurants", "Water sports included"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "268790T", name = "Sandals Royal Barbados",
                location = "Bridgetown, Barbados",
                pricePerPerson = 2450.00, previousPrice = 2980.00,
                discountText = "Includes £530pp discount",
                rating = 4.9, board = "All Inclusive", deal = null,
                imageUrl = img(9),
                features = listOf("Adults only", "Rooftop pool", "Butler service in all rooms"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "277345T", name = "Aldemar Olympian Village",
                location = "Ancient Olympia, Peloponnese, Greece",
                pricePerPerson = 975.00, previousPrice = 1390.00,
                discountText = "Includes £415pp discount",
                rating = 4.5, board = "Half Board", deal = null,
                imageUrl = img(10),
                features = listOf("Private sandy beach", "Thalasso spa", "Tennis & watersports"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "286612T", name = "Akti Imperial Deluxe Resort & Spa",
                location = "Ixia, Rhodes, Greece",
                pricePerPerson = 1225.00, previousPrice = 1680.00,
                discountText = "Includes £455pp discount",
                rating = 4.6, board = "All Inclusive", deal = null,
                imageUrl = img(11),
                features = listOf("Imperial Spa on site", "8 restaurants", "Private beach"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "295089T", name = "Portblue Cala dOr Boutique Hotel",
                location = "Cala d'Or, Mallorca, Spain",
                pricePerPerson = 745.00, previousPrice = 1050.00,
                discountText = "Includes £305pp discount",
                rating = 4.1, board = "All Inclusive", deal = "Great Deal - Now 29% OFF",
                imageUrl = img(0),
                features = listOf("Boutique feel", "Steps to the cove beach", "Rooftop terrace"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "304356T", name = "Constance Belle Mare Plage",
                location = "Belle Mare, Mauritius",
                pricePerPerson = 3200.00, previousPrice = 3800.00,
                discountText = "Includes £600pp discount",
                rating = 4.9, board = "Half Board", deal = null,
                imageUrl = img(1),
                features = listOf("Two championship golf courses", "2km private beach", "9 restaurants"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "313623T", name = "TUI BLUE Riu Palace Mauritius",
                location = "Bel Ombre, Mauritius",
                pricePerPerson = 2650.00, previousPrice = 3150.00,
                discountText = "Includes £500pp discount",
                rating = 4.7, board = "All Inclusive", deal = null,
                imageUrl = img(2),
                features = listOf("Adults only", "Lagoon-style pool", "Luxury spa"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "322890T", name = "Hyatt Zilara Rose Hall",
                location = "Montego Bay, Jamaica",
                pricePerPerson = 2100.00, previousPrice = 2490.00,
                discountText = "Includes £390pp discount",
                rating = 4.8, board = "All Inclusive", deal = null,
                imageUrl = img(3),
                features = listOf("Adults only", "Oceanfront pools", "Premium spirits included"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "331167T", name = "TUI BLUE Palm Garden",
                location = "Kusadasi, Turkey",
                pricePerPerson = 689.00, previousPrice = 980.00,
                discountText = "Includes £291pp discount",
                rating = 4.0, board = "All Inclusive", deal = "Great Deal - Now 30% OFF",
                imageUrl = img(4),
                features = listOf("Beachfront resort", "Waterslides for kids", "Evening shows"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "340434T", name = "Club Med Palmiye",
                location = "Antalya, Turkey",
                pricePerPerson = 1245.00, previousPrice = 1590.00,
                discountText = "Includes £345pp discount",
                rating = 4.5, board = "All Inclusive", deal = null,
                imageUrl = img(5),
                features = listOf("Sailing & circus workshops", "Beachfront", "Kids clubs all ages"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "359701T", name = "Sounion Grecotel Exclusive Resort",
                location = "Cape Sounio, Athens Riviera, Greece",
                pricePerPerson = 1350.00, previousPrice = 1780.00,
                discountText = "Includes £430pp discount",
                rating = 4.7, board = "Half Board", deal = null,
                imageUrl = img(6),
                features = listOf("Views of Temple of Poseidon", "Private beach", "Thalasso spa"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "368978T", name = "Cordial Green Golf",
                location = "Maspalomas, Gran Canaria, Spain",
                pricePerPerson = 618.00, previousPrice = 855.00,
                discountText = "Includes £237pp discount",
                rating = 3.8, board = "Half Board", deal = "Great Deal - Now 28% OFF",
                imageUrl = img(7),
                features = listOf("Adjacent to golf course", "3 pools", "Shuttle to beach"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "377245T", name = "Hotel Don Juan",
                location = "Playa del Ingles, Gran Canaria, Spain",
                pricePerPerson = 585.00, previousPrice = 820.00,
                discountText = "Includes £235pp discount",
                rating = 3.5, board = "All Inclusive", deal = "Great Deal - Now 29% OFF",
                imageUrl = img(8),
                features = listOf("5-minute walk to beach", "Entertainment programme", "3 pools"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "386512T", name = "Anantara Veli Maldives Resort",
                location = "South Male Atoll, Maldives",
                pricePerPerson = 3850.00, previousPrice = 4500.00,
                discountText = "Includes £650pp discount",
                rating = 4.9, board = "Half Board", deal = null,
                imageUrl = img(9),
                features = listOf("Overwater bungalows", "House reef snorkelling", "Diving centre"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "395789T", name = "TUI BLUE Esplendido",
                location = "Puerto de Pollença, Mallorca, Spain",
                pricePerPerson = 945.00, previousPrice = 1280.00,
                discountText = "Includes £335pp discount",
                rating = 4.3, board = "All Inclusive", deal = null,
                imageUrl = img(10),
                features = listOf("Marina views", "Adults only", "Yoga & wellness programme"),
                durationInNights = 7
            ),
            HolidayDto(
                id = "404056T", name = "Ocean Beach Club Ibiza",
                location = "San Antonio, Ibiza, Spain",
                pricePerPerson = 1250.00, previousPrice = 1580.00,
                discountText = "Includes £330pp discount",
                rating = 4.4, board = "Self Catering", deal = null,
                imageUrl = img(11),
                features = listOf("Sunset strip location", "Poolside DJ sets", "Rooftop bar"),
                durationInNights = 7
            ),
        )
    }
}
