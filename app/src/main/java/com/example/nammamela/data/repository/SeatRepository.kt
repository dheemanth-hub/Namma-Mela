package com.example.nammamela.data.repository

import com.example.nammamela.data.dao.SeatDao
import com.example.nammamela.data.model.Seat
import kotlinx.coroutines.flow.Flow

/**
 * Repository for Seat operations.
 * Handles seat grid management, booking, and statistics.
 */
class SeatRepository(private val seatDao: SeatDao) {

    /** Get all seats for the theater grid */
    val allSeats: Flow<List<Seat>> = seatDao.getAllSeats()

    /** Get total seat count */
    val totalSeatCount: Flow<Int> = seatDao.getTotalSeatCount()

    /** Get booked seat count */
    val bookedSeatCount: Flow<Int> = seatDao.getBookedSeatCount()

    /** Get available seat count */
    val availableSeatCount: Flow<Int> = seatDao.getAvailableSeatCount()

    /** Get a specific seat by ID */
    suspend fun getSeatById(seatId: Int): Seat? = seatDao.getSeatById(seatId)

    /** Book a seat for a user */
    suspend fun bookSeat(seatId: Int, userName: String) = seatDao.bookSeat(seatId, userName)

    /** Update a seat */
    suspend fun updateSeat(seat: Seat) = seatDao.updateSeat(seat)

    /** Insert all seats (for initial grid generation) */
    suspend fun insertAllSeats(seats: List<Seat>) = seatDao.insertAllSeats(seats)

    /** Reset all bookings */
    suspend fun resetAllSeats() = seatDao.resetAllSeats()

    /** Delete all seats */
    suspend fun deleteAllSeats() = seatDao.deleteAllSeats()
}
