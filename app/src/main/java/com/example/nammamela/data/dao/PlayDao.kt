package com.example.nammamela.data.dao

import androidx.room.*
import com.example.nammamela.data.model.Play
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for Play entity.
 * Provides all database operations for plays/dramas.
 */
@Dao
interface PlayDao {

    /** Insert a new play into the database */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlay(play: Play)

    /** Insert multiple plays at once */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllPlays(plays: List<Play>)

    /** Update an existing play */
    @Update
    suspend fun updatePlay(play: Play)

    /** Delete a play from the database */
    @Delete
    suspend fun deletePlay(play: Play)

    /** Get all plays as a Flow for reactive updates */
    @Query("SELECT * FROM plays ORDER BY id ASC")
    fun getAllPlays(): Flow<List<Play>>

    /** Get a specific play by its ID */
    @Query("SELECT * FROM plays WHERE id = :playId")
    fun getPlayById(playId: Int): Flow<Play?>

    /** Get the featured/tonight's play */
    @Query("SELECT * FROM plays WHERE isFeatured = 1 LIMIT 1")
    fun getFeaturedPlay(): Flow<Play?>

    /** Get total number of plays */
    @Query("SELECT COUNT(*) FROM plays")
    fun getPlayCount(): Flow<Int>
}
