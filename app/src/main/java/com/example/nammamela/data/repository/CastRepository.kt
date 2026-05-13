package com.example.nammamela.data.repository

import com.example.nammamela.data.dao.CastDao
import com.example.nammamela.data.model.CastMember
import kotlinx.coroutines.flow.Flow

/**
 * Repository for CastMember operations.
 * Provides clean API for cast-related data access.
 */
class CastRepository(private val castDao: CastDao) {

    /** Get all cast members */
    val allCastMembers: Flow<List<CastMember>> = castDao.getAllCastMembers()

    /** Get cast members for a specific play */
    fun getCastByPlayId(playId: Int): Flow<List<CastMember>> = castDao.getCastByPlayId(playId)

    /** Get a specific cast member */
    fun getCastMemberById(castId: Int): Flow<CastMember?> = castDao.getCastMemberById(castId)

    /** Insert a cast member */
    suspend fun insertCastMember(castMember: CastMember) = castDao.insertCastMember(castMember)

    /** Insert multiple cast members */
    suspend fun insertAllCastMembers(castMembers: List<CastMember>) =
        castDao.insertAllCastMembers(castMembers)

    /** Update a cast member */
    suspend fun updateCastMember(castMember: CastMember) = castDao.updateCastMember(castMember)

    /** Delete a cast member */
    suspend fun deleteCastMember(castMember: CastMember) = castDao.deleteCastMember(castMember)
}
