package com.example.nammamela.data.repository

import com.example.nammamela.data.dao.PlayDao
import com.example.nammamela.data.model.Play
import kotlinx.coroutines.flow.Flow

/**
 * Repository for Play operations.
 * Acts as a clean API layer between ViewModel and DAO.
 */
class PlayRepository(private val playDao: PlayDao) {

    /** Get all plays as reactive Flow */
    val allPlays: Flow<List<Play>> = playDao.getAllPlays()

    /** Get the featured/tonight's play */
    val featuredPlay: Flow<Play?> = playDao.getFeaturedPlay()

    /** Get total play count */
    val playCount: Flow<Int> = playDao.getPlayCount()

    /** Get a specific play by ID */
    fun getPlayById(playId: Int): Flow<Play?> = playDao.getPlayById(playId)

    /** Insert a new play */
    suspend fun insertPlay(play: Play) = playDao.insertPlay(play)

    /** Insert multiple plays */
    suspend fun insertAllPlays(plays: List<Play>) = playDao.insertAllPlays(plays)

    /** Update a play */
    suspend fun updatePlay(play: Play) = playDao.updatePlay(play)

    /** Delete a play */
    suspend fun deletePlay(play: Play) = playDao.deletePlay(play)
}
