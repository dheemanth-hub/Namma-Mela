package com.example.nammamela.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Seat Entity - Represents a seat in the theater.
 * Tracks booking state for the seat grid layout.
 */
@Entity(tableName = "seats")
data class Seat(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    /** Seat number within the row (1-8) */
    val seatNumber: Int,

    /** Row identifier (A, B, C, D, E) */
    val rowName: String,

    /** Row number (0-4) */
    val rowNumber: Int,

    /** Whether the seat is already booked */
    val isBooked: Boolean = false,

    /** Name of the person who booked (empty if not booked) */
    val bookedBy: String = ""
)
