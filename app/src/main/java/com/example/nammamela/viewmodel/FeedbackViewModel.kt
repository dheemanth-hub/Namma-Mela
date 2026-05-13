package com.example.nammamela.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.nammamela.data.database.NammaMelaDatabase
import com.example.nammamela.data.model.Feedback
import com.example.nammamela.data.repository.FeedbackRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * ViewModel for the Feedback Screen.
 * Manages feedback submission, validation, and display.
 */
class FeedbackViewModel(application: Application) : AndroidViewModel(application) {

    private val database = NammaMelaDatabase.getDatabase(application)
    private val feedbackRepository = FeedbackRepository(database.feedbackDao())

    // ─── Feedback List ───
    private val _feedbackList = MutableStateFlow<List<Feedback>>(emptyList())
    val feedbackList: StateFlow<List<Feedback>> = _feedbackList.asStateFlow()

    // ─── Feedback Count ───
    private val _feedbackCount = MutableStateFlow(0)
    val feedbackCount: StateFlow<Int> = _feedbackCount.asStateFlow()

    // ─── Average Rating ───
    private val _averageRating = MutableStateFlow(0f)
    val averageRating: StateFlow<Float> = _averageRating.asStateFlow()

    // ─── Form State ───
    private val _userName = MutableStateFlow("")
    val userName: StateFlow<String> = _userName.asStateFlow()

    private val _comment = MutableStateFlow("")
    val comment: StateFlow<String> = _comment.asStateFlow()

    private val _rating = MutableStateFlow(0f)
    val rating: StateFlow<Float> = _rating.asStateFlow()

    // ─── Status Messages ───
    private val _statusMessage = MutableStateFlow<String?>(null)
    val statusMessage: StateFlow<String?> = _statusMessage.asStateFlow()

    // ─── Loading State ───
    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        loadFeedback()
    }

    /** Load all feedback from the database */
    private fun loadFeedback() {
        viewModelScope.launch {
            feedbackRepository.allFeedback.collect { list ->
                _feedbackList.value = list
                _isLoading.value = false
            }
        }
        viewModelScope.launch {
            feedbackRepository.feedbackCount.collect { count ->
                _feedbackCount.value = count
            }
        }
        viewModelScope.launch {
            feedbackRepository.averageRating.collect { avg ->
                _averageRating.value = avg ?: 0f
            }
        }
    }

    /** Update username field */
    fun updateUserName(name: String) {
        _userName.value = name
    }

    /** Update comment field */
    fun updateComment(text: String) {
        _comment.value = text
    }

    /** Update rating */
    fun updateRating(newRating: Float) {
        _rating.value = newRating
    }

    /**
     * Submit feedback with validation.
     * Validates that name, comment, and rating are provided.
     */
    fun submitFeedback() {
        val name = _userName.value.trim()
        val commentText = _comment.value.trim()
        val ratingValue = _rating.value

        // Validation
        when {
            name.isEmpty() -> {
                _statusMessage.value = "Please enter your name!"
                return
            }
            commentText.isEmpty() -> {
                _statusMessage.value = "Please enter your feedback!"
                return
            }
            ratingValue <= 0f -> {
                _statusMessage.value = "Please give a rating!"
                return
            }
        }

        // Create and submit feedback
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val feedback = Feedback(
            userName = name,
            comment = commentText,
            rating = ratingValue,
            date = dateFormat.format(Date())
        )

        viewModelScope.launch {
            try {
                feedbackRepository.insertFeedback(feedback)
                // Clear form
                _userName.value = ""
                _comment.value = ""
                _rating.value = 0f
                _statusMessage.value = "🎉 Thank you for your feedback!"
            } catch (e: Exception) {
                _statusMessage.value = "Failed to submit: ${e.message}"
            }
        }
    }

    /** Clear the status message */
    fun clearStatusMessage() {
        _statusMessage.value = null
    }
}
