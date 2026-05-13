package com.example.nammamela.data.dao

import androidx.room.*
import com.example.nammamela.data.model.Seat
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for Seat entity.
 * Handles seat grid operations and booking state management.
 */
@Dao
interface SeatDao {

    /** Insert a new seat */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSeat(seat: Seat)

    /** Insert multiple seats at once (for grid generation) */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllSeats(seats: List<Seat>)

    /** Update a seat (for booking/unbooking) */
    @Update
    suspend fun updateSeat(seat: Seat)

    /** Get all seats as a Flow for reactive UI updates */
    @Query("SELECT * FROM seats ORDER BY rowNumber ASC, seatNumber ASC")
    fun getAllSeats(): Flow<List<Seat>>

    /** Get a specific seat by ID */
    @Query("SELECT * FROM seats WHERE id = :seatId")
    suspend fun getSeatById(seatId: Int): Seat?

    /** Book a specific seat */
    @Query("UPDATE seats SET isBooked = 1, bookedBy = :userName WHERE id = :seatId AND isBooked = 0")
    suspend fun bookSeat(seatId: Int, userName: String)

    /** Get total seat count */
    @Query("SELECT COUNT(*) FROM seats")
    fun getTotalSeatCount(): Flow<Int>

    /** Get booked seat count */
    @Query("SELECT COUNT(*) FROM seats WHERE isBooked = 1")
    fun getBookedSeatCount(): Flow<Int>

    /** Get available seat count */
    @Query("SELECT COUNT(*) FROM seats WHERE isBooked = 0")
    fun getAvailableSeatCount(): Flow<Int>

    /** Reset all seats (clear all bookings) */
    @Query("UPDATE seats SET isBooked = 0, bookedBy = ''")
    suspend fun resetAllSeats()

    /** Delete all seats */
    @Query("DELETE FROM seats")
    suspend fun deleteAllSeats()
}
