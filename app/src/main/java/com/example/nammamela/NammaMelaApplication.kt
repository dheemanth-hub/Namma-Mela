package com.example.nammamela

import android.app.Application
import com.example.nammamela.data.database.NammaMelaDatabase

/**
 * Application class for Namma Mela.
 * Provides the database singleton instance to the entire application.
 * Registered in AndroidManifest.xml.
 */
class NammaMelaApplication : Application() {

    /** Lazily initialized database instance */
    val database: NammaMelaDatabase by lazy {
        NammaMelaDatabase.getDatabase(this)
    }

    override fun onCreate() {
        super.onCreate()
        // Initialize database eagerly to trigger pre-population
        database
    }
}
