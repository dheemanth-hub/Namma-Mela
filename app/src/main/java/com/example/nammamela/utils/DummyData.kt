package com.example.nammamela.utils

import com.example.nammamela.data.model.CastMember
import com.example.nammamela.data.model.Feedback
import com.example.nammamela.data.model.Play
import com.example.nammamela.data.model.Seat

/**
 * Dummy Data Provider for Namma Mela app.
 * Provides pre-populated sample data for offline-first experience.
 * All data is inspired by Karnataka's rich theatrical traditions.
 */
object DummyData {

    /** Sample plays/dramas inspired by Karnataka theater */
    val plays = listOf(
        Play(
            id = 1,
            playName = "Sathya Harishchandra",
            duration = "2h 30m",
            venue = "Ranga Mandira, Dharwad",
            timing = "7:00 PM",
            posterUrl = "🎭",
            description = "The timeless tale of King Harishchandra's unwavering commitment to truth. " +
                    "A powerful mythological drama showcasing sacrifice, dharma, and redemption.",
            genre = "Mythological",
            isFeatured = true
        ),
        Play(
            id = 2,
            playName = "Sandhya Raga",
            duration = "2h 00m",
            venue = "Kalakshetra, Mysore",
            timing = "6:30 PM",
            posterUrl = "🎶",
            description = "An evening of musical drama blending classical Carnatic music with " +
                    "theatrical storytelling. A celebration of Karnataka's artistic heritage.",
            genre = "Musical",
            isFeatured = false
        ),
        Play(
            id = 3,
            playName = "Kaadu Kudure",
            duration = "1h 45m",
            venue = "Ravindra Kalakshetra, Bangalore",
            timing = "7:30 PM",
            posterUrl = "🐴",
            description = "A modern social drama exploring the conflict between rural traditions " +
                    "and urban modernization. Thought-provoking and deeply moving.",
            genre = "Social Drama",
            isFeatured = false
        ),
        Play(
            id = 4,
            playName = "Tughlaq",
            duration = "2h 15m",
            venue = "Town Hall, Hubli",
            timing = "6:00 PM",
            posterUrl = "👑",
            description = "Girish Karnad's masterpiece exploring the idealism and contradictions " +
                    "of Sultan Muhammad bin Tughlaq. A political drama of timeless relevance.",
            genre = "Historical",
            isFeatured = false
        ),
        Play(
            id = 5,
            playName = "Hayavadana",
            duration = "2h 00m",
            venue = "Rangayana, Mysore",
            timing = "7:00 PM",
            posterUrl = "🎪",
            description = "A philosophical drama based on Thomas Mann's story, adapted by " +
                    "Girish Karnad. Explores themes of identity, wholeness, and human desire.",
            genre = "Philosophical",
            isFeatured = false
        )
    )

    /** Sample cast members for the featured play (Sathya Harishchandra) */
    val castMembers = listOf(
        CastMember(
            id = 1,
            actorName = "Rajkumar Shetty",
            roleName = "King Harishchandra",
            imageUrl = "👑",
            playId = 1,
            isMainCharacter = true
        ),
        CastMember(
            id = 2,
            actorName = "Lakshmi Devi",
            roleName = "Queen Chandramathi",
            imageUrl = "👸",
            playId = 1,
            isMainCharacter = true
        ),
        CastMember(
            id = 3,
            actorName = "Vishwanath Rao",
            roleName = "Vishwamitra",
            imageUrl = "🧙",
            playId = 1,
            isMainCharacter = true
        ),
        CastMember(
            id = 4,
            actorName = "Suresh Gowda",
            roleName = "Nakshatra (Son)",
            imageUrl = "👦",
            playId = 1,
            isMainCharacter = false
        ),
        CastMember(
            id = 5,
            actorName = "Anand Kumar",
            roleName = "Chandala (Executioner)",
            imageUrl = "⚔️",
            playId = 1,
            isMainCharacter = false
        ),
        CastMember(
            id = 6,
            actorName = "Meera Bai",
            roleName = "Narrator / Sutradhar",
            imageUrl = "📜",
            playId = 1,
            isMainCharacter = false
        ),
        CastMember(
            id = 7,
            actorName = "Prakash Hegde",
            roleName = "Minister Vidyasagar",
            imageUrl = "📿",
            playId = 1,
            isMainCharacter = false
        ),
        CastMember(
            id = 8,
            actorName = "Kavita Murthy",
            roleName = "Goddess Parvati",
            imageUrl = "🪷",
            playId = 1,
            isMainCharacter = false
        )
    )

    /**
     * Generate theater seat layout (5 rows × 8 columns).
     * Pre-books a few seats to simulate real-world scenario.
     */
    fun generateSeats(): List<Seat> {
        val rowNames = listOf("A", "B", "C", "D", "E")
        val seats = mutableListOf<Seat>()
        var id = 1

        // Pre-booked seats to simulate existing bookings
        val preBookedSeats = setOf(
            "A-3", "A-4",       // Front row center
            "B-2", "B-5",       // Second row sides
            "C-1", "C-6", "C-7", // Middle row
            "D-4",              // Fourth row
            "E-3", "E-4", "E-5"  // Last row center
        )

        for ((rowIndex, rowName) in rowNames.withIndex()) {
            for (seatNum in 1..8) {
                val seatKey = "$rowName-$seatNum"
                val isPreBooked = seatKey in preBookedSeats
                seats.add(
                    Seat(
                        id = id++,
                        seatNumber = seatNum,
                        rowName = rowName,
                        rowNumber = rowIndex,
                        isBooked = isPreBooked,
                        bookedBy = if (isPreBooked) "Pre-booked" else ""
                    )
                )
            }
        }
        return seats
    }

    /** Sample audience feedback entries */
    val sampleFeedback = listOf(
        Feedback(
            id = 1,
            userName = "Ramesh K",
            comment = "Absolutely mesmerizing performance! The actor playing Harishchandra " +
                    "brought tears to my eyes. Best drama I've seen this year! 🎭",
            rating = 5.0f,
            date = "2026-05-10"
        ),
        Feedback(
            id = 2,
            userName = "Priya Sharma",
            comment = "Wonderful staging and costumes. The music was soulful. " +
                    "A perfect evening of traditional theater. Highly recommend!",
            rating = 4.5f,
            date = "2026-05-09"
        ),
        Feedback(
            id = 3,
            userName = "Venkatesh M",
            comment = "Great drama but the seating could be more comfortable. " +
                    "The cast performed brilliantly though. Will come again!",
            rating = 4.0f,
            date = "2026-05-08"
        )
    )
}
