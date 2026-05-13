package com.example.nammamela.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Cast Entity - Represents an actor/performer in a play.
 * Links to a specific play via playId foreign key.
 */
@Entity(tableName = "cast_members")
data class CastMember(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    /** Name of the actor/performer */
    val actorName: String,

    /** Role played by the actor in the drama */
    val roleName: String,

    /** URL or emoji/icon representing the actor */
    val imageUrl: String = "",

    /** ID of the play this cast member belongs to */
    val playId: Int,

    /** Whether this is a lead/main character */
    val isMainCharacter: Boolean = false
)
