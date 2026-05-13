package com.example.nammamela.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.nammamela.data.dao.CastDao
import com.example.nammamela.data.dao.FeedbackDao
import com.example.nammamela.data.dao.PlayDao
import com.example.nammamela.data.dao.SeatDao
import com.example.nammamela.data.model.CastMember
import com.example.nammamela.data.model.Feedback
import com.example.nammamela.data.model.Play
import com.example.nammamela.data.model.Seat
import com.example.nammamela.utils.DummyData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * Room Database for Namma Mela app.
 * Contains all four entities: Play, CastMember, Seat, Feedback.
 * Uses singleton pattern and pre-populates with dummy data on first creation.
 */
@Database(
    entities = [Play::class, CastMember::class, Seat::class, Feedback::class],
    version = 1,
    exportSchema = false
)
abstract class NammaMelaDatabase : RoomDatabase() {

    /** DAO for play operations */
    abstract fun playDao(): PlayDao

    /** DAO for cast operations */
    abstract fun castDao(): CastDao

    /** DAO for seat operations */
    abstract fun seatDao(): SeatDao

    /** DAO for feedback operations */
    abstract fun feedbackDao(): FeedbackDao

    companion object {
        @Volatile
        private var INSTANCE: NammaMelaDatabase? = null

        /**
         * Get the singleton database instance.
         * Pre-populates with dummy data on first creation.
         */
        fun getDatabase(context: Context): NammaMelaDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    NammaMelaDatabase::class.java,
                    "namma_mela_database"
                )
                    .addCallback(DatabaseCallback())
                    .fallbackToDestructiveMigration(true)
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

    /**
     * Callback to pre-populate database with dummy data on first creation.
     * This ensures the app works offline with sample data right away.
     */
    private class DatabaseCallback : Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                CoroutineScope(Dispatchers.IO).launch {
                    // Populate plays
                    database.playDao().insertAllPlays(DummyData.plays)

                    // Populate cast members
                    database.castDao().insertAllCastMembers(DummyData.castMembers)

                    // Generate and populate seats (5 rows × 8 columns)
                    database.seatDao().insertAllSeats(DummyData.generateSeats())

                    // Populate sample feedback
                    database.feedbackDao().insertAllFeedback(DummyData.sampleFeedback)
                }
            }
        }
    }
}
