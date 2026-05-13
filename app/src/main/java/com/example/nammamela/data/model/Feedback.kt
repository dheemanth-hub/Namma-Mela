package com.example.nammamela.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Feedback Entity - Represents audience feedback for a performance.
 * Stores user reviews, ratings, and comments.
 */
@Entity(tableName = "feedback")
data class Feedback(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    /** Name of the audience member */
    val userName: String,

    /** Feedback comment/review text */
    val comment: String,

    /** Rating out of 5 stars */
    val rating: Float,

    /** Date when feedback was submitted (stored as string for simplicity) */
    val date: String
)
