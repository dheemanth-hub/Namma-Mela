package com.example.nammamela.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Play Entity - Represents a drama/play in the Namma Mela app.
 * Stores all essential information about each theatrical performance.
 */
@Entity(tableName = "plays")
data class Play(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    /** Name of the play/drama */
    val playName: String,

    /** Duration of the play (e.g., "2h 30m") */
    val duration: String,

    /** Venue where the play is performed */
    val venue: String,

    /** Show timing (e.g., "7:00 PM") */
    val timing: String,

    /** URL or resource path for the play poster */
    val posterUrl: String = "",

    /** Brief description of the play's storyline */
    val description: String = "",

    /** Genre of the play (e.g., "Mythological", "Social Drama") */
    val genre: String = "",

    /** Whether this is tonight's featured play */
    val isFeatured: Boolean = false
)
