package com.example.nammamela.data.dao

import androidx.room.*
import com.example.nammamela.data.model.Feedback
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for Feedback entity.
 * Manages audience feedback and review operations.
 */
@Dao
interface FeedbackDao {

    /** Insert a new feedback entry */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFeedback(feedback: Feedback)

    /** Insert multiple feedback entries */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllFeedback(feedbackList: List<Feedback>)

    /** Delete a feedback entry */
    @Delete
    suspend fun deleteFeedback(feedback: Feedback)

    /** Get all feedback entries sorted by latest first */
    @Query("SELECT * FROM feedback ORDER BY id DESC")
    fun getAllFeedback(): Flow<List<Feedback>>

    /** Get feedback count */
    @Query("SELECT COUNT(*) FROM feedback")
    fun getFeedbackCount(): Flow<Int>

    /** Get average rating */
    @Query("SELECT AVG(rating) FROM feedback")
    fun getAverageRating(): Flow<Float?>

    /** Delete all feedback */
    @Query("DELETE FROM feedback")
    suspend fun deleteAllFeedback()
}
