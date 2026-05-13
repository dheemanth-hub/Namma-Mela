package com.example.nammamela.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.nammamela.data.database.NammaMelaDatabase
import com.example.nammamela.data.model.Play
import com.example.nammamela.data.repository.FeedbackRepository
import com.example.nammamela.data.repository.PlayRepository
import com.example.nammamela.data.repository.SeatRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for the Home Screen and Manager Update System.
 * Manages dashboard statistics, featured play, and trending dramas.
 */
class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val database = NammaMelaDatabase.getDatabase(application)
    private val playRepository = PlayRepository(database.playDao())
    private val seatRepository = SeatRepository(database.seatDao())
    private val feedbackRepository = FeedbackRepository(database.feedbackDao())

    // ─── Featured / Tonight's Play ───
    private val _featuredPlay = MutableStateFlow<Play?>(null)
    val featuredPlay: StateFlow<Play?> = _featuredPlay.asStateFlow()

    // ─── All Plays (for trending section) ───
    private val _allPlays = MutableStateFlow<List<Play>>(emptyList())
    val allPlays: StateFlow<List<Play>> = _allPlays.asStateFlow()

    // ─── Dashboard Statistics ───
    private val _totalSeats = MutableStateFlow(0)
    val totalSeats: StateFlow<Int> = _totalSeats.asStateFlow()

    private val _bookedSeats = MutableStateFlow(0)
    val bookedSeats: StateFlow<Int> = _bookedSeats.asStateFlow()

    private val _availableSeats = MutableStateFlow(0)
    val availableSeats: StateFlow<Int> = _availableSeats.asStateFlow()

    private val _feedbackCount = MutableStateFlow(0)
    val feedbackCount: StateFlow<Int> = _feedbackCount.asStateFlow()

    // ─── Manager Edit State ───
    private val _isUpdating = MutableStateFlow(false)
    val isUpdating: StateFlow<Boolean> = _isUpdating.asStateFlow()

    init {
        loadData()
    }

    /** Load all data from repositories */
    private fun loadData() {
        viewModelScope.launch {
            // Collect featured play
            playRepository.featuredPlay.collect { play ->
                _featuredPlay.value = play
            }
        }
        viewModelScope.launch {
            // Collect all plays for trending section
            playRepository.allPlays.collect { plays ->
                _allPlays.value = plays
            }
        }
        viewModelScope.launch {
            // Collect seat statistics
            seatRepository.totalSeatCount.collect { count ->
                _totalSeats.value = count
            }
        }
        viewModelScope.launch {
            seatRepository.bookedSeatCount.collect { count ->
                _bookedSeats.value = count
            }
        }
        viewModelScope.launch {
            seatRepository.availableSeatCount.collect { count ->
                _availableSeats.value = count
            }
        }
        viewModelScope.launch {
            // Collect feedback count
            feedbackRepository.feedbackCount.collect { count ->
                _feedbackCount.value = count
            }
        }
    }

    /**
     * Update play details in the database.
     * Changes will automatically reflect in the UI via Room Flow.
     */
    fun updatePlayDetails(play: Play, onComplete: () -> Unit) {
        viewModelScope.launch {
            _isUpdating.value = true
            playRepository.updatePlay(play)
            _isUpdating.value = false
            onComplete()
        }
    }

    /** Get a specific play by ID for editing */
    fun getPlayById(playId: Int) = playRepository.getPlayById(playId)
}
