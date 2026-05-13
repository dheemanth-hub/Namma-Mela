package com.example.nammamela.data.dao

import androidx.room.*
import com.example.nammamela.data.model.CastMember
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for CastMember entity.
 * Provides database operations for cast/actor information.
 */
@Dao
interface CastDao {

    /** Insert a new cast member */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCastMember(castMember: CastMember)

    /** Insert multiple cast members at once */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllCastMembers(castMembers: List<CastMember>)

    /** Update a cast member */
    @Update
    suspend fun updateCastMember(castMember: CastMember)

    /** Delete a cast member */
    @Delete
    suspend fun deleteCastMember(castMember: CastMember)

    /** Get all cast members */
    @Query("SELECT * FROM cast_members ORDER BY isMainCharacter DESC, id ASC")
    fun getAllCastMembers(): Flow<List<CastMember>>

    /** Get cast members for a specific play */
    @Query("SELECT * FROM cast_members WHERE playId = :playId ORDER BY isMainCharacter DESC, id ASC")
    fun getCastByPlayId(playId: Int): Flow<List<CastMember>>

    /** Get a specific cast member by ID */
    @Query("SELECT * FROM cast_members WHERE id = :castId")
    fun getCastMemberById(castId: Int): Flow<CastMember?>
}
