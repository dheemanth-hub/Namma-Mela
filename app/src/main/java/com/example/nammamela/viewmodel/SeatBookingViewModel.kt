package com.example.nammamela.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.nammamela.data.database.NammaMelaDatabase
import com.example.nammamela.data.model.Seat
import com.example.nammamela.data.repository.SeatRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

/**
 * ViewModel for the Seat Booking Flow.
 * Shared between SeatBookingScreen and PaymentScreen.
 * Handles selection, statistics, and booking persistence.
 */
class SeatBookingViewModel(application: Application) : AndroidViewModel(application) {

    private val database = NammaMelaDatabase.getDatabase(application)
    private val seatRepository = SeatRepository(database.seatDao())

    /** Ticket price per seat: 50rs (Requested) */
    val pricePerSeat = 50

    // ─── All Seats in the Theater Grid ───
    private val _seats = MutableStateFlow<List<Seat>>(emptyList())
    val seats: StateFlow<List<Seat>> = _seats.asStateFlow()

    // ─── Currently Selected Seat IDs ───
    private val _selectedSeatIds = MutableStateFlow<Set<Int>>(emptySet())
    val selectedSeatIds: StateFlow<Set<Int>> = _selectedSeatIds.asStateFlow()

    // ─── Booking User Name ───
    private val _tempUserName = MutableStateFlow("")
    val tempUserName: StateFlow<String> = _tempUserName.asStateFlow()

    // ─── Derived State for Payment (calculated in ViewModel) ───
    val totalAmount: StateFlow<Int> = _selectedSeatIds
        .map { it.size * pricePerSeat }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val selectedCount: StateFlow<Int> = _selectedSeatIds
        .map { it.size }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    // ─── Seat Statistics (Database driven) ───
    private val _totalSeatsCount = MutableStateFlow(0)
    val totalSeatsCount: StateFlow<Int> = _totalSeatsCount.asStateFlow()

    private val _bookedSeatsCount = MutableStateFlow(0)
    val bookedSeatsCount: StateFlow<Int> = _bookedSeatsCount.asStateFlow()

    private val _availableSeatsCount = MutableStateFlow(0)
    val availableSeatsCount: StateFlow<Int> = _availableSeatsCount.asStateFlow()

    // ─── Status & Loading ───
    private val _bookingMessage = MutableStateFlow<String?>(null)
    val bookingMessage: StateFlow<String?> = _bookingMessage.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        loadSeats()
        loadStatistics()
    }

    private fun loadSeats() {
        viewModelScope.launch {
            seatRepository.allSeats.collect { seatList ->
                _seats.value = seatList
                _isLoading.value = false
            }
        }
    }

    private fun loadStatistics() {
        viewModelScope.launch {
            seatRepository.totalSeatCount.collect { _totalSeatsCount.value = it }
        }
        viewModelScope.launch {
            seatRepository.bookedSeatCount.collect { _bookedSeatsCount.value = it }
        }
        viewModelScope.launch {
            seatRepository.availableSeatCount.collect { _availableSeatsCount.value = it }
        }
    }

    /** Toggle seat selection */
    fun toggleSeatSelection(seat: Seat) {
        if (seat.isBooked) {
            _bookingMessage.value = "This seat is already booked!"
            return
        }

        val currentSelection = _selectedSeatIds.value.toMutableSet()
        if (seat.id in currentSelection) {
            currentSelection.remove(seat.id)
        } else {
            currentSelection.add(seat.id)
        }
        _selectedSeatIds.value = currentSelection
    }

    /** Set temp user name before navigating to payment */
    fun setBookingUserName(name: String) {
        _tempUserName.value = name
    }

    /**
     * Finalize booking after dummy payment.
     * Updates database and clears selection state.
     */
    fun processPaymentAndBook(onSuccess: () -> Unit) {
        val selectedIds = _selectedSeatIds.value
        val userName = _tempUserName.value.ifBlank { "Guest" }

        if (selectedIds.isEmpty()) {
            _bookingMessage.value = "No seats selected!"
            return
        }

        viewModelScope.launch {
            _isLoading.value = true
            try {
                // Book each seat in the database
                selectedIds.forEach { seatId ->
                    seatRepository.bookSeat(seatId, userName)
                }
                
                // Success: Clear selection state
                _selectedSeatIds.value = emptySet()
                _tempUserName.value = ""
                _bookingMessage.value = "🎉 Payment Successful! Booking confirmed."
                
                onSuccess()
            } catch (e: Exception) {
                _bookingMessage.value = "Booking failed: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun clearBookingMessage() {
        _bookingMessage.value = null
    }

    /** Helper to get labels for selected seats */
    fun getSelectedSeatLabels(): String {
        return _seats.value
            .filter { it.id in _selectedSeatIds.value }
            .sortedBy { it.rowName + it.seatNumber }
            .joinToString(", ") { "${it.rowName}${it.seatNumber}" }
    }
}
