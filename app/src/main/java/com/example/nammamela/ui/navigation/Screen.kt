package com.example.nammamela.ui.navigation

/**
 * Screen routes for Namma Mela navigation.
 * Sealed class pattern ensures type-safe navigation.
 */
sealed class Screen(val route: String) {

    /** Splash Screen — App entry point with logo and animation */
    data object Splash : Screen("splash")

    /** Home Screen — Main dashboard with featured play and statistics */
    data object Home : Screen("home")

    /** Cast Screen — List of actors and performers */
    data object Cast : Screen("cast")

    /** Seat Booking Screen — Interactive seat selection and booking */
    data object SeatBooking : Screen("seat_booking")

    /** Feedback Screen — Audience reviews and feedback submission */
    data object Feedback : Screen("feedback")

    /** Edit Play Screen — Manager update system for Tonight's Play */
    data object EditPlay : Screen("edit_play/{playId}") {
        fun createRoute(playId: Int) = "edit_play/$playId"
    }

    /** Payment Screen — Dummy payment gateway for ticket booking */
    data object Payment : Screen("payment")

    /** Edit Cast Screen — Manager update system for Cast Members */
    data object EditCast : Screen("edit_cast/{castId}/{playId}") {
        fun createRoute(castId: Int, playId: Int) = "edit_cast/$castId/$playId"
    }
}
