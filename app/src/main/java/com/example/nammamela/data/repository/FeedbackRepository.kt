package com.example.nammamela.data.repository

import com.example.nammamela.data.dao.FeedbackDao
import com.example.nammamela.data.model.Feedback
import kotlinx.coroutines.flow.Flow

/**
 * Repository for Feedback operations.
 * Manages audience feedback submission and retrieval.
 */
class FeedbackRepository(private val feedbackDao: FeedbackDao) {

    /** Get all feedback entries */
    val allFeedback: Flow<List<Feedback>> = feedbackDao.getAllFeedback()

    /** Get total feedback count */
    val feedbackCount: Flow<Int> = feedbackDao.getFeedbackCount()

    /** Get average rating */
    val averageRating: Flow<Float?> = feedbackDao.getAverageRating()

    /** Submit new feedback */
    suspend fun insertFeedback(feedback: Feedback) = feedbackDao.insertFeedback(feedback)

    /** Submit multiple feedback entries */
    suspend fun insertAllFeedback(feedbackList: List<Feedback>) =
        feedbackDao.insertAllFeedback(feedbackList)

    /** Delete a feedback entry */
    suspend fun deleteFeedback(feedback: Feedback) = feedbackDao.deleteFeedback(feedback)

    /** Clear all feedback */
    suspend fun deleteAllFeedback() = feedbackDao.deleteAllFeedback()
}
